package com.financeapp.controller;

import com.financeapp.dao.TransactionDAO;
import com.financeapp.model.Transaction;
import com.financeapp.service.NavigationService;
import com.financeapp.service.ReportService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Tooltip;

import java.util.List;
import java.util.Map;

public class ReportsController implements BaseController {

    @FXML
    private PieChart expensesPieChart;

    private NavigationService navigationService;
    private TransactionDAO dao;
    private ReportService reportService;

    public ReportsController() {
        this.dao = new TransactionDAO();
        this.reportService = new ReportService();
    }

    @Override
    public void initService(NavigationService navigationService) {
        this.navigationService = navigationService;
    }

    @FXML
    public void initialize() {
        loadChartData();
    }

    private void loadChartData() {
        // 1. Busca dados
        List<Transaction> allTransactions = dao.getAll();

        // 2. Processa dados
        Map<String, Double> categoryTotals = reportService.calculateExpenseTotalsByCategory(allTransactions);

        // 3. Converte Map para o formato do PieChart
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }

        // 4. Exibe no gráfico
        expensesPieChart.setData(pieChartData);
        expensesPieChart.setTitle("Despesas por Categoria");

        // 5. Adiciona Interatividade (Tooltips)
        pieChartData.forEach(data -> {
            String label = String.format("%s: R$ %.2f", data.getName(), data.getPieValue());
            Tooltip tooltip = new Tooltip(label);
            Tooltip.install(data.getNode(), tooltip);
        });
    }

    @FXML
    private void handleGoBack() {
        navigationService.navigateTo("view/MainDashboard.fxml");
    }
}