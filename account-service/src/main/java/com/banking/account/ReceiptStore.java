package com.banking.account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ReceiptStore extends JpaRepository<TransferReceipt,String> {}
