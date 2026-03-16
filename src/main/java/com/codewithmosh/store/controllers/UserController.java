package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.dtos.RegisterUserRequest;
import com.codewithmosh.store.dtos.UserDto;
import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.mappers.ProductMapper;
import com.codewithmosh.store.mappers.UserMapper;
import com.codewithmosh.store.repositories.UserRepository;
import com.codewithmosh.store.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final ProductService productService;
    private final ProductMapper productMapper;

    final UserMapper userMapper;


    @GetMapping()
    public List<UserDto> getAllUsers(
            @RequestParam(required = false, defaultValue = "", name = "sort") String sort) {

        String sortBy;
        if (Set.of("name", "email").contains(sort)) {
            sortBy = sort;
        } else {
            //throw new IllegalArgumentException("Invalid sort parameter: " + sort);
            sortBy = "name";
        }
        Sort sorter = Sort.by(Sort.Direction.DESC, sortBy);

        var usersList =  userRepository.findAll(sorter);

        return usersList.stream()
                .map(userMapper::toDto)
                .toList();

    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable long id) {
        var user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        } else {
            UserDto userDto = userMapper.toDto(user);
            return ResponseEntity.ok(userDto);
        }
    }

    @GetMapping("/{id}/wishlist_all")
    public ResponseEntity<List<ProductDto>> addAllProductsToWishlist(@PathVariable long id) {
        var products = productService.addAllProductsToUserWishList(id);
        var dtos = products.stream().map(productMapper::toDto).toList();
        return ResponseEntity.ok(dtos);
    }

    @PostMapping()
    public ResponseEntity<UserDto> createUser(
            @RequestBody RegisterUserRequest request,
            UriComponentsBuilder uriBuilder) {
        User user = userMapper.toEntity(request);
        userRepository.save(user);
        var savedDto = userMapper.toDto(user);
        URI uri = uriBuilder.path("/users/{id}")
                .buildAndExpand(savedDto.id())
                .toUri();

        return ResponseEntity.created(uri).body(savedDto);
    }
}
