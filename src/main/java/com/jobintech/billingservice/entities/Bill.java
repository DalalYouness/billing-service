package com.jobintech.billingservice.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jobintech.billingservice.modele.Customer;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

//mnin kangolo entities hit les donnés li mkhaznin homa des tables f la base
// o ghadi njibha l app dyali bach nkhdm elihom ORM kankhznhom f class li homa l entities
@Entity
@Table(name = "bills")
@Getter @Setter //bach yqdr ydir provider mapping obket relationne
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime date;
    private Long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItems;
    @Transient Customer customer;
}
