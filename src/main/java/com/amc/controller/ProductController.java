package com.amc.controller;

import com.amc.request.dto.ProductRequestDTO;
import com.amc.response.dto.ProductResponseDTO;
import com.amc.service.ProductService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing products.
 *
 * <p>This controller provides endpoints for:
 * <ul>
 *     <li>Fetching all products</li>
 *     <li>Fetching a single product by its ID</li>
 *     <li>Creating new products</li>
 *     <li>Updating existing products</li>
 * </ul>
 *
 * <p>All endpoints are prefixed with <b>/api/amc</b>.
 * The controller delegates business logic to {@link ProductService}.
 *
 * <p>HTTP responses are wrapped in {@link ResponseEntity} for flexibility
 * in returning status codes and response data.
 */
@Slf4j
@RestController
@RequestMapping("api/amc")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Fetches all available products.
     *
     * <p>Endpoint: <b>GET /api/amc/products</b>
     *
     * @return {@link ResponseEntity} containing a list of {@link ProductResponseDTO}
     */
    @GetMapping("products")
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.findAllProducts());
    }

    /**
     * Fetches a single product by its ID.
     *
     * <p>Endpoint: <b>GET /api/amc/product/by-id{id}</b>
     *
     * @param id the unique product ID (must be numeric)
     * @return {@link ResponseEntity} containing {@link ProductResponseDTO}
     */
    @GetMapping("product/by-id{id:\\d+}")
    public ResponseEntity<ProductResponseDTO> getProductById(@Valid@PathVariable Integer id) {
        return ResponseEntity.ok(productService.findProductById(id));
    }

    /**
     * Creates a new product.
     *
     * <p>Endpoint: <b>POST /api/amc/product/create</b>
     *
     * @param productRequestDTO the request body containing product details
     * @return {@link ResponseEntity} containing the newly created {@link ProductResponseDTO}
     */
    @PostMapping("product/create")
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        ProductResponseDTO productResponseDTO = productService.saveProduct(productRequestDTO);
        return ResponseEntity.ok(productResponseDTO);
    }

    /**
     * Updates an existing product by ID.
     *
     * <p>Endpoint: <b>POST /api/amc/product/update</b>
     *
     * @param productRequestDTO the request body containing updated product details
     * @return {@link ResponseEntity} containing the updated {@link ProductResponseDTO}
     */
    @PostMapping("product/update")
    public ResponseEntity<ProductResponseDTO> updateProductById(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        ProductResponseDTO productResponseDTO = productService.updateProduct(productRequestDTO);
        return ResponseEntity.ok(productResponseDTO);
    }
}
