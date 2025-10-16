package com.github.jvalsesia.imbe.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.github.jvalsesia.imbe.dto.ProductDto;
import com.github.jvalsesia.imbe.dto.ProductPayloadDto;
import com.github.jvalsesia.imbe.entity.Product;
import com.github.jvalsesia.imbe.repository.ProductRepository;

@Service
public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }


    public ProductDto createProduct(ProductPayloadDto productPayloadDto){
        Product product = new Product();
        product.setName(productPayloadDto.name());
        product.setPrice(productPayloadDto.price());
        product.setQuantityInStock(productPayloadDto.quantityInStock());

        product = productRepository.save(product);
        return toDto(product);
    }   

    public List<ProductDto> productsList(){
        List<ProductDto> products = productRepository
            .findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
        return products;
    }

    private ProductDto toDto(Product product){
        ProductDto productDto = new ProductDto(
            product.getId(), 
            product.getName(), 
            product.getPrice(), 
            product.getQuantityInStock());
        return productDto;
    }


}
