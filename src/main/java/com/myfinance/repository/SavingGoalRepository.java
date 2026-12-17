package com.myfinance.repository;
import com.myfinance.model.SavingGoal;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SavingGoalRepository extends JpaRepository<SavingGoal,Long> {}
