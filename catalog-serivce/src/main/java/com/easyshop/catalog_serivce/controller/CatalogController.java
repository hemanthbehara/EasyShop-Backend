package com.easyshop.catalog_serivce.controller;


import com.easyshop.catalog_serivce.entity.Product;
import com.easyshop.catalog_serivce.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    CatalogService catalogService;

    @GetMapping("/test")
    public static  String testcatalog(){
        return "catalog service running on port 8090";
    }

    @GetMapping("/allproducts")
    public List<Product> getAllProd(){
        return catalogService.getAllProducts();
    }







}
