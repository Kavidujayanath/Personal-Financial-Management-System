package com.myfinance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity @Table(name="budgets", uniqueConstraints=@UniqueConstraint(columnNames={"category","month","year"}))
public class Budget {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String category;
    @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal limitAmount;
    @NotNull @Min(1) @Max(12) private Integer month;
    @NotNull @Min(2000) private Integer year;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public BigDecimal getLimitAmount(){return limitAmount;} public void setLimitAmount(BigDecimal v){limitAmount=v;}
    public Integer getMonth(){return month;} public void setMonth(Integer v){month=v;}
    public Integer getYear(){return year;} public void setYear(Integer v){year=v;}
}
