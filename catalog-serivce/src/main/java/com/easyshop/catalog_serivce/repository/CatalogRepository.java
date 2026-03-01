package com.easyshop.catalog_serivce.repository;

import com.easyshop.catalog_serivce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CatalogRepository extends JpaRepository<Product, Long> {


}
