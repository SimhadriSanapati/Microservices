package com.sathya.microservices.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.autoconfigure.metrics.MetricsProperties.Web;
import org.springframework.boot.autoconfigure.web.reactive.function.client.WebClientAutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClient;

import com.sathya.microservices.WebClientConfig;
import com.sathya.microservices.model.CurrencyExchange;
import com.sathya.microservices.model.CurrencyRequest;
import com.sathya.microservices.model.CurrencyResponse;
import com.sathya.microservices.reppository.CurrencyRepository;
import com.sathya.microservices.service.fiegnClient.FeignClientCode;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;



@Service
public class CurrencyService {
	
	
	@Autowired
	CurrencyRepository currencyRepository;
	
	@Autowired
	FeignClientCode feignClientCode;

	//@Autowired
	//RestTemplate restTemplate;
	
//	@Autowired
//	private WebClient.Builder webClientBuilder;

	@CircuitBreaker(name="myCircuitBreaker",fallbackMethod="fallBackcalcultionTheConversion" )
	public CurrencyResponse convertCurrency(CurrencyRequest currencyRequest) {
		
//-----------------------***Giving static values ****-----------------------------
//double conversionRate = getConversionRate(currencyRequest.getFromCurrency(),currencyRequest.getToCurrency());
		//double conversionRate=85.8;
		// String Uri = "http://localhost:8005/api/v1/exchange/from/" + currencyRequest.getFromCurrency() +"/to/" + currencyRequest.getToCurrency();

//---------------***Calling with RestTemplate using ip address***-------------------------------------------
		
//		 RestTemplate restTemplate = new RestTemplate();
//ResponseEntity<CurrencyExchange> exchangeObject = restTemplate.getForEntity("http://localhost:8007/api/v1/currency/exchange/from/"+currencyRequest.getFromCurrency()+"/to/"+currencyRequest.getToCurrency(), CurrencyExchange.class);
//		 double conversionRate = exchangeObject.getBody().getConversionRate();
//	      double totalAmount = currencyRequest.getQuantity() * conversionRate;
		
		
//--------------***Calling with web client using ip address***------------------------------------------  
		
//		WebClient webclient = WebClient.create("http://localhost:8007");
//		CurrencyExchange currencyExchange =webclient.get()
//		                                            .uri("/api/v1/currency/exchange/from/{from}/to/{to}","USD","INR")
//		                                            .retrieve()
//                                                    .bodyToMono(CurrencyExchange.class)
//                                                    .block();
//		
//		double conversionRate=currencyExchange.getConversionRate();
//		
//        double totalAmount = currencyRequest.getQuantity() * conversionRate;
		
		
//---------------***Calling with FeignClient using ip address***-----------------------------------------
		
	//CurrencyExchange currencyExchange = feignClientCode.getCurrencyExchange(currencyRequest.getFromCurrency(),currencyRequest.getToCurrency());
		//   double conversionRate =currencyExchange.getConversionRate();
		  // double totalAmount = currencyRequest.getQuantity() * conversionRate;
		
		
		
//------------------***Calling with RestTemplate using application name***---------------------------------
		
//		ResponseEntity<CurrencyExchange> exchangeObject = restTemplate.getForEntity("http://currency-exchange-service/api/v1/currency/exchange/from/"+currencyRequest.getFromCurrency()+"/to/"+currencyRequest.getToCurrency(), CurrencyExchange.class);
//		
//		 double conversionRate = exchangeObject.getBody().getConversionRate();
//	      double totalAmount = currencyRequest.getQuantity() * conversionRate;
//	      
	   
//--------------------***Calling with WebClient using application name***--------------------------------------
		
//         CurrencyExchange currencyExchange = webClientBuilder.build()
//	               .get()
//                 .uri("http://currency-exchange-service/api/v1/currency/exchange/from/{from}/to/{to}",
//		                                           currencyRequest.getFromCurrency(),
//                                                     currencyRequest.getToCurrency())
//	              .retrieve()
//	              .bodyToMono(CurrencyExchange.class)
//	              .block();
//
//	      double conversionRate = currencyExchange.getConversionRate();
//	      double totalAmount = currencyRequest.getQuantity() * conversionRate;
//		
//---------------------***Calling with FeignClient using application name***-------------------------------------
	CurrencyExchange currencyExchange = feignClientCode.getCurrencyExchange(
	            currencyRequest.getFromCurrency(),
	            currencyRequest.getToCurrency());

	        double conversionRate = currencyExchange.getConversionRate();
	        double totalAmount = currencyRequest.getQuantity() * conversionRate;

	  
            CurrencyResponse response= new CurrencyResponse();
             response.setFromCurrency(currencyRequest.getFromCurrency());
             response.setToCurrency(currencyRequest.getToCurrency());
             response.setQuantity(currencyRequest.getQuantity());
             response.setConversionRate(conversionRate);
             response.setTotalAmount(totalAmount);
             response.setLocalDateTime (LocalDateTime.now());

		             
             return currencyRepository.save(response);
	}
	
	
	
	public CurrencyResponse fallBackcalcultionTheConversion(CurrencyRequest currencyRequest ,Throwable throwable ) {
		 CurrencyResponse response= new CurrencyResponse();
         response.setFromCurrency(currencyRequest.getFromCurrency());
         response.setToCurrency(currencyRequest.getToCurrency());
         response.setQuantity(currencyRequest.getQuantity());
         response.setConversionRate(1.0);
         response.setTotalAmount(1*currencyRequest.getQuantity());
         response.setLocalDateTime (LocalDateTime.now());

	             
         return response;
	}

}
