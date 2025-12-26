package com.sathya.microservices.reppository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


import com.sathya.microservices.model.CurrencyResponse;

@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyResponse, Long> {

	

}
