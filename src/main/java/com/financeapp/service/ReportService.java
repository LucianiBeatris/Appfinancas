package com.financeapp.service;

import com.financeapp.model.Transaction;
import com.financeapp.model.TransactionType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    /**
     * Calcula o total de despesas agrupado por categoria.
     */
    public Map<String, Double> calculateExpenseTotalsByCategory(List<Transaction> transactions) {

        return transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .collect(Collectors.groupingBy(
                        t -> t.getCategory().toLowerCase(),
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }

    /**
     * Calcula o saldo total (Receitas - Despesas).
     */
    public double calculateTotalBalance(List<Transaction> transactions) {
        double total = 0.0;
        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.INCOME) {
                total += t.getAmount();
            } else if (t.getType() == TransactionType.EXPENSE) {
                total -= t.getAmount();
            }
        }

        return total;
    }

}