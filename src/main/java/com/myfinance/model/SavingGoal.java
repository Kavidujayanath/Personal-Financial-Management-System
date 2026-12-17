package com.myfinance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="saving_goals")
public class SavingGoal {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal targetAmount;
    @NotNull @DecimalMin("0.00") @Column(precision=12,scale=2) private BigDecimal currentAmount;
    private LocalDate targetDate;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public BigDecimal getTargetAmount(){return targetAmount;} public void setTargetAmount(BigDecimal v){targetAmount=v;}
    public BigDecimal getCurrentAmount(){return currentAmount;} public void setCurrentAmount(BigDecimal v){currentAmount=v;}
    public LocalDate getTargetDate(){return targetDate;} public void setTargetDate(LocalDate v){targetDate=v;}
}
