package com.jobintech.billingservice;

import com.jobintech.billingservice.entities.Bill;
import com.jobintech.billingservice.entities.ProductItem;
import com.jobintech.billingservice.feign.CustomerServiceRestClient;
import com.jobintech.billingservice.modele.Customer;
import com.jobintech.billingservice.repository.BillRepository;
import com.jobintech.billingservice.repository.ProductItemRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(BillRepository billRepository,
                                 ProductItemRepository productItemRepository) throws Exception {
        return (args) -> {
            List<Long> customerIds = Arrays.asList(1L, 2L, 3L);
            List<Long> productsIds = Arrays.asList(1L, 2L, 3L);

            customerIds.forEach(customerId -> {
                Bill bill = new Bill();
                bill.setCustomerId(customerId);
                bill.setDate(LocalDateTime.now());
                billRepository.save(bill);
                productsIds.forEach(productId -> {
                    ProductItem productItem = new ProductItem();
                    productItem.setProductId(productId);
                    productItem.setQuantity(2 * new Random().nextInt(10));
                    productItem.setPrice(Math.random() * 9);
                    productItem.setBill(bill);
                    productItemRepository.save(productItem);
                });
            });
        };


    }
}
