package com.amc.service;

import com.amc.request.dto.ProductRequestDTO;
import com.amc.response.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    public List<ProductResponseDTO> findAllProducts();

    public ProductResponseDTO findProductById(Integer productId);

    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO);

    ProductResponseDTO updateProduct(ProductRequestDTO productRequestDTO);

}
