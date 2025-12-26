package com.sathya.CurrencyExchnage.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathya.CurrencyExchnage.model.CurrencyExchange;


public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {
	
	public Optional<CurrencyExchange> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);

}
