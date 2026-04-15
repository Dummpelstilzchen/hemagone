package com.example.hemagone.repositories;
import  com.example.hemagone.models.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByTitle(String title);
}
