package com.sathya.CurrencyExchnage.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.CurrencyExchnage.Service.CurrencyExchangeService;
import com.sathya.CurrencyExchnage.model.CurrencyExchange;
import com.sathya.CurrencyExchnage.repository.CurrencyExchangeRepository;


@RestController
@RequestMapping("/api/v1/currency/exchange")
public class CurrencyExchangeController {

//    @Autowired
//    private CurrencyExchangeRepository currencyExchangeRepository;

	@Autowired
	CurrencyExchangeService currencyExchangeService;
	
    @GetMapping("/from/{from}/to/{to}")
    public ResponseEntity<CurrencyExchange> getCurrencyExchange(@PathVariable("from") String from,
                                                                @PathVariable("to") String to) {

  Optional<CurrencyExchange> optionalData =
                         currencyExchangeService.findByFromCurrencyAndToCurrency(from, to);

        if (optionalData.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(optionalData.get());
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }
}
