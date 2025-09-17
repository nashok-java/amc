package com.amc.repository;

import com.amc.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    @Query("SELECT e FROM Product e JOIN FETCH e.productGroup WHERE e.productID IN :ids")
    List<Product> findAllByIdWithGroup(@Param("ids") List<Integer> ids);

}
