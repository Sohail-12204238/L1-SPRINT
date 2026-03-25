package com.founderlink.notificationservice.event;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvestmentCreatedEvent implements Serializable{
	private Long startupId;
    private String investorEmail;
    private Double amount;
}
