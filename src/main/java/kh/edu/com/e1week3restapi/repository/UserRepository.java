package kh.edu.com.e1week3restapi.repository;


import kh.edu.com.e1week3restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository // Refer data access object implementation
public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);



}