package com.codewithmosh.store;

import com.codewithmosh.store.services.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(StoreApplication.class, args);

//        var productService = applicationContext.getBean(ProductService.class);
//        productService.addAllProductsToUserWishList(3L);
    }
}
