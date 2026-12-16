package kh.edu.com.ecommerceapi.repository;


import kh.edu.com.ecommerceapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository // Refer data access object implementation
public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);



}