package com.restservices.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restservices.demo.entities.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
}
