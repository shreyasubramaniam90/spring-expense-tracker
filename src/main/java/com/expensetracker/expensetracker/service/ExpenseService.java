package com.expensetracker.expensetracker.service;// File: com.expensetracker.expensetracker.service.ExpenseService.java

import com.expensetracker.expensetracker.model.Expense;
import com.expensetracker.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marks this class as a Spring service component
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository; // Variable starts with lowercase 'e'

    // Read All: Retrieve a list of all expenses
    public List<Expense> findAllExpenses() {
        return expenseRepository.findAll();
    }

    // Create/Update: Save a new or existing expense
    public void saveExpense(Expense expense) {
        expenseRepository.save(expense);
    }

    // Read by ID: Find a single expense
    public Optional<Expense> findExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    // Delete: Remove an expense by its ID
    public void deleteExpenseById(Long id) {
        expenseRepository.deleteById(id);
    }
}
