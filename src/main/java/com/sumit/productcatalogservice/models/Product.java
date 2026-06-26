package com.sumit.productcatalogservice.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.sumit.productcatalogservice.dtos.CategoryDTO;
import com.sumit.productcatalogservice.dtos.FakeStoreProductDTO;
import com.sumit.productcatalogservice.dtos.ProductDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private Category category;

    public Product(String name, String description, Double price, String imageUrl, Category category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    public Product() {
    }

    public ProductDTO toProductDto(){
        ProductDTO productDTO=new ProductDTO();
        productDTO.setName(this.getName());
        productDTO.setDescription(this.getDescription());
        productDTO.setPrice(this.getPrice());
        productDTO.setImageUrl(this.getImageUrl());

        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setName(this.category.getName());
        categoryDTO.setDescription(this.category.getDescription());
        productDTO.setCategoryDTO(categoryDTO);
        return productDTO;
    }

    public FakeStoreProductDTO toFakeStoreProduct(){
        FakeStoreProductDTO fakeStoreProductDTO=new FakeStoreProductDTO();

        fakeStoreProductDTO.setId(this.getId());
        fakeStoreProductDTO.setTitle(this.getName());
        fakeStoreProductDTO.setDescription(this.getDescription());
        fakeStoreProductDTO.setCategory(this.getCategory().getName());
        fakeStoreProductDTO.setPrice(this.getPrice());
        fakeStoreProductDTO.setImage(this.getImageUrl());

        return fakeStoreProductDTO;
    }
}
