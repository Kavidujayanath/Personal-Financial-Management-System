package com.myfinance.controller;
import com.myfinance.model.SavingGoal;
import com.myfinance.repository.SavingGoalRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/savings") @CrossOrigin
public class SavingGoalController {
 private final SavingGoalRepository repo; public SavingGoalController(SavingGoalRepository r){repo=r;}
 @GetMapping public List<SavingGoal> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public SavingGoal create(@Valid @RequestBody SavingGoal v){return repo.save(v);}
 @PutMapping("/{id}") public SavingGoal update(@PathVariable Long id,@Valid @RequestBody SavingGoal v){v.setId(id);if(!repo.existsById(id))throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND);return repo.save(v);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
