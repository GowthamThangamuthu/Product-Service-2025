package com.productserviceaug2025;

import com.productserviceaug2025.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductServiceAug25ApplicationTests {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void contextLoads() {
    }


//    @Test
//    public void testQuery() {
//        List<ProductWithTitleAndPrice> productWithTitleAndPrices =
//                productRepository.findTitleAndPriceById();
//
//
//        for (ProductWithTitleAndPrice productWithTitleAndPrice : productWithTitleAndPrices) {
//            System.out.println(productWithTitleAndPrice.getTitle() + " " + productWithTitleAndPrice.getPrice());
//        }
//
//        Optional<Product> optionalProduct = productRepository.findByCategory_Title("mobile");
//
//        System.out.println(optionalProduct.get().getPrice());
//    }

}
