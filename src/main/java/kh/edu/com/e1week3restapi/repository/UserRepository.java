package kh.edu.com.e1week3restapi.repository;


import kh.edu.com.e1week3restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository // Refer data access object implementation
public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);

    Optional<User> findUserBy(String username);

    List<User> findByFullName(String username);

    Optional<User> findByUsernameAndPassword(String username, String password);



}