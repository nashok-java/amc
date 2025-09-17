package com.amc.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Audited
@Getter
@Setter
@Entity
@Table(name = "product_group")
public class ProductGroup extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_group_id", nullable = false)
    private Integer productGroupId;

    @Column(name = "product_group_name", nullable = false, length = 100)
    private String productGroupName;

    @Column(name = "product_group_description")
    private String productGroupDescription;

}