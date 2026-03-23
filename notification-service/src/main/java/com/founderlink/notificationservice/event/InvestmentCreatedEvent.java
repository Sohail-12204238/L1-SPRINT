package com.founderlink.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvestmentCreatedEvent {
	private Long startupId;
    private Long investorId;
    private Double amount;
}
