package com.tp.inventory.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.tp.inventory.dto.PurchaseResponse;
import com.tp.inventory.model.Item;
import com.tp.inventory.service.InventoryService;

@Controller
public class InventoryGraphQLController {

    private final InventoryService inventoryService;

    public InventoryGraphQLController(
            InventoryService inventoryService) {

        this.inventoryService = inventoryService;
    }

    @QueryMapping
    public List<Item> items() {

        return inventoryService.listItems();
    }

    @QueryMapping
    public Item item(
            @Argument Long id) {

        return inventoryService.getItem(id);
    }

    @MutationMapping
    public PurchaseResponse purchase(
            @Argument Long itemId,
            @Argument int quantity) {

        return inventoryService.purchase(
                itemId,
                quantity);
    }

    @MutationMapping
    public PurchaseResponse cancel(
            @Argument Long itemId,
            @Argument int quantity) {

        return inventoryService.cancel(
                itemId,
                quantity);
    }
}