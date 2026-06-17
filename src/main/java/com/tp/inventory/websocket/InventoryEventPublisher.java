package com.tp.inventory.websocket;

import com.tp.inventory.dto.StockEvent;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventPublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public InventoryEventPublisher(
            SimpMessagingTemplate messagingTemplate) {

        this.messagingTemplate = messagingTemplate;
    }

    public void publish(StockEvent event) {

        System.out.println(
                "WEBSOCKET EVENT -> "
                        + event.getEvent()
                        + " "
                        + event.getItem()
                        + " stock="
                        + event.getStock());

        messagingTemplate.convertAndSend(
                "/topic/inventory",
                event);
    }
}