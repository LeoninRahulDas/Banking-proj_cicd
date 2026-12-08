package com.banking.loan;
import org.springframework.data.jpa.repository.JpaRepository;
public interface Store extends JpaRepository<Loan,Long> {}
