package kh.edu.com.e1week3restapi.repository;

import kh.edu.com.e1week3restapi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
