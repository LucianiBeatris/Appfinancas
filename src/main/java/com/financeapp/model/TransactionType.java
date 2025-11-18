package com.financeapp.model;

public enum TransactionType {
    INCOME("Receita"),
    EXPENSE("Despesa");

    private final String displayName;

    TransactionType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}