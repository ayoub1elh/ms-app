package com.ayoub.customerservice.repository;

import com.ayoub.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * @author ayoub
 **/
@RepositoryRestResource
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
