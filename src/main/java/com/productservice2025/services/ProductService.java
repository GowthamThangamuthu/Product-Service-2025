package com.productserviceaug2025.services;

import com.productserviceaug2025.exceptions.ProductNotFoundException;
import com.productserviceaug2025.models.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product getSingleProduct(Long productId) throws ProductNotFoundException;

    Product createProduct(Product product);

    Product replaceProduct(Long productId, Product product);

    Page<Product> getProductsByTitle(String title, int pageNumber, int pageSize);
}
