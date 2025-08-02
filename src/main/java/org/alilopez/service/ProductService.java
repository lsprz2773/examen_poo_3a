package org.alilopez.service;

import org.alilopez.model.Product;
import org.alilopez.repository.ProductRepository;

import java.sql.SQLException;
import java.util.List;

public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<Product> getAllProducts() throws SQLException {
        return productRepository.findAllProducts();
    }

    public void createProduct(Product product) throws SQLException {
        productRepository.saveProduct(product);
    }
}
