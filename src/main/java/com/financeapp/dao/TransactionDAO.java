package com.financeapp.dao;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.financeapp.model.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    private static final String FILE_PATH = "transactions.json";
    private ObjectMapper objectMapper;
    private File dbFile;

    public TransactionDAO() {
        objectMapper = new ObjectMapper();
        // Registra o módulo para converter LocalDate
        objectMapper.registerModule(new JavaTimeModule());
        // Formata o JSON para ficar legível
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        // Evita que datas sejam escritas como timestamps
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        dbFile = new File(FILE_PATH);

        // Cria o arquivo se não existir
        if (!dbFile.exists()) {
            try {
                dbFile.createNewFile();
                objectMapper.writeValue(dbFile, new ArrayList<>());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public List<Transaction> getAll() {
        try {
            if (dbFile.length() == 0) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(dbFile, new TypeReference<List<Transaction>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public void save(Transaction transaction) {
        List<Transaction> transactions = getAll();
        transactions.add(transaction);
        saveAll(transactions);
    }

    private void saveAll(List<Transaction> transactions) {
        try {
            objectMapper.writeValue(dbFile, transactions);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}