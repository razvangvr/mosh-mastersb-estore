package com.codewithmosh.store.controllers;

import com.codewithmosh.store.repositories.ProductRepository;
import com.codewithmosh.store.repositories.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/*@WebMvcTest(UserController.class)
@AutoConfigureMockMvc
@ContextConfiguration(classes = {UserRepository.class})*/

//SetUp-ul asta vrea
/*
SQL State  : 08S01
Error Code : 0
Message    : Communications link failure
* */
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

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
        mockMvc.perform(get("/users")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

}
