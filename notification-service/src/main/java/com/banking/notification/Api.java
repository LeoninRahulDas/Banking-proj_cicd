package com.banking.notification;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
@RestController @RequestMapping("/notifications") public class Api {
 private final BankingService service;
 public Api(BankingService service) { this.service=service; }
 @GetMapping public List<Notice> list() { return service.list(); }
 @GetMapping("/{id}") public Notice get(@PathVariable Long id) { return service.get(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Notice create(@RequestBody Notice x) { return service.create(x); }
}
