package com.myfinance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="loans")
public class Loan {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String lender;
    @NotBlank private String title;
    @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal principalAmount;
    @NotNull @DecimalMin("0.00") @Column(precision=12,scale=2) private BigDecimal outstandingBalance;
    @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal monthlyPayment;
    @NotNull @DecimalMin("0.00") private BigDecimal annualInterestRate;
    @NotNull private LocalDate nextPaymentDate;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getLender(){return lender;} public void setLender(String v){lender=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public BigDecimal getPrincipalAmount(){return principalAmount;} public void setPrincipalAmount(BigDecimal v){principalAmount=v;}
    public BigDecimal getOutstandingBalance(){return outstandingBalance;} public void setOutstandingBalance(BigDecimal v){outstandingBalance=v;}
    public BigDecimal getMonthlyPayment(){return monthlyPayment;} public void setMonthlyPayment(BigDecimal v){monthlyPayment=v;}
    public BigDecimal getAnnualInterestRate(){return annualInterestRate;} public void setAnnualInterestRate(BigDecimal v){annualInterestRate=v;}
    public LocalDate getNextPaymentDate(){return nextPaymentDate;} public void setNextPaymentDate(LocalDate v){nextPaymentDate=v;}
}
