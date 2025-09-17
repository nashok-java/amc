package com.amc.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.envers.Audited;

@Audited
@Entity
@Data
@Table(name = "product")
public class Product extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id", nullable = false)
    private Integer productID;

    @Column(name = "product_code", nullable = false, length = 20)
    private String productCode;

    @Column(name = "product_name", nullable = false, length = 30)
    private String productName;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "product_group_id")
    private ProductGroup productGroup;


}