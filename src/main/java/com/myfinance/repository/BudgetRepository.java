package com.myfinance.repository;
import com.myfinance.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BudgetRepository extends JpaRepository<Budget,Long> {
    List<Budget> findByMonthAndYear(Integer month,Integer year);
}
