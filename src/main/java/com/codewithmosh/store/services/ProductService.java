package com.codewithmosh.store.services;

import com.codewithmosh.store.entities.Category;
import com.codewithmosh.store.entities.Product;
import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.repositories.CategoryRepository;
import com.codewithmosh.store.repositories.ProductRepository;
import com.codewithmosh.store.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    public Product saveProduct(Product product) {

        return productRepository.save(product);
    }

    @Transactional
    public void addProductToExistingCategory(long categoryId, Product product) {
        //Retrieve existing Category
        Category category = categoryRepository.findById((byte) categoryId).orElseThrow();

        //Create another Product and assign it to Fetched Category
        product.addCategory(category);

        productRepository.save(product);
    }

    /**
     * Isolation level: undefined/unknown
     * @Transactional with no isolation specified → defaults to Isolation.DEFAULT → which defers to the database default (MySQL = REPEATABLE_READ).
     * */
    /**
     * Dirty Reads,
     * What if in the meantime, Another Product is Added to the DB?
     * */
    @Transactional
    public List<Product> addAllProductsToUserWishList(long userId) {

        User user = userRepository.findById(userId).orElseThrow();

        Iterable<Product> allIterable = productRepository.findAll();

        List<Product> allProducts = Streamable.of(allIterable).toList();

        allProducts.forEach(user::addFavoriteProduct);

        userRepository.save(user);

        return allProducts;
    }


    /**
     * Same logic as addAllProductsToUserWishList, but with PESSIMISTIC_WRITE lock on the user row.
     *
     * SQL emitted for the user fetch:
     *   SELECT * FROM users WHERE id = ? FOR UPDATE
     *
     * Effect:
     *   - No other transaction can read OR write this user row until we commit.
     *   - Prevents two concurrent requests from adding products to the same
     *     user's wishlist simultaneously (which could cause duplicate entries
     *     or lost updates).
     *
     * Cost:
     *   - Other requests for the same userId are serialized (they WAIT).
     *   - Fine when conflicts are rare; problematic under high contention.
     */
    @Transactional
    public List<Product> addAllProductsToUserWishListPessimistic(long userId) {

        // SELECT * FROM users WHERE id = ? FOR UPDATE  ← row is X-locked here
        User user = userRepository.findWithLockById(userId).orElseThrow();

        Iterable<Product> allIterable = productRepository.findAll();
        List<Product> allProducts = Streamable.of(allIterable).toList();

        allProducts.forEach(user::addFavoriteProduct);

        userRepository.save(user);  // ← COMMIT → lock is released here

        return allProducts;
    }

    /**
     * Optimistic locking version of addAllProductsToUserWishList.
     *
     * No DB lock is acquired on the user row.
     * Instead, JPA tracks the @Version value loaded from the DB.
     *
     * SQL emitted at save time:
     *   UPDATE users SET ..., version = 2 WHERE id = ? AND version = 1
     *                                          ↑
     *                              Only succeeds if nobody else updated since we read.
     *
     * If another TX modified and committed the user row between our read and our save,
     * the WHERE clause matches 0 rows → JPA throws OptimisticLockException.
     *
     * The caller must decide: retry the operation or return an error to the client.
     */
    @Transactional
    public List<Product> addAllProductsToUserWishListOptimistic(long userId) {

        // Plain SELECT — no lock acquired
        User user = userRepository.findById(userId).orElseThrow();
        // user.version = 1  (whatever the DB has now)

        Iterable<Product> allIterable = productRepository.findAll();
        List<Product> allProducts = Streamable.of(allIterable).toList();

        allProducts.forEach(user::addFavoriteProduct);

        // At this point JPA emits:
        //   UPDATE users SET ... version = 2 WHERE id = ? AND version = 1
        // If version in DB is no longer 1 → OptimisticLockException
        userRepository.save(user);

        return allProducts;
    }

    //Whereever we have an Update Transaction with Custom Queries,
    // we should wrap our method call inside a Transaction
    @Transactional
    public void updatePriceInCategory(long categoryId, double newPrice) {
        productRepository.updatePriceByCategory(BigDecimal.valueOf(newPrice), (byte) categoryId);
    }

}
