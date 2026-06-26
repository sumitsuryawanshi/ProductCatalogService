package com.sumit.productcatalogservice.mappers;

import com.sumit.productcatalogservice.dtos.FakeStoreProductDTO;
import com.sumit.productcatalogservice.models.Category;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.models.State;
import org.springframework.stereotype.Component;

@Component
public class DTOMappers {

    public Product convertToProduct(FakeStoreProductDTO dto){
        Product product=new Product();

        product.setId(dto.getId());
        product.setState(State.ACTIVE);
        product.setName(dto.getTitle());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setImageUrl(dto.getImage());

//        Map the nested category.
        if(dto.getCategory()!=null){
            Category category=new Category();
            category.setName(dto.getCategory());
            product.setCategory(category);
        }

        return product;
    }
}
