package io.github.eliajade.nova_spend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.eliajade.nova_spend.entities.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{

}
