package com.sumit.productcatalogservice.services;

import com.sumit.productcatalogservice.dtos.SortParams;
import com.sumit.productcatalogservice.models.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ISearchService {
    Page<Product> searchProducts(String query, int pageNo, int pageSize, List<SortParams> sortParams);
}
