package com.sumit.productcatalogservice.services;

import com.sumit.productcatalogservice.client.FakeStoreAPIClient;
import com.sumit.productcatalogservice.dtos.FakeStoreProductDTO;
import com.sumit.productcatalogservice.exceptions.ProductNotExistsException;
import com.sumit.productcatalogservice.mappers.DTOMappers;
import com.sumit.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("fakeStoreProductService")
public class FakeStoreProductService implements IProductService {

//    @Autowired
//    private RestTemplate restTemplate;

    @Autowired
    private FakeStoreAPIClient fakeStoreAPIClient;

    @Autowired
    private DTOMappers mapper;

//    public <T> ResponseEntity<T> putForEntity(String url, @Nullable Object request,
//                                              Class<T> responseType, @Nullable Object... uriVariables) throws RestClientException {
//
//        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
//        ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
//        return restTemplate.execute(url, HttpMethod.PUT, requestCallback, responseExtractor, uriVariables);
//    }

    @Override
    public List<Product> getAllProducts() {
//        call fake store APIs.
        List<Product> products = new ArrayList<>();
        String url = "https://fakestoreapi.com/products";
        ResponseEntity<FakeStoreProductDTO[]> fakeStoreProductDTOS = fakeStoreAPIClient.requestForEntity(HttpMethod.GET, url, null, FakeStoreProductDTO[].class);

        if (fakeStoreProductDTOS.getBody() != null && fakeStoreProductDTOS.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            for (FakeStoreProductDTO dto : fakeStoreProductDTOS.getBody()) {
                Product product = mapper.convertToProduct(dto);
                if (product != null) {
                    products.add(product);
                }
            }
            return products;
        }
        return null;
    }

    @Override
    public Product getProductById(Long id) throws ProductNotExistsException {
        String url = "https://fakestoreapi.com/products/{id}";
        ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTO = fakeStoreAPIClient.requestForEntity(HttpMethod.GET, url, null, FakeStoreProductDTO.class, id);
        if (fakeStoreProductDTO.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            if (fakeStoreProductDTO.getBody() != null) {
                return mapper.convertToProduct(fakeStoreProductDTO.getBody());
            } else {
                throw new ProductNotExistsException("Product is not exist for id : " + id);
            }
        }
        throw new ProductNotExistsException("Product is not exist for id : " + id);
    }

    @Override
    public Product replaceProduct(Product newProduct, Long id) {
        String url = "https://fakestoreapi.com/products/{id}";
        ResponseEntity<FakeStoreProductDTO> response = fakeStoreAPIClient.requestForEntity(HttpMethod.PUT, url, newProduct.toFakeStoreProduct(), FakeStoreProductDTO.class, id);

        if (response.getBody() != null && response.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return mapper.convertToProduct(response.getBody());
        }
        return null;
    }

    @Override
    public Boolean deleteProductById(Long id) {
        return null;
    }

    @Override
    public Product getProductBasedOnUserScope(Long productId, Long userId) {
        return null;
    }

    @Override
    public Product creatProduct(Product product) {
        return null;
    }


}
