
package com.scaler.productservicenov24.controllers;

import com.scaler.productservicenov24.controllers.ProductController;
import com.scaler.productservicenov24.exceptions.ProductNotFoundException;
import com.scaler.productservicenov24.models.Product;
import com.scaler.productservicenov24.services.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {
//    @InjectMocks
//    private ProductController productController;
//
//    @Mock
//    private ProductService productService;
//
//    @Test
//    void getSingleProductTest() throws ProductNotFoundException {
//        Product expectedProduct = new Product();
//        expectedProduct.setTitle("iPhone 15 pro");
//        expectedProduct.setPrice(100000.0);
//        expectedProduct.setDescription("Apple");
//
//        when(productService.getSingleProduct(10L)).thenReturn(expectedProduct);
//
//        Product actualProduct = productController.getSingleProduct(10L);
//        assertEquals(expectedProduct, actualProduct);
//    }
//
//    @Test
//    void getAllProductsTest() {
//        Product p1 = new Product();
//        p1.setTitle("iPhone 14 pro");
//        p1.setPrice(100000.0);
//
//        Product p2 = new Product();
//        p2.setTitle("iPhone 15 pro");
//        p2.setPrice(110000.0);
//
//        Product p3 = new Product();
//        p3.setTitle("iPhone 16 pro");
//        p3.setPrice(120000.0);
//
//        List<Product> expectedProducts = new ArrayList<>();
//        expectedProducts.add(p1);
//        expectedProducts.add(p2);
//        expectedProducts.add(p3);
//
//        when(productService.getAllProducts()).thenReturn(expectedProducts);
//        List<Product> actualProducts = productController.getAllProducts();
//        assertEquals(expectedProducts.size(), actualProducts.size());
//
//        for(int i=0; i<expectedProducts.size(); i++) {
//            assertEquals(expectedProducts.get(i), actualProducts.get(i));
//        }
//
//    }
//
//    @Test
//    void createProduct() {
//    }
//
//    @Test
//    void deleteProduct() {
//    }
//
//    @Test
//    void updateProduct() {
//    }
//
//    @Test
//    void replaceProduct() {
//    }
}