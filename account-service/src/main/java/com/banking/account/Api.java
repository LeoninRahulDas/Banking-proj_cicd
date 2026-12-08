package com.banking.account;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/accounts") public class Api {
 private final BankingService service;
 public Api(BankingService service) { this.service=service; }
 @GetMapping public List<Account> list() { return service.list(); }
 @GetMapping("/{id}") public Account get(@PathVariable Long id) { return service.get(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Account create(@RequestBody Account x) { return service.create(x); }
 @PostMapping("/{id}/deposit") public Account deposit(@PathVariable Long id,@RequestBody Amount a) { BankingService.require(a.amount()!=null && a.amount().signum()>0); return service.change(id,a.amount()); }
 @PostMapping("/{id}/withdraw") public Account withdraw(@PathVariable Long id,@RequestBody Amount a) { BankingService.require(a.amount()!=null && a.amount().signum()>0); return service.change(id,a.amount().negate()); }
 public record Amount(BigDecimal amount) {}
 @PostMapping("/transfer") public TransferReceipt transfer(@RequestBody TransferRequest x) { return service.transfer(x.requestId(),x.fromAccount(),x.toAccount(),x.amount()); }
 public record TransferRequest(String requestId,Long fromAccount,Long toAccount,BigDecimal amount) {}
}