package com.sumit.productcatalogservice.services;

import com.sumit.productcatalogservice.dtos.SortParams;
import com.sumit.productcatalogservice.dtos.SortType;
import com.sumit.productcatalogservice.models.Product;
import com.sumit.productcatalogservice.repositories.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService implements ISearchService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Page<Product> searchProducts(String query, int pageNo, int pageSize, List<SortParams> sortParams) {
        Sort sort = Sort.unsorted();
        if (sortParams != null && !sortParams.isEmpty()) {
            if (sortParams.getFirst().getSortType().equals(SortType.ASC)) {
                sort = Sort.by(sortParams.getFirst().getParamName()).ascending();
            } else {
                sort = Sort.by(sortParams.getFirst().getParamName()).descending();
            }
            for (int i = 1; i < sortParams.size(); i++) {
                if(sortParams.get(i).getSortType().equals(SortType.ASC)){
                    sort=sort.and(Sort.by(sortParams.get(i).getParamName()).ascending());
                }else{
                    sort=sort.and(Sort.by(sortParams.get(i).getParamName()).descending());
                }
            }
        }
        Pageable pageable= PageRequest.of(pageNo,pageSize,sort);
        return productRepo.findByName(query,pageable);
    }
}
