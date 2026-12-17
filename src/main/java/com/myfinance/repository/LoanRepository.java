package com.myfinance.repository;
import com.myfinance.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LoanRepository extends JpaRepository<Loan,Long> {}
