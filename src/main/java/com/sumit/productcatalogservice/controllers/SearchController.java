package com.sumit.productcatalogservice.controllers;

import com.sumit.productcatalogservice.dtos.SearchRequest;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.services.ISearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SearchController {


    @Autowired
    private ISearchService searchService;

    @PostMapping("/search")
    Page<Product> searchProducts(@RequestBody SearchRequest searchRequest) {
        return searchService.searchProducts(searchRequest.getQuery(), searchRequest.getPageNo(), searchRequest.getPageSize(), searchRequest.getSortParams());
    }
}
