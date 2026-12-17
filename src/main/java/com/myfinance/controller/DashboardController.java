package com.myfinance.controller;
import com.myfinance.model.*;
import com.myfinance.repository.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;

@RestController @RequestMapping("/api/dashboard") @CrossOrigin
public class DashboardController {
 private final TransactionRepository transactions; private final LoanRepository loans; private final SavingGoalRepository savings;
 public DashboardController(TransactionRepository t,LoanRepository l,SavingGoalRepository s){transactions=t;loans=l;savings=s;}
 @GetMapping public Map<String,Object> summary(@RequestParam(required=false) Integer month,@RequestParam(required=false) Integer year){
  LocalDate now=LocalDate.now(); int m=month==null?now.getMonthValue():month; int y=year==null?now.getYear():year;
  List<FinancialTransaction> list=transactions.findByTransactionDateBetweenOrderByTransactionDateDesc(LocalDate.of(y,m,1),LocalDate.of(y,m,1).plusMonths(1).minusDays(1));
  BigDecimal income=BigDecimal.ZERO,expense=BigDecimal.ZERO;
  for(FinancialTransaction t:list){if(t.getType()==TransactionType.INCOME)income=income.add(t.getAmount());else expense=expense.add(t.getAmount());}
  BigDecimal loanTotal=loans.findAll().stream().map(Loan::getOutstandingBalance).reduce(BigDecimal.ZERO,BigDecimal::add);
  BigDecimal savingTotal=savings.findAll().stream().map(SavingGoal::getCurrentAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
  Map<String,Object> result=new LinkedHashMap<>(); result.put("month",m);result.put("year",y);result.put("income",income);result.put("expenses",expense);result.put("net",income.subtract(expense));result.put("loanBalance",loanTotal);result.put("savings",savingTotal);result.put("transactionCount",list.size());result.put("recentTransactions",list.stream().limit(6).toList());return result;
 }
}
