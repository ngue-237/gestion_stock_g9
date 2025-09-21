package com.logonedigital.gestion_stock_g9.repository;

import com.logonedigital.gestion_stock_g9.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {

}
