package com.sumit.productcatalogservice.dtos;

import lombok.Data;

@Data
public class SortParams {
    private String paramName;
    private SortType sortType;
}
