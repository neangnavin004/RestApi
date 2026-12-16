package kh.edu.com.ecommerceapi.repository;

import kh.edu.com.ecommerceapi.model.Business;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface BusinessRepository extends JpaRepository<Business, UUID> {
}
