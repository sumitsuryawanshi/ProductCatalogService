package com.sumit.productcatalogservice.services;

import com.sumit.productcatalogservice.exceptions.ProductNotExistsException;
import com.sumit.productcatalogservice.models.Product;

import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id) throws ProductNotExistsException;
    Product creatProduct(Product product);
    public Product replaceProduct(Product newProduct, Long id);
    Boolean deleteProductById(Long id);
    Product getProductBasedOnUserScope(Long productId, Long userId);


}
