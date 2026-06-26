package com.sumit.productcatalogservice.controllers;

import com.sumit.productcatalogservice.dtos.ProductDTO;
import com.sumit.productcatalogservice.exceptions.ProductNotExistsException;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    @Qualifier("storageProductService")
    private IProductService productService;


    /*
     * 1. Get details of all products.
     * Type: GET
     * */

    @GetMapping("/products")
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return products.stream().map(Product::toProductDto).toList();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("id") Long id) throws ProductNotExistsException {
        Product product;
//        throw new ProductNotExistsException("Product does not exist");
        product = productService.getProductById(id);
        return ResponseEntity.ok().body(product.toProductDto());
    }

    /*
     * Replace product API.
     * */

    @PutMapping("/products/{id}")
    public ProductDTO updateProduct(@PathVariable Long id, @RequestBody ProductDTO request) {
        return productService.replaceProduct(request.toProduct(), id).toProductDto();
     }

    @PostMapping("/products")
    public ProductDTO createProduct(@RequestBody ProductDTO productDto) {
        Product product=productDto.toProduct();
        return productService.creatProduct(product).toProductDto();
    }


    @GetMapping("/products/{productId}/{userId}")
    public ProductDTO getProductDetailsBasedOnUserScope(@PathVariable Long productId, @PathVariable Long userId){
        System.out.println("Call reaching this api");
        Product product=productService.getProductBasedOnUserScope(productId,userId);
        return product.toProductDto();
    }

}


