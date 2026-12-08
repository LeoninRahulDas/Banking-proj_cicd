package com.banking.notification;
import org.springframework.data.jpa.repository.JpaRepository;
public interface Store extends JpaRepository<Notice,Long> {}
