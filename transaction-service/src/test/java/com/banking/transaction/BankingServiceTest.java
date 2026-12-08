package com.banking.transaction;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class BankingServiceTest { @Test void rejectsEmptyRequest() { var service=new BankingService(mock(Store.class)); assertThrows(org.springframework.web.server.ResponseStatusException.class,()->service.create(new Transfer())); } }
