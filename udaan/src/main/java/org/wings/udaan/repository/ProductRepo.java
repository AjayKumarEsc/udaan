package org.wings.udaan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.wings.udaan.entity.Product;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByUniqueCodeAndNaam(String prodUniCode, String reqProdName);

    Product findByUniqueCode(String code);
}
