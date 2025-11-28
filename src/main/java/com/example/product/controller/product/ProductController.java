package com.example.product.controller.product;

import com.example.product.dto.ProductRequestDTO;
import com.example.product.model.Product;
import com.example.product.response.ApiResponse;
import com.example.product.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Product API")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(
            summary = "Create a new product",
            description = "Creates a new product using the provided product details."
    )
    public ResponseEntity<ApiResponse<Product>> createProduct(@Valid @RequestBody ProductRequestDTO dto) {

        Product savedProduct = productService.createProduct(dto);

        ApiResponse<Product> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "Product created successfully",
                savedProduct
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update existing product",
            description = "Updates the details of an existing product using its ID."
    )
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO dto) {

        Product updatedProduct = productService.updateProduct(id, dto);

        ApiResponse<Product> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Product updated successfully",
                updatedProduct
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a product",
            description = "Deletes a product by its ID."
    )
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        ApiResponse<Void> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Product deleted successfully",
                null
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get product by ID",
            description = "Fetches the details of a product using its ID."
    )
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable Long id) {

        Product product = productService.getProductById(id);

        ApiResponse<Product> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Product fetched successfully",
                product
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(
            summary = "Get all products",
            description = "Fetches all products available in the system."
    )
    public ResponseEntity<ApiResponse<List<Product>>> getProductList() {

        List<Product> products = productService.getProductList();

        ApiResponse<List<Product>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Products fetched successfully",
                products
        );

        return ResponseEntity.ok(response);
    }
}
