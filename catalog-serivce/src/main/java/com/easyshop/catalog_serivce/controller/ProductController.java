package com.easyshop.catalog_serivce.controller;


import com.easyshop.catalog_serivce.dto.ProductPriceDto;
import com.easyshop.catalog_serivce.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("catalog/products")
public class ProductController {

    private final CatalogService catalogService;

    public ProductController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/prices")
    public List<ProductPriceDto> getprices(){
        return catalogService.getAllProductsPrice();
    }

}
