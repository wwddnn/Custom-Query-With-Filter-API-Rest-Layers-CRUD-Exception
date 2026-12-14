package com.devsuperior.dscommerce.repositories;

import com.devsuperior.dscommerce.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    //Custom Query using filter
    //JPQL Query for filter by product name
    @Query(value = "SELECT obj "
            + "FROM Product obj "
            + "WHERE UPPER(obj.name) LIKE UPPER(CONCAT('%', :name, '%')) " )
    Page<Product> searchByName(String name, Pageable pageable);

}
