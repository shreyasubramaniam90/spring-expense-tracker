package com.expensetracker.expensetracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // Keep Lombok, but rely on manual methods below
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity // Marks this class as a database table
@Data   // Lombok: provides getters, setters, etc.
public class Expense {

    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    // Use BigDecimal for precise monetary calculations
    private BigDecimal amount;

    private String category; // e.g., "Food", "Travel", "Bills"

    private LocalDate date; // Tracks the expense date

    // --- START OF MANUAL GETTERS AND SETTERS TO BYPASS COMPILER/THYMELEAF ERRORS ---

    // Fix for the ID error
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Explicit methods for the rest of the fields
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    // --- END OF MANUAL GETTERS AND SETTERS ---
}