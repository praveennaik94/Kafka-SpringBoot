package com.kafka.orderservice.controller;

import com.kafka.orderservice.model.Order;
import com.kafka.orderservice.producer.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducer orderProducer;

    @PostMapping
    public String createOrder(@RequestBody Order order) {

        orderProducer.sendOrder(order);

        return "Order sent to Kafka successfully";
    }
}