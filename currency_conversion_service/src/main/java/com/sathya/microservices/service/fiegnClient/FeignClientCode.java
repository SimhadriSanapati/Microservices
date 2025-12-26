package com.sathya.microservices.service.fiegnClient;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sathya.microservices.model.CurrencyExchange;
@FeignClient(name ="currency-exchange-service")

public interface FeignClientCode {
	
@GetMapping("/api/v1/currency/exchange/from/{from}/to/{to}")
CurrencyExchange getCurrencyExchange(@PathVariable("from") String from, @PathVariable("to") String to);

}
  