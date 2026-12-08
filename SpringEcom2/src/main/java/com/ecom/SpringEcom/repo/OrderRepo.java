package com.ecom.SpringEcom.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.SpringEcom.model.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Integer> {

}
