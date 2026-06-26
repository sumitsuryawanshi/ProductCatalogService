package com.sumit.productcatalogservice.repositories;

import com.sumit.productcatalogservice.models.Product;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepoTest {

    @Autowired
    private ProductRepo productRepo;

    @Test
    @Transactional
    public void testJpaMethods(){
//        List<Product> products=productRepo.findByPriceBetween(10.00,500.0);
//        System.out.println(products);

//        List<Product> products=productRepo.findAllByOrderByPrice();
//        System.out.println(products);

        String description=productRepo.getDiscriptionWhereIdIs(52L);
        System.out.println();
    }
}