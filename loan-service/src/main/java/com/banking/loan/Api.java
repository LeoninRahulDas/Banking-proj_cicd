package com.banking.loan;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/loans") public class Api {
 private final BankingService service;
 public Api(BankingService service) { this.service=service; }
 @GetMapping public List<Loan> list() { return service.list(); }
 @GetMapping("/{id}") public Loan get(@PathVariable Long id) { return service.get(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Loan create(@RequestBody Loan x) { return service.create(x); }
 @PatchMapping("/{id}/status") public Loan decide(@PathVariable Long id,@RequestBody Decision x) { return service.decide(id,x.status()); }
 public record Decision(String status) {}
}