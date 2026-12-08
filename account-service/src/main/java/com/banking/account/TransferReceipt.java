package com.banking.account;
import jakarta.persistence.*;
@Entity public class TransferReceipt { @Id public String requestId; public Long fromAccount; public Long toAccount; public java.math.BigDecimal amount; }
