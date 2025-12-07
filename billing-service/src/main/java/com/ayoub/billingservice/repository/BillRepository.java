package com.ayoub.billingservice.repository;

import com.ayoub.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * @author ayoub
 **/
@RepositoryRestResource
public interface BillRepository extends JpaRepository<Bill, Long> {
}
