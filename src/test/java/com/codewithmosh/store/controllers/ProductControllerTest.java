package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.ProductDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Adapt this to whatever dependency your ProductController uses


    @Test
    @DisplayName("GET /products should return list of products")
    void getAllProducts_returnsListOfProducts() throws Exception {
        // Arrange
//        ProductDto product1 = new ProductDto();
//        product1.setId(1L);
//        product1.setName("Product 1");
//        product1.setPrice(new BigDecimal("9.99"));
//
//        ProductDto product2 = new ProductDto();
//        product2.setId(2L);
//        product2.setName("Product 2");
//        product2.setPrice(new BigDecimal("19.99"));
//
//        when(productService.getAllProducts()).thenReturn(List.of(product1, product2));

        // Act & Assert
        mockMvc.perform(get("/products")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
