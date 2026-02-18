package com.klu.retailordermanagementsystem.service;

import com.klu.retailordermanagementsystem.model.Product;
import com.klu.retailordermanagementsystem.model.Category;
import com.klu.retailordermanagementsystem.repository.ProductRepository;
import com.klu.retailordermanagementsystem.repository.CategoryRepository;
import com.klu.retailordermanagementsystem.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findByIsActiveTrue();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));
    }

    public Product createProduct(Product product, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found"));

        product.setCategory(category);
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product product = getProductById(id);
        product.setName(updated.getName());
        product.setDescription(updated.getDescription());
        product.setUnitPrice(updated.getUnitPrice());
        product.setBrand(updated.getBrand());
        return productRepository.save(product);
    }

    public void updateStock(Long id, int quantity) {
        Product product = getProductById(id);
        product.setStockQuantity(quantity);
        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false);
        productRepository.save(product);
    }
}
