package com.tp.inventory.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import org.springframework.stereotype.Service;

import com.tp.inventory.dto.PurchaseResponse;
import com.tp.inventory.dto.StockEvent;
import com.tp.inventory.model.Item;
import com.tp.inventory.websocket.InventoryEventPublisher;

@Service
public class InventoryService {

    private final Map<Long, Item> items =
            new ConcurrentHashMap<>();

    private final ReentrantLock lock =
            new ReentrantLock();

    private final InventoryEventPublisher publisher;

    public InventoryService(
            InventoryEventPublisher publisher) {

        this.publisher = publisher;

        items.put(1L,new Item(1L,"monitor",5));
        items.put(2L,new Item(2L,"keyboard",10));
        items.put(3L,new Item(3L,"mouse",8));
    }

    public List<Item> listItems() {
        return new ArrayList<>(items.values());
    }

    public Item getItem(Long id) {
        return items.get(id);
    }

    public PurchaseResponse purchase(
            Long itemId,
            int quantity) {

        lock.lock();

        try {

            Item item = items.get(itemId);

            if (item == null) {
                return new PurchaseResponse(
                        false,
                        0,
                        "Item not found");
            }

            if (item.getStock() < quantity) {
                return new PurchaseResponse(
                        false,
                        item.getStock(),
                        "Insufficient stock");
            }

            item.setStock(
                    item.getStock() - quantity);
            

            publisher.publish(
                    new StockEvent(
                            "purchase",
                            item.getName(),
                            item.getStock(),
                            "rest"));

            if(item.getStock() <= 2) {

                publisher.publish(
                        new StockEvent(
                                "low_stock",
                                item.getName(),
                                item.getStock(),
                                "rest"));
            }

            if(item.getStock() == 0) {

                publisher.publish(
                        new StockEvent(
                                "out_of_stock",
                                item.getName(),
                                0,
                                "rest"));
            }


            return new PurchaseResponse(
                    true,
                    item.getStock(),
                    "Purchase successful");
        }
        finally {
            lock.unlock();
        }
    }

    public PurchaseResponse cancel(
            Long itemId,
            int quantity) {

        lock.lock();

        try {

            Item item = items.get(itemId);

            if (item == null) {
                return new PurchaseResponse(
                        false,
                        0,
                        "Item not found");
            }

            item.setStock(
                    item.getStock() + quantity);

            publisher.publish(
                    new StockEvent(
                            "cancel",
                            item.getName(),
                            item.getStock(),
                            "rest"));

            return new PurchaseResponse(
                    true,
                    item.getStock(),
                    "Cancel successful");
        }
        finally {
            lock.unlock();
        }
    }
}