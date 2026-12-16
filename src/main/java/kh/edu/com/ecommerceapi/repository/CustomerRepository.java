package kh.edu.com.ecommerceapi.repository;

import kh.edu.com.ecommerceapi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
