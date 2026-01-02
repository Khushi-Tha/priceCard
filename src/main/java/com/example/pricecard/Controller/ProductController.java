package com.example.pricecard.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pricecard.dto.ProductsDTO;
import com.example.pricecard.service.ProductServices;


@RestController
@RequestMapping("api/v1")
public class ProductController {

	@Autowired
	private final ProductServices productServices;

    public ProductController(ProductServices productService) {
        this.productServices = productService;
    }

    @GetMapping
    public List<ProductsDTO> getProducts() {
        return productServices.getAllProducts();
    }

    @PutMapping("/{id}/offer")
    public ProductsDTO applyOffer(@PathVariable Long id) {
        return productServices.applyOffer(id);
    }

    @PutMapping("/{id}/reset")
    public ProductsDTO resetPrice(@PathVariable Long id) {
        return productServices.resetPrice(id);
    }
}

