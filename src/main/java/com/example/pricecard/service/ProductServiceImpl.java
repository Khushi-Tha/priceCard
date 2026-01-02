package com.example.pricecard.service;

import com.example.pricecard.dto.ProductsDTO;
import com.example.pricecard.model.Products;
import com.example.pricecard.repo.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductServices {

    private final ProductsRepository productRepository;

    public ProductServiceImpl(ProductsRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductsDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(p -> new ProductsDTO(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getOriginalPrice()))
                .toList();
    }

    @Override
    public ProductsDTO applyOffer(Long id) {
        Products product = productRepository.findById(id)
                .orElseThrow();

        product.setPrice(product.getPrice() - 100);
        productRepository.save(product);

        return new ProductsDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getOriginalPrice());
    }

    @Override
    public ProductsDTO resetPrice(Long id) {
        Products product = productRepository.findById(id)
                .orElseThrow();

        product.setPrice(product.getOriginalPrice());
        productRepository.save(product);

        return new ProductsDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getOriginalPrice());
    }
}
