package com.sumit.productcatalogservice.dtos;

import com.sumit.productcatalogservice.models.Category;
import com.sumit.productcatalogservice.models.Product;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductDTO {
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private CategoryDTO categoryDTO;

    public Product toProduct(){
        Product product=new Product();
        product.setName(this.getName());
        product.setDescription(this.getDescription());
        product.setPrice(this.getPrice());
        product.setImageUrl(this.getImageUrl());

        CategoryDTO categoryDTO=this.categoryDTO;
        if(categoryDTO !=null){
            Category category=new Category();
            category.setName(categoryDTO.getName());
            category.setDescription(categoryDTO.getDescription());
            product.setCategory(category);
        }
        return product;
    }
}
