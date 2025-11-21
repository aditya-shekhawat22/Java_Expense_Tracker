package com.tracker.expense_tracker.service;

import com.tracker.expense_tracker.entity.Expense;
import com.tracker.expense_tracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for handling Expense-related business logic and transactions.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    /**
     * Save or update an expense.
     */
    public Expense save(Expense expense) {
        log.debug("Saving expense: {}", expense.getDescription());
        return expenseRepository.save(expense);
    }

    /**
     * Retrieve all expenses.
     */
    public List<Expense> findAll() {
        log.debug("Fetching all expenses from database.");
        return expenseRepository.findAll();
    }

    /**
     * Find an expense by ID.
     */
    public Optional<Expense> findById(Long id) {
        log.debug("Finding expense by ID: {}", id);
        return expenseRepository.findById(id);
    }

    /**
     * Delete an expense by ID.
     */
    public void deleteById(Long id) {
        log.warn("Deleting expense with ID: {}", id);
        expenseRepository.deleteById(id);
    }

    /**
     * Calculate the total of all expenses.
     */
    public BigDecimal calculateTotalExpenses() {
        log.debug("Calculating total expenses.");
        BigDecimal total = expenseRepository.calculateTotalExpenses();
        return total != null ? total : BigDecimal.ZERO;
    }

    /**
     * Find expenses by category.
     */
    public List<Expense> findByCategory(String category) {
        log.debug("Finding expenses for category: {}", category);
        return expenseRepository.findByCategory(category);
    }
}
