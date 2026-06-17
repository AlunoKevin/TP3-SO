package com.tp.inventory.dto;

public class PurchaseResponse {

    private boolean success;
    private int remaining;
    private String message;

    public PurchaseResponse(
            boolean success,
            int remaining,
            String message) {

        this.success = success;
        this.remaining = remaining;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getRemaining() {
        return remaining;
    }

    public String getMessage() {
        return message;
    }
}