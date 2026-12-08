package com.banking.loan;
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
 public List<Loan> list() { return store.findAll(); }
 public Loan get(Long id) { return store.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)); }
 static void require(boolean ok) { if(!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid request"); }
 public Loan create(Loan x) { x.id=null; require(x.userId!=null && x.amount!=null && x.amount.signum()>0); http.get().uri(userUrl+"/users/"+x.userId).retrieve().toBodilessEntity(); x.status="PENDING"; return store.save(x); }
 public Loan decide(Long id,String status) { require("APPROVED".equals(status)||"REJECTED".equals(status)); Loan x=get(id); require("PENDING".equals(x.status)); x.status=status; Loan saved=store.save(x); try { http.post().uri(notificationUrl+"/notifications").body(Map.of("userId",x.userId,"message","Loan "+x.id+" "+status)).retrieve().toBodilessEntity(); } catch(org.springframework.web.client.RestClientException e) { org.slf4j.LoggerFactory.getLogger(BankingService.class).warn("Loan notification delivery failed"); } return saved; }
}