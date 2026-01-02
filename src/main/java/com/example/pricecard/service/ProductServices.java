package com.example.pricecard.service;



import com.example.pricecard.dto.ProductsDTO;

import java.util.List;

public interface ProductServices {

    List<ProductsDTO> getAllProducts();

    ProductsDTO applyOffer(Long id);

    ProductsDTO resetPrice(Long id);
}
