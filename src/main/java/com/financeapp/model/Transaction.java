package com.financeapp.model;

import java.time.LocalDate;
import java.util.Objects;

public class Transaction {

    private String id;
    private String description;
    private double amount;
    private LocalDate date;
    private TransactionType type;
    private String category;

    // Construtor vazio é OBRIGATÓRIO para o Jackson (JSON)
    public Transaction() {
        this.id = java.util.UUID.randomUUID().toString();
    }

    public Transaction(String description, double amount, LocalDate date, TransactionType type, String category) {
        this(); // Chama o construtor vazio para setar o ID
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.type = type;
        this.category = category;
    }

    // --- Getters e Setters ---
    // (Também obrigatórios para o Jackson)

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}