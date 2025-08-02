package org.alilopez.controller;

import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import org.alilopez.model.Product;
import org.alilopez.service.ProductService;

import java.sql.SQLException;
import java.util.List;

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void getAll(Context ctx) {
        try {
            List<Product> products = productService.getAllProducts();
            ctx.json(products);
        } catch (SQLException e) {
            e.printStackTrace();
            ctx.status(400).result("Error al obtener productos");
        }
    }

    public void create(Context ctx) {
        try {
            Product product = ctx.bodyAsClass(Product.class);
            productService.createProduct(product);
            ctx.status(201).result("Producto creado");
        } catch (Exception e) {
            ctx.status(400).result("Error al crear producto");
        }
    }
}
