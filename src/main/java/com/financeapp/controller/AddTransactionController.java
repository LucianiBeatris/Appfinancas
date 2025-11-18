package com.financeapp.controller;

import com.financeapp.dao.TransactionDAO;
import com.financeapp.model.Transaction;
import com.financeapp.model.TransactionType;
import com.financeapp.service.NavigationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AddTransactionController implements BaseController {

    @FXML
    private TextField descriptionField;
    @FXML
    private TextField amountField;
    @FXML
    private DatePicker dateField;
    @FXML
    private ComboBox<TransactionType> typeComboBox;
    @FXML
    private TextField categoryField;
    @FXML
    private Button saveButton;

    private NavigationService navigationService;
    private TransactionDAO dao;

    public AddTransactionController() {
        this.dao = new TransactionDAO();
    }

    @Override
    public void initService(NavigationService navigationService) {
        this.navigationService = navigationService;
    }

    @FXML
    public void initialize() {
        // Popula o ComboBox com os tipos (Receita, Despesa)
        typeComboBox.setItems(FXCollections.observableArrayList(TransactionType.values()));
        // Seta data atual como padrão
        dateField.setValue(LocalDate.now());
    }

    @FXML
    private void handleSave() {
        try {
            // 1. Validar e Coletar dados
            String description = descriptionField.getText();
            double amount = Double.parseDouble(amountField.getText());
            LocalDate date = dateField.getValue();
            TransactionType type = typeComboBox.getValue();
            String category = categoryField.getText();

            if (description.isEmpty() || category.isEmpty() || type == null) {
                showAlert("Erro", "Preencha todos os campos.");
                return;
            }

            // 2. Criar o objeto
            Transaction transaction = new Transaction(description, amount, date, type, category);

            // 3. Salvar via DAO
            dao.save(transaction);

            // 4. Fechar o modal
            closeWindow();

        } catch (NumberFormatException e) {
            showAlert("Erro", "Valor inválido. Use ponto (ex: 50.99)");
        }
    }

    @FXML
    private void handleCancel() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) saveButton.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}