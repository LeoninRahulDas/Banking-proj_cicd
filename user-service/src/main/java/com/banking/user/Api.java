package com.banking.user;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/users") public class Api {
 private final BankingService service;
 public Api(BankingService service) { this.service=service; }
 @GetMapping public List<Customer> list() { return service.list(); }
 @GetMapping("/{id}") public Customer get(@PathVariable Long id) { return service.get(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Customer create(@RequestBody Customer x) { return service.create(x); }
}
