package com.sumit.productcatalogservice.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@MappedSuperclass
public abstract class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Long createdAt;
    private Long lastUpdatedAt;
    private State state;
}

/*
Bunch of entities
most of the entities will have common attributes like
id, createdAt, updatedAt, createdBy, updatedBy etc.
 * */
