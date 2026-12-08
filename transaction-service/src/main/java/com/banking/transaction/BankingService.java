package com.banking.transaction;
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
 public List<Transfer> list() { return store.findAll(); }
 public Transfer get(Long id) { return store.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)); }
 static void require(boolean ok) { if(!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid request"); }
 public Transfer create(Transfer x) { x.id=null; require(x.fromAccount!=null && x.toAccount!=null && !x.fromAccount.equals(x.toAccount) && x.amount!=null && x.amount.signum()>0); x.status="REQUESTED"; return store.save(x); }
 public Transfer execute(Long id) {
 Transfer x=get(id); if("COMPLETED".equals(x.status)) return x;
 http.post().uri(accountUrl+"/accounts/transfer").body(Map.of("requestId","transfer-"+x.id,"fromAccount",x.fromAccount,"toAccount",x.toAccount,"amount",x.amount)).retrieve().toBodilessEntity();
 x.status="COMPLETED"; return store.save(x);
 }
}