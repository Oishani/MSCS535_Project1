package com.secure.app.repository;

import com.secure.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Secure User Repository - prevents SQL injection using parameterized queries
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Secure method using Spring Data JPA naming convention
    Optional<User> findByUsername(String username);
    
    // Secure JPQL query with named parameters
    @Query("SELECT u FROM User u WHERE u.username = :username AND u.role = :role")
    Optional<User> findByUsernameAndRole(@Param("username") String username, @Param("role") String role);
}
