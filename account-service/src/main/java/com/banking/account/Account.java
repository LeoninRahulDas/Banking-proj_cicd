package com.banking.account;
import jakarta.persistence.*;
@Entity public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long userId;
 public java.math.BigDecimal balance;
}
