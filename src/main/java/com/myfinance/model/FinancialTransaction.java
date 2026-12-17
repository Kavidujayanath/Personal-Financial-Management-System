package com.myfinance.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class FinancialTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull @Enumerated(EnumType.STRING) private TransactionType type;
    @NotBlank private String category;
    @NotNull @DecimalMin("0.01") @Column(precision = 12, scale = 2) private BigDecimal amount;
    @NotNull private LocalDate transactionDate;
    private String paymentMethod;
    @Column(length = 500) private String note;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public TransactionType getType(){return type;} public void setType(TransactionType type){this.type=type;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
    public LocalDate getTransactionDate(){return transactionDate;} public void setTransactionDate(LocalDate d){this.transactionDate=d;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String p){this.paymentMethod=p;}
    public String getNote(){return note;} public void setNote(String note){this.note=note;}
}
