package com.scaler.productservicenov24;

import com.scaler.productservicenov24.models.Category;
import com.scaler.productservicenov24.models.Product;
import com.scaler.productservicenov24.repositories.CategoryRepository;
import com.scaler.productservicenov24.repositories.ProductRepository;
import com.scaler.productservicenov24.repositories.projections.ProductWithTitleAndPrice;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class ProductServiceNov24ApplicationTests {
//    @Autowired
//    private ProductRepository productRepository;
//
//    @Autowired
//    private CategoryRepository categoryRepository;
//
//    @Test
//    void contextLoads() {
//    }
//
//    @Test
//    void testQuery(){
//        ProductWithTitleAndPrice productWithTitleAndPrice =
//                productRepository.getTitleAndPriceById(1L);
//        System.out.println(productWithTitleAndPrice.getTitle());
//        System.out.println(productWithTitleAndPrice.getPrice());
//        System.out.println("---------------------------------");
//
//    }
//
//    @Test
//    @Transactional
//    void testCategoryProducts() {
//        Optional<Category> optionalCategory = categoryRepository.findById(1L);
//        List<Product> products = optionalCategory.get().getProducts();
//        for(Product product : products){
//            System.out.println(product.getTitle());
//        }
//        System.out.println("DEBUG");
//    }

}
