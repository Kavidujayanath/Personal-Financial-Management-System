package com.myfinance.controller;
import com.myfinance.model.Loan;
import com.myfinance.repository.LoanRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController @RequestMapping("/api/loans") @CrossOrigin
public class LoanController {
 private final LoanRepository repo; public LoanController(LoanRepository r){repo=r;}
 @GetMapping public List<Loan> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Loan create(@Valid @RequestBody Loan v){return repo.save(v);}
 @PutMapping("/{id}") public Loan update(@PathVariable Long id,@Valid @RequestBody Loan v){v.setId(id);if(!repo.existsById(id))throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND);return repo.save(v);}
 @PostMapping("/{id}/payment") public Loan payment(@PathVariable Long id,@RequestParam BigDecimal amount){
  Loan l=repo.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND));
  if(amount.signum()<=0 || amount.compareTo(l.getOutstandingBalance())>0) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid payment amount");
  l.setOutstandingBalance(l.getOutstandingBalance().subtract(amount)); return repo.save(l);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
