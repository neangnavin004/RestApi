package kh.edu.com.e1week3restapi.repository;

import kh.edu.com.e1week3restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface ProductRepository extends JpaRepository<Product, UUID> {
}
