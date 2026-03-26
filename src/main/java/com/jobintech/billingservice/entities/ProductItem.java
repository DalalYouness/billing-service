package com.jobintech.billingservice.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jobintech.billingservice.modele.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product_items")
@Getter
@Setter //bach yqdr ydir provider mapping obket relationne
@AllArgsConstructor
@NoArgsConstructor @Builder
@ToString
public class ProductItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Integer quantity; //pour ne pas donner 0 comme valeur par default
    private Long productId;
    private Double price;
    @ManyToOne(fetch = FetchType.LAZY)
    //meme si on a ajouté lazy le problème c'est au niveau de serialisation json
    //parce que jaxb mnin aybghi ydir serialization ghaydir getBill hna ghadi ydeclencher
    //le proxy o hibernate une fois ghaychouf 3ayatna liha ghays7abna bghina njibo les donné
    //ghaysift request
    // onrado lbal 7ta mnin drna json ignore o bghina ntb3o bill f la console ta7na f stack over flow
    // parce que to string hta hiya kadir getBill tlancat request o bqa tamak
    //la solution hiya
    @ToString.Exclude
    @JsonIgnore
    private Bill bill;
    @Transient Product product;
}
