package com.myfinance.controller;
import com.myfinance.model.Budget;
import com.myfinance.repository.BudgetRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/budgets") @CrossOrigin
public class BudgetController {
 private final BudgetRepository repo; public BudgetController(BudgetRepository r){repo=r;}
 @GetMapping public List<Budget> all(@RequestParam(required=false) Integer month,@RequestParam(required=false) Integer year){return month!=null&&year!=null?repo.findByMonthAndYear(month,year):repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Budget create(@Valid @RequestBody Budget v){return repo.save(v);}
 @PutMapping("/{id}") public Budget update(@PathVariable Long id,@Valid @RequestBody Budget v){v.setId(id);if(!repo.existsById(id))throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND);return repo.save(v);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
