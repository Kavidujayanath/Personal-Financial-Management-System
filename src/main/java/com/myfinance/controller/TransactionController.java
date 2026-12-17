package com.myfinance.controller;
import com.myfinance.model.FinancialTransaction;
import com.myfinance.repository.TransactionRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController @RequestMapping("/api/transactions")
@CrossOrigin
public class TransactionController {
    private final TransactionRepository repo;
    public TransactionController(TransactionRepository repo){this.repo=repo;}
    @GetMapping public List<FinancialTransaction> all(@RequestParam(required=false) Integer month,@RequestParam(required=false) Integer year){
        if(month!=null && year!=null) return repo.findByTransactionDateBetweenOrderByTransactionDateDesc(LocalDate.of(year,month,1),LocalDate.of(year,month,1).plusMonths(1).minusDays(1));
        return repo.findAll().stream().sorted((a,b)->b.getTransactionDate().compareTo(a.getTransactionDate())).toList();
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public FinancialTransaction create(@Valid @RequestBody FinancialTransaction item){return repo.save(item);}
    @PutMapping("/{id}") public FinancialTransaction update(@PathVariable Long id,@Valid @RequestBody FinancialTransaction item){
        item.setId(id); if(!repo.existsById(id)) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND); return repo.save(item);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
