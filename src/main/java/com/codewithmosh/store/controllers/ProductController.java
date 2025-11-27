package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.mappers.ProductMapper;
import com.codewithmosh.store.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @GetMapping()
    public List<ProductDto> getAllProducts(
            @RequestParam(required = false, name = "categoryId") Integer categoryId) {

        List<Product> all;
        if (categoryId != null) {
            all = productRepository.findByCategoryId( Byte.valueOf(String.valueOf(categoryId)));
        } else {
            all = productRepository.findAllWithCategory();
        }

        List<ProductDto> productDtos = all.stream().map(productMapper::toDto).toList();

        return productDtos;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getById(@PathVariable Long id) {
        var elementById = productRepository.findById(id).orElse(null);
        if(elementById == null) {
            return ResponseEntity.notFound().build();
        } else {
            var dto = productMapper.toDto(elementById);
            return ResponseEntity.ok(dto);
        }
    }


}
