package com.ayoub.inventoryservice.repository;

import com.ayoub.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * @author ayoub
 **/
@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, Long> {
}
