package com.banking.user;
import org.springframework.data.jpa.repository.JpaRepository;
public interface Store extends JpaRepository<Customer,Long> {}
