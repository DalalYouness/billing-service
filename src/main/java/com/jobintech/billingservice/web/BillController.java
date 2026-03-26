package com.jobintech.billingservice.web;

import com.jobintech.billingservice.entities.Bill;
import com.jobintech.billingservice.entities.ProductItem;
import com.jobintech.billingservice.feign.CustomerServiceRestClient;
import com.jobintech.billingservice.feign.ProductServiceRestClient;
import com.jobintech.billingservice.modele.Customer;
import com.jobintech.billingservice.modele.Product;
import com.jobintech.billingservice.repository.BillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BillController {

    private final BillRepository  billRepository;
    private final CustomerServiceRestClient customerServiceRestClient;
    private final ProductServiceRestClient productServiceRestClient;

    @GetMapping("/bills/{id}")
    public Bill getBill(@PathVariable(name = "id") Long billId) {
        Bill bill = billRepository.findById(billId).orElse(null);
        bill.setCustomer(customerServiceRestClient.findCustomerById(bill.getCustomerId()));
        bill.getProductItems().forEach(productItem->{
            productItem.setProduct(productServiceRestClient.getProductById(productItem.getProductId()));
        });
        return bill;
    }
}
