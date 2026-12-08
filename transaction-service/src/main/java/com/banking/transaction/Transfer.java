package com.banking.transaction;
import jakarta.persistence.*;
@Entity public class Transfer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long fromAccount;
 public Long toAccount;
 public java.math.BigDecimal amount;
 public String status;
}
