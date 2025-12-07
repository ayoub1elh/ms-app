package com.ayoub.billingservice.model;

import lombok.*;

/**
 * @author ayoub
 **/
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    private Long id;
    private String name;
    private String email;
}
