package com.tracker.expense_tracker.repository;

import com.tracker.expense_tracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Find expenses by category
    List<Expense> findByCategory(String category);

    // Calculate total expenses
    @Query("SELECT SUM(e.amount) FROM Expense e")
    BigDecimal calculateTotalExpenses();
}
