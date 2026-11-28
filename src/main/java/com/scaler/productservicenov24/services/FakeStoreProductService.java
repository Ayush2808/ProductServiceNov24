package com.scaler.productservicenov24.services;

import com.scaler.productservicenov24.dtos.FakeStoreProductDto;
import com.scaler.productservicenov24.exceptions.ProductNotFoundException;
import com.scaler.productservicenov24.models.Category;
import com.scaler.productservicenov24.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
//@Primary
public class FakeStoreProductService implements ProductService{
    private RestTemplate restTemplate;
    private RedisTemplate<String, Object> redisTemplate;

    public FakeStoreProductService(RestTemplate restTemplate, RedisTemplate<String, Object> redisTemplate) {
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
    }
    @Override
    public Product getSingleProduct(Long productId) throws ProductNotFoundException{
//        throw new ProductNotFoundException("Something went wrong");
//         RestTemplate restTemplate = new RestTemplate();
        //try to fetch product from redis cache
//        Product product = (Product) redisTemplate.opsForHash().get("PRODUCTS", "PRODUCT_" + productId);
//        if(product != null){
//            return product;
//        }


//        FakeStoreProductDto fakeStoreProductDto = restTemplate.getForObject(
//                  "https://fakestoreapi.com/products/" + productId,
//                    FakeStoreProductDto.class
//                );

//        product = convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
//
//        redisTemplate.opsForHash().put("PRODUCTS", "PRODUCT_" + productId, product);
//         return convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
       String response = restTemplate.getForObject("http://userservicedec24/users/sample", String.class);
//        return convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
        return new Product();


    }

    @Override
    public Page<Product> getAllProducts(int pageNumber, int pageSize) {
        FakeStoreProductDto[] fakeStoreProductDtos =
                restTemplate.getForObject(
                        "https://fakestoreapi.com/products",
                        FakeStoreProductDto[].class

                );
        List<Product> products = new ArrayList<>();


        for(FakeStoreProductDto fakeStoreProductDto : fakeStoreProductDtos ) {
            products.add(convertFakeStoreProductDtoToProduct(fakeStoreProductDto));
        }
        return new PageImpl<>(products);
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public void deleteProduct(Long productId) {

    }

    @Override
    public void updateProduct(Long productId, Product product) {

    }

    @Override
    public void replaceProduct(Long productId, Product product) {

    }
    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setCategory(new Category());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setImage(fakeStoreProductDto.getImage());
        product.setId(fakeStoreProductDto.getId());
        product.getCategory().setValue(fakeStoreProductDto.getCategory());

        return product;
    }
}
