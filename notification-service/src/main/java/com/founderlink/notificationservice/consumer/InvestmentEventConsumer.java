package com.founderlink.notificationservice.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.founderlink.notificationservice.event.InvestmentCreatedEvent;

@Service
public class InvestmentEventConsumer {

    @RabbitListener(queues = "investment-queue")
    public void consume(InvestmentCreatedEvent event) {

        System.out.println("EVENT RECEIVED!");
        System.out.println(event);
    }
}