package com.banking.transaction;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/transactions") public class Api {
 private final BankingService service;
 public Api(BankingService service) { this.service=service; }
 @GetMapping public List<Transfer> list() { return service.list(); }
 @GetMapping("/{id}") public Transfer get(@PathVariable Long id) { return service.get(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Transfer create(@RequestBody Transfer x) { return service.create(x); }
 @PostMapping("/{id}/execute") public Transfer execute(@PathVariable Long id) { return service.execute(id); }
}