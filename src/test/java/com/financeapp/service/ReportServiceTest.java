package com.financeapp.service;

import com.financeapp.model.Transaction;
import com.financeapp.model.TransactionType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ReportServiceTest {

    private ReportService reportService;
    private List<Transaction> transactions;

    @BeforeEach
    void setUp() {
        // Setup (prepara o cenário antes de cada teste)
        reportService = new ReportService();
        transactions = new ArrayList<>();

        LocalDate today = LocalDate.now();

        // Dados de teste
        transactions.add(new Transaction("Almoço", 50.0, today, TransactionType.EXPENSE, "Alimentação"));
        transactions.add(new Transaction("Uber", 30.0, today, TransactionType.EXPENSE, "Transporte"));
        transactions.add(new Transaction("Salário", 5000.0, today, TransactionType.INCOME, "Salário"));
        transactions.add(new Transaction("Mercado", 200.0, today, TransactionType.EXPENSE, "Alimentação"));
    }

    /**
     * Teste 1: Verifica se as despesas são somadas corretamente por categoria.
     */
    @Test
    void testCalculateExpenseTotals_CorrectSum() {
        Map<String, Double> totals = reportService.calculateExpenseTotalsByCategory(transactions);

        // Verifica se o mapa contém 2 categorias de despesa
        assertEquals(2, totals.size());

        // Verifica os totais
        assertEquals(250.0, totals.get("alimentação")); // 50 + 200
        assertEquals(30.0, totals.get("transporte"));
    }

    /**
     * Teste 2: Verifica se as receitas (INCOME) são ignoradas.
     */
    @Test
    void testCalculateExpenseTotals_IgnoresIncome() {
        Map<String, Double> totals = reportService.calculateExpenseTotalsByCategory(transactions);

        // Verifica que a categoria "salário" (que era INCOME) não está no mapa de DESPESAS
        assertNull(totals.get("salário"));
    }

    /**
     * Teste 3 (Req 6): Verifica o cálculo do saldo total.
     */
    @Test
    void testCalculateTotalBalance() {
        double balance = reportService.calculateTotalBalance(transactions);

        // Saldo = 5000 (Salário) - 50 (Almoço) - 30 (Uber) - 200 (Mercado)
        assertEquals(4720.0, balance);
    }
}