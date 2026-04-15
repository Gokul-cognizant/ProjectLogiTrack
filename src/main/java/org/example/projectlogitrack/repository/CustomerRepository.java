package org.example.projectlogitrack.repository;

import org.example.projectlogitrack.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
