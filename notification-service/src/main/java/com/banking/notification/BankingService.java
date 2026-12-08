package com.banking.notification;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import org.springframework.transaction.annotation.Transactional;
@Service public class BankingService {
 private final Store store;
 public BankingService(Store store) { this.store=store; }
 @Value("${bank.user-url}") String userUrl;
 @Value("${bank.account-url}") String accountUrl;
 @Value("${bank.notification-url}") String notificationUrl;
 private final RestClient http=RestClient.create();
 public List<Notice> list() { return store.findAll(); }
 public Notice get(Long id) { return store.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)); }
 static void require(boolean ok) { if(!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid request"); }
 public Notice create(Notice x) { x.id=null; require(x.userId!=null && x.message!=null && !x.message.isBlank()); return store.save(x); }
}
