package com.ayoub.billingservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import com.ayoub.billingservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author ayoub
 **/
@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerServiceRestClient {
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "CUSTOMER-SERVICE", fallbackMethod = "getDefaultCustomer")
    Customer findCustomerById(@PathVariable("id") Long id);

    default Customer getDefaultCustomer(Long id,Exception e) {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName("Default Customer name");
        customer.setEmail("default@gmail.com");
        return customer;
    }
}
