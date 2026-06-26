package com.sumit.productcatalogservice.repositories;

import com.sumit.productcatalogservice.models.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {

    @Override
    Optional<Product> findById(Long id);

    @Override
    List<Product> findAll();

    @Override
    Product save(Product product);

    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);

    List<Product> findAllByOrderByPrice();

    /*
    * Get description of the product where id is 1
    * */
    @Query("select p.description from Product p where p.id=:id")
    String getDiscriptionWhereIdIs(Long id);

    Page<Product> findByName(String name, Pageable pageable);

}
