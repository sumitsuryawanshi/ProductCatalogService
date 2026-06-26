package com.sumit.productcatalogservice.services;

import com.sumit.productcatalogservice.dtos.UserDTO;
import com.sumit.productcatalogservice.exceptions.ProductNotExistsException;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.models.State;
import com.sumit.productcatalogservice.repositories.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service("storageProductService")
public class StorageProductService implements IProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }


    @Override
    public Product getProductById(Long id) throws ProductNotExistsException {
        Optional<Product> optionalProduct = productRepo.findById(id);
        if (optionalProduct.isEmpty()) {
            throw new ProductNotExistsException("Product does not exist");
        } else {
            return optionalProduct.get();
        }
    }

    @Override
    public Product creatProduct(Product product) {
        if (product.getId() != null) {
            Optional<Product> optionalProduct = productRepo.findById(product.getId());
            if (optionalProduct.isPresent()) {
                throw new RuntimeException("Product with product id : " + product.getId() + " is already exist");
            }
        }
        return productRepo.save(product);
    }

    @Override
    public Boolean deleteProductById(Long id) {
        Optional<Product> optionalProduct=productRepo.findById(id);
        if(optionalProduct.isEmpty()){
            throw new RuntimeException("Product with id : "+id+" does not exist");
        }else{
            Product product=optionalProduct.get();
            product.setState(State.DELETED);
            productRepo.save(product);
            return true;
        }
    }

    @Override
    public Product replaceProduct(Product newProduct, Long id) {
        return null;
    }

    public Product getProductBasedOnUserScope(Long productId, Long userId){
        Optional<Product> optionalProduct=productRepo.findById(productId);
        if(optionalProduct.isPresent()){
            return optionalProduct.get();
        }
        System.out.println("Product is not listed so checking with userId");
        try {
            UserDTO userDTO=restTemplate.getForEntity(
                    "http://UserAuthService/users/{userId}",
                    UserDTO.class,
                    userId
            ).getBody();
            if(userDTO.getRoles().getFirst().getName().equals("DEFAULT")){
                return productRepo.findById(52L).get();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

}
