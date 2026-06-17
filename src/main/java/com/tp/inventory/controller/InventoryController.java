package com.tp.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import com.tp.inventory.dto.PurchaseRequest;
import com.tp.inventory.dto.PurchaseResponse;
import com.tp.inventory.model.Item;
import com.tp.inventory.service.InventoryService;

@RestController
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/items")
    public List<Item> getItems() {
        return inventoryService.listItems();
    }

    @GetMapping("/items/{id}")
    public Item getItem(@PathVariable Long id) {
        return inventoryService.getItem(id);
    }

    @PostMapping("/purchase")
    public PurchaseResponse purchase(
            @RequestBody PurchaseRequest request) {

        return inventoryService.purchase(
                Long.parseLong(request.getItem()),
                request.getQuantity());
    }

    @PostMapping("/cancel")
    public PurchaseResponse cancel(
            @RequestBody PurchaseRequest request) {

        return inventoryService.cancel(
                Long.parseLong(request.getItem()),
                request.getQuantity());
    }
}