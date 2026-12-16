package kh.edu.com.ecommerceapi.repository;

import kh.edu.com.ecommerceapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface ProductRepository extends JpaRepository<Product, UUID> {
}
