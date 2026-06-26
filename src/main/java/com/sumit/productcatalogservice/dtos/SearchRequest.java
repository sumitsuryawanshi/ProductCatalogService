package com.sumit.productcatalogservice.dtos;

import lombok.Data;

import java.util.List;

@Data
public class SearchRequest {
    private String query;
    private Integer pageNo;
    private Integer pageSize;
    private List<SortParams> sortParams;
}
