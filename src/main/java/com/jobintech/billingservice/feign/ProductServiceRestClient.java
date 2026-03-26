package com.jobintech.billingservice.feign;

import com.jobintech.billingservice.modele.Product;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductServiceRestClient {
    @GetMapping("/products/{id}")
    @CircuitBreaker(name = "inventory-breaker", fallbackMethod = "getDefaultProduct")
    public Product getProductById(@PathVariable(name = "id") Long productId);
    public default Product getDefaultProduct(Long productId,Exception exception)

    {
        return  Product.builder().id(productId).build();
    }
}
