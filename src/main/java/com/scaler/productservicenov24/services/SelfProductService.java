package com.scaler.productservicenov24.services;

import com.scaler.productservicenov24.exceptions.ProductNotFoundException;
import com.scaler.productservicenov24.models.Category;
import com.scaler.productservicenov24.models.Product;
import com.scaler.productservicenov24.repositories.CategoryRepository;
import com.scaler.productservicenov24.repositories.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("selfProductService")
@Primary
public class SelfProductService implements ProductService {

    private final SimpleAsyncTaskExecutor applicationTaskExecutor = new SimpleAsyncTaskExecutor();
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public SelfProductService(ProductRepository productRepository,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException {
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isEmpty()) {
            throw new ProductNotFoundException("Product with Id: " + productId + " not found");
        }
        return optionalProduct.get();
    }

    @Override
    public Page<Product> getAllProducts(int pageNumber, int pageSize) {
        return productRepository.findAll(
                PageRequest.of(pageNumber,
                        pageSize)
        );
    }

    @Override
    public Product createProduct(Product product) {
        if (product.getCategory() != null) {
            if (product.getCategory().getId() == null) {
                Category category = product.getCategory();
                String categoryValue = category.getValue();

                Optional<Category> optionalCategory = categoryRepository.findByValue(categoryValue);
                if (optionalCategory.isEmpty()) {
                    category = categoryRepository.save(category);
                    product.setCategory(category);
                } else {
                    product.setCategory(optionalCategory.get());
                }
            }
        } else {
            throw new RuntimeException("Category can't be empty while creating a Product.");
        }
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        // implement if needed
    }

    @Override
    public void updateProduct(Long productId, Product product) {
        // implement if needed
    }

    @Override
    public void replaceProduct(Long productId, Product product) {
        // implement if needed
    }
}

