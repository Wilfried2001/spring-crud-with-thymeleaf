package com.devwizzy.thymeleaf.repositorys;

import com.devwizzy.thymeleaf.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
