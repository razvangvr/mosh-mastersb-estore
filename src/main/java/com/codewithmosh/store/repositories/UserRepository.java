package com.codewithmosh.store.repositories;

import com.codewithmosh.store.entities.User;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Translates to: <code>SELECT * FROM users WHERE id = ? FOR UPDATE</code>
     * The row is exclusively locked until the transaction commits/rolls back.
     * Any other transaction trying to read or write this user row will WAIT.
     * */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<User> findWithLockById(Long id);
}
