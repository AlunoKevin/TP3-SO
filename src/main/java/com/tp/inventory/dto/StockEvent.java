package com.tp.inventory.dto;

public class StockEvent {

    private String event;
    private String item;
    private int stock;
    private String origin;

    public StockEvent(
            String event,
            String item,
            int stock,
            String origin) {

        this.event = event;
        this.item = item;
        this.stock = stock;
        this.origin = origin;
    }

    public String getEvent() {
        return event;
    }

    public String getItem() {
        return item;
    }

    public int getStock() {
        return stock;
    }

    public String getOrigin() {
        return origin;
    }
}