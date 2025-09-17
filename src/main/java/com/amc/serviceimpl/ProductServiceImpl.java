package com.amc.serviceimpl;

import com.amc.common.exception.AmcNoDataFoundException;
import com.amc.request.dto.ProductRequestDTO;
import com.amc.model.Product;
import com.amc.repository.ProductGroupRepository;
import com.amc.repository.ProductRepository;
import com.amc.response.dto.ProductResponseDTO;
import com.amc.service.ProductService;
import com.amc.util.ObjectMapperUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service implementation for managing {@link Product} entities.
 * <p>
 * This class handles business logic related to products, such as:
 * <ul>
 *   <li>Fetching all products</li>
 *   <li>Finding a product by its ID</li>
 *   <li>Saving new products</li>
 *   <li>Updating existing products</li>
 * </ul>
 * <p>
 * It interacts with {@link ProductRepository} for persistence operations and
 * {@link ProductGroupRepository} to associate products with product groups.
 * DTOs are mapped using {@link ObjectMapperUtils}.
 */
@Service
public class ProductServiceImpl implements ProductService {
    private final ObjectMapperUtils objectMapperUtils;
    private final ProductRepository productRepository;
    private final ProductGroupRepository productGroupRepository;

    public ProductServiceImpl(ObjectMapperUtils objectMapperUtils,
                              ProductRepository productRepository,
                              ProductGroupRepository productGroupRepository) {
        this.objectMapperUtils = objectMapperUtils;
        this.productRepository = productRepository;
        this.productGroupRepository = productGroupRepository;
    }

    /**
     * Retrieves all products from the database.
     *
     * @return a list of {@link ProductResponseDTO} representing all products.
     */
    public List<ProductResponseDTO> findAllProducts() {
        return objectMapperUtils.mapAll(productRepository.findAll(), ProductResponseDTO.class);
    }

    /**
     * Finds a product by its ID.
     *
     * @param productId the unique identifier of the product.
     * @return {@link ProductResponseDTO} containing the product details.
     * @throws AmcNoDataFoundException if no product is found for the given ID.
     */
    public ProductResponseDTO findProductById(Integer productId) {
        Optional<Product> product = Optional.ofNullable(productRepository.findById(productId)
                .orElseThrow(() -> new AmcNoDataFoundException("No data found for the given input ")));
        return objectMapperUtils.map(product.get(), ProductResponseDTO.class);
    }

    /**
     * Saves a new product based on the provided request DTO.
     *
     * @param productRequestDTO the request object containing product details.
     * @return {@link ProductResponseDTO} representing the saved product.
     */
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product();

        // Set product group if exists
        product.setProductGroup(productGroupRepository.findById(productRequestDTO.getProductGroupId()).orElse(null));
        product.setProductCode(productRequestDTO.getProductCode());
        product.setProductName(productRequestDTO.getProductName());
        product.setIsActive(productRequestDTO.getIsActive());

        product = productRepository.save(product);
        return objectMapperUtils.map(product, ProductResponseDTO.class);
    }

    /**
     * Updates an existing product with the provided details.
     *
     * @param productRequestDTO the request object containing updated product details.
     * @return {@link ProductResponseDTO} representing the updated product.
     */
    @Override
    public ProductResponseDTO updateProduct(ProductRequestDTO productRequestDTO) {
        Product existingProduct = new Product();

        // Set product group if exists
        existingProduct.setProductGroup(productGroupRepository.findById(productRequestDTO.getProductGroupId()).orElse(null));

        // Update fields from DTO
        existingProduct.setProductCode(productRequestDTO.getProductCode());
        existingProduct.setProductName(productRequestDTO.getProductName());
        existingProduct.setIsActive(productRequestDTO.getIsActive());

        // Save updated product
        Product savedProduct = productRepository.save(existingProduct);

        // Convert entity to response DTO
        return objectMapperUtils.map(savedProduct, ProductResponseDTO.class);
    }
}
