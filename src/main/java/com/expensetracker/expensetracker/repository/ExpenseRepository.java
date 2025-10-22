package com.expensetracker.expensetracker.repository;// File: com.expensetracker.expensetracker.repository.ExpenseRepository.java

import com.expensetracker.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // This interface now provides all the database access methods (CRUD).
}