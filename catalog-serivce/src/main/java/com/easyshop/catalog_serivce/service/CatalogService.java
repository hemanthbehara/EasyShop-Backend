package com.easyshop.catalog_serivce.service;


import com.easyshop.catalog_serivce.dto.ProductPriceDto;
import com.easyshop.catalog_serivce.entity.Product;
import com.easyshop.catalog_serivce.repository.CatalogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    @Autowired
    CatalogRepository catalogRepo;


    public List<Product> getAllProducts(){
        return catalogRepo.findAll();
    };

    public List<ProductPriceDto> getAllProductsPrice(){
         return catalogRepo.findAll().stream().
                 map(p-> new ProductPriceDto(p.getId(),p.getPrice())).toList();

    }
}
