package com.binaryoptions.repository;

import com.binaryoptions.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByActive(boolean active);

    List<User> findByRole(String role);

    @Query("{ 'email': { $regex: ?0, $options: 'i' } }")
    List<User> findByEmailContaining(String email);

    @Query("{ 'firstName': { $regex: ?0, $options: 'i' } }")
    List<User> findByFirstNameContaining(String firstName);

    long countByRole(String role);

    long countByActive(boolean active);
}