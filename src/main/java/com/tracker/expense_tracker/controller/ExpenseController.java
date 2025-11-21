package com.tracker.expense_tracker.controller;

import com.tracker.expense_tracker.entity.Expense;
import com.tracker.expense_tracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

/**
 * REST Controller for managing all Expense-related API endpoints.
 * All paths are prefixed with /api/expenses.
 */
@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@Slf4j
public class ExpenseController {

    private final ExpenseService expenseService;

    // --- 1. CREATE (POST /api/expenses) ---
    @PostMapping
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody Expense expense) {
        log.info("API request: Creating new expense: {}", expense.getDescription());
        Expense savedExpense = expenseService.save(expense);
        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    // --- 2. READ ALL (GET /api/expenses) ---
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        log.info("API request: Fetching all expenses.");
        List<Expense> expenses = expenseService.findAll();
        return ResponseEntity.ok(expenses);
    }

    // --- 3. READ BY ID (GET /api/expenses/{id}) ---
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        log.info("API request: Fetching expense by ID: {}", id);
        return expenseService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- 4. UPDATE (PUT /api/expenses/{id}) ---
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @Valid @RequestBody Expense expenseDetails) {
        log.info("API request: Attempting to update expense ID: {}", id);

        return expenseService.findById(id)
                .map(existingExpense -> {
                    existingExpense.setDescription(expenseDetails.getDescription());
                    existingExpense.setAmount(expenseDetails.getAmount());
                    existingExpense.setCategory(expenseDetails.getCategory());
                    existingExpense.setDate(expenseDetails.getDate());

                    Expense updatedExpense = expenseService.save(existingExpense);
                    log.info("Expense ID {} updated successfully.", id);
                    return new ResponseEntity<>(updatedExpense, HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // --- 5. DELETE (DELETE /api/expenses/{id}) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteExpense(@PathVariable Long id) {
        log.warn("API request: Deleting expense ID: {}", id);
        expenseService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // --- 6. SUMMARY (GET /api/expenses/total) ---
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalExpenses() {
        log.info("API request: Calculating total expenses.");
        BigDecimal total = expenseService.calculateTotalExpenses();
        return ResponseEntity.ok(total);
    }
}
