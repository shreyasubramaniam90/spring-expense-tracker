package com.expensetracker.expensetracker.controller;// File: com.expensetracker.expensetracker.controller.ExpenseController.java

import com.expensetracker.expensetracker.model.Expense;
import com.expensetracker.expensetracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // 1. READ (Display all expenses and the form) - Mapped to http://localhost:8080/
    @GetMapping("/")
    public String listExpenses(Model model) {
        // Fetch all expenses and put them in the Model
        model.addAttribute("expenses", expenseService.findAllExpenses());

        // Add a default Expense object for the 'Add New' form
        Expense newExpense = new Expense();
        newExpense.setDate(LocalDate.now());
        model.addAttribute("expense", newExpense);

        return "index"; // Renders the index.html template
    }

    // 2. CREATE/UPDATE (Handle form submission from index.html)
    @PostMapping("/save")
    public String saveExpense(@ModelAttribute("expense") Expense expense) {
        expenseService.saveExpense(expense);
        return "redirect:/"; // Redirect back to the list
    }

    // 3. DELETE
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable(value = "id") Long id) {
        expenseService.deleteExpenseById(id);
        return "redirect:/";
    }

    // 4. UPDATE - Show Form (Reuses the index.html page)
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") Long id, Model model) {
        Expense expense = expenseService.findExpenseById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid expense Id:" + id));

        model.addAttribute("expense", expense);
        // Returns "index" but uses the existing expense data to pre-fill the form
        return "index";
    }
}