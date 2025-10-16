package com.github.jvalsesia.imbe.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.jvalsesia.imbe.dto.ProductDto;
import com.github.jvalsesia.imbe.dto.ProductPayloadDto;
import com.github.jvalsesia.imbe.service.ProductService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    
    @PostMapping("/create")
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductPayloadDto productPayloadDto) {
        ProductDto createdProduct = productService.createProduct(productPayloadDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @GetMapping("/fetch")
    public ResponseEntity<List<ProductDto>> fetchProducts() {
        List<ProductDto> products = productService.productsList();
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }
    
}
