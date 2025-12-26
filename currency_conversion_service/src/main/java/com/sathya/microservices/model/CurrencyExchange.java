package com.sathya.microservices.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "currency_exchange")

public class CurrencyExchange {
	
	@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	
    private Long id;
	private String fromCurrency;
	private String toCurrency;
	private double conversionRate;
	
	

}
