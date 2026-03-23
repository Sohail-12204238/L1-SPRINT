package com.founderlink.investmentservice.publisher;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.founderlink.investmentservice.config.RabbitMQConfig;
import com.founderlink.investmentservice.event.InvestmentCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InvestmentEventPublisher {
	private final RabbitTemplate rabbitTemplate;
	
	public void publishInvestmentEvent(InvestmentCreatedEvent createdEvent) {
		rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, createdEvent);
	}
}
