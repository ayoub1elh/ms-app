package com.ayoub.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import com.ayoub.billingservice.model.Customer;

import java.util.Date;
import java.util.List;

/**
 * @author ayoub
 **/
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Bill {
    @Id @GeneratedValue
    private Long id;
    private Date billingDate;
    private long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItems;
    @Transient
    private Customer customer;
}
