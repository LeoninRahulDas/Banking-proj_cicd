package com.banking.loan;
import jakarta.persistence.*;
@Entity public class Loan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long userId;
 public java.math.BigDecimal amount;
 public String status;
}
