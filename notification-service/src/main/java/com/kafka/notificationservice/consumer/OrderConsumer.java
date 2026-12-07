
package com.kafka.notificationservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )
    public void consumeOrder(String message) {

        System.out.println("================================");
        System.out.println("New Order Received!");
        System.out.println("Order Details: " + message);
        System.out.println("Sending notification...");
        System.out.println("================================");
    }
}
