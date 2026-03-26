package com.jobintech.billingservice.feign;

import com.jobintech.billingservice.modele.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("CUSTOMER-SERVICE")
//cet objet c'est un rest client qui va communiquer avec customer-service comme un navigateur
public interface CustomerServiceRestClient {

    //le déclencheur de l'api, c'est la méthode, c'est l'inverse de l'api server*
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customer-breaker" , fallbackMethod = "getDefaultCustomer")
    public Customer findCustomerById(@PathVariable(name = "id") Long customerId);

    public default Customer getDefaultCustomer(Long customerId,Exception exception) {
        return Customer.builder()
                .id(customerId)
                .firstName("default firstName")
                .lastName("default lastName")
                .email("default email")
                .build();
    }

}
