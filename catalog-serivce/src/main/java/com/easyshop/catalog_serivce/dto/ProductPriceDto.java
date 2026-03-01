package com.easyshop.catalog_serivce.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductPriceDto {

    private  Long productId;

    private  Integer price;


}
