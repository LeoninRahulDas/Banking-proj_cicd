package com.banking.notification;
import jakarta.persistence.*;
@Entity public class Notice {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public Long userId;
 public String message;
}
