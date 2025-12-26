package com.sathya.microservices.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.microservices.model.CurrencyRequest;
import com.sathya.microservices.model.CurrencyResponse;
import com.sathya.microservices.service.CurrencyService;

@RestController
@RequestMapping("/api/v1/conversion")
public class CurrencyController {

    @Autowired
    private CurrencyService currencyService;

    @PostMapping("/finalamount")
    public ResponseEntity<CurrencyResponse> convertCurrency(@RequestBody CurrencyRequest currencyRequest) {
        CurrencyResponse response = currencyService.convertCurrency (currencyRequest);
        
        return ResponseEntity.ok(response);
    }
}
