package com.sathya.CurrencyExchnage.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.sathya.CurrencyExchnage.model.CurrencyExchange;
import com.sathya.CurrencyExchnage.repository.CurrencyExchangeRepository;

@Service
public class CurrencyExchangeService {

    @Autowired
    private CurrencyExchangeRepository currencyExchangeRepository;
    
      @Cacheable(value = "currencyExchangeCache", key = "#from + '-' + #to")
      
  public Optional<CurrencyExchange> findByFromCurrencyAndToCurrency(String from, String to) {
        System.out.println("Fetching from DB for: " + from + " → " + to);
        
        return currencyExchangeRepository.findByFromCurrencyAndToCurrency(from, to);
    }
}
