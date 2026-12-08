package com.banking.transaction;
import org.springframework.data.jpa.repository.JpaRepository;
public interface Store extends JpaRepository<Transfer,Long> {}
