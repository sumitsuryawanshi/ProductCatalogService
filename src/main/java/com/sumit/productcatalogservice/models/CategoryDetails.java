package com.sumit.productcatalogservice.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class CategoryDetails extends BaseModel{
    private String name;
    private String description;

}
