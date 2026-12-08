package com.banking.account;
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
 @org.springframework.beans.factory.annotation.Autowired ReceiptStore receipts;
 public BankingService(Store store) { this.store=store; }
 @Value("${bank.user-url}") String userUrl;
 @Value("${bank.account-url}") String accountUrl;
 @Value("${bank.notification-url}") String notificationUrl;
 private final RestClient http=RestClient.create();
 public List<Account> list() { return store.findAll(); }
 public Account get(Long id) { return store.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)); }
 static void require(boolean ok) { if(!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid request"); }
 public Account create(Account x) { x.id=null; require(x.userId!=null); http.get().uri(userUrl+"/users/"+x.userId).retrieve().toBodilessEntity(); x.balance=BigDecimal.ZERO; return store.save(x); }
 @Transactional public Account change(Long id, BigDecimal amount) { require(amount!=null && amount.signum()!=0); Account a=store.locked(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)); require(a.balance.add(amount).signum()>=0); a.balance=a.balance.add(amount); return store.save(a); }
 @Transactional public TransferReceipt transfer(String requestId, Long from, Long to, BigDecimal amount) {
 require(requestId!=null && !requestId.isBlank() && from!=null && to!=null && !from.equals(to) && amount!=null && amount.signum()>0 && amount.scale()<=2);
 Account first=store.locked(Math.min(from,to)).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
 Account second=store.locked(Math.max(from,to)).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
 var previous=receipts.findById(requestId);
 if(previous.isPresent()) { var old=previous.get(); require(old.fromAccount.equals(from)&&old.toAccount.equals(to)&&old.amount.compareTo(amount)==0); return old; }
 Account debit=first.id.equals(from)?first:second; Account credit=first.id.equals(to)?first:second;
 require(debit.balance.compareTo(amount)>=0); debit.balance=debit.balance.subtract(amount); credit.balance=credit.balance.add(amount);
 TransferReceipt receipt=new TransferReceipt(); receipt.requestId=requestId; receipt.fromAccount=from; receipt.toAccount=to; receipt.amount=amount; return receipts.saveAndFlush(receipt);
 }
}