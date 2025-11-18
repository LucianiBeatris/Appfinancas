package com.financeapp.controller;

// Imports do projeto
import com.financeapp.dao.TransactionDAO;
import com.financeapp.model.Transaction;
import com.financeapp.model.TransactionType;
import com.financeapp.service.NavigationService;
import com.financeapp.service.ReportService;

// Imports do JavaFX
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.control.Alert; // NOVO IMPORT
import javafx.stage.FileChooser; // NOVO IMPORT

// Imports do Java
import java.time.LocalDate;
import java.util.List;
import java.io.File; // NOVO IMPORT
import java.io.FileOutputStream; // NOVO IMPORT
import java.io.IOException; // NOVO IMPORT

// Imports do Apache POI (Excel)
import org.apache.poi.ss.usermodel.Cell; // NOVO IMPORT
import org.apache.poi.ss.usermodel.Row; // NOVO IMPORT
import org.apache.poi.ss.usermodel.Sheet; // NOVO IMPORT
import org.apache.poi.ss.usermodel.Workbook; // NOVO IMPORT
import org.apache.poi.xssf.usermodel.XSSFWorkbook; // NOVO IMPORT


public class MainDashboardController implements BaseController {

    @FXML
    private TableView<Transaction> transactionsTable;
    @FXML
    private TableColumn<Transaction, LocalDate> colDate;
    @FXML
    private TableColumn<Transaction, String> colDescription;
    @FXML
    private TableColumn<Transaction, String> colCategory;
    @FXML
    private TableColumn<Transaction, TransactionType> colType;
    @FXML
    private TableColumn<Transaction, Double> colAmount;
    @FXML
    private Label balanceLabel;

    private NavigationService navigationService;
    private TransactionDAO dao;
    private ReportService reportService;
    private ObservableList<Transaction> transactionList = FXCollections.observableArrayList();

    public MainDashboardController() {
        this.dao = new TransactionDAO();
        this.reportService = new ReportService();
    }

    @Override
    public void initService(NavigationService navigationService) {
        this.navigationService = navigationService;
    }

    @FXML
    public void initialize() {
        // 1. Configurar as colunas da tabela
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));

        // 2. Vincular a lista à tabela
        transactionsTable.setItems(transactionList);

        // 3. Carregar os dados
        loadData();
    }

    private void loadData() {
        // 1. Limpa a lista atual
        transactionList.clear();

        // 2. Busca dados do DAO (JSON)
        List<Transaction> allTransactions = dao.getAll();
        transactionList.addAll(allTransactions);

        // 3. Calcula e atualiza o saldo
        double balance = reportService.calculateTotalBalance(allTransactions);
        balanceLabel.setText(String.format("R$ %.2f", balance));

        // Mudar cor do saldo
        if (balance < 0) {
            balanceLabel.setTextFill(Color.RED);
        } else {
            balanceLabel.setTextFill(Color.GREEN);
        }
    }

    @FXML
    private void handleAddTransaction() {
        navigationService.openModal("view/AddTransaction.fxml");
        loadData();
    }

    @FXML
    private void handleViewReports() {
        navigationService.navigateTo("view/Reports.fxml");
    }

    //
    // INÍCIO: NOVOS MÉTODOS PARA EXPORTAR EXCEL
    //

    @FXML
    private void handleExportToExcel() {
        // 1. Obter os dados atuais do DAO
        List<Transaction> transactions = dao.getAll();

        // 2. Criar o Workbook (planilha)
        Workbook workbook = new XSSFWorkbook(); // Cria um arquivo .xlsx
        Sheet sheet = workbook.createSheet("Transações Financeiras");

        // 3. Criar o Cabeçalho
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Data", "Descrição", "Categoria", "Tipo", "Valor (R$)"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }

        // 4. Preencher os dados
        int rowNum = 1;
        for (Transaction tx : transactions) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(tx.getDate().toString());
            row.createCell(1).setCellValue(tx.getDescription());
            row.createCell(2).setCellValue(tx.getCategory());
            row.createCell(3).setCellValue(tx.getType().toString());
            row.createCell(4).setCellValue(tx.getAmount());
        }

        // 5. Abrir o FileChooser para salvar o arquivo
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salvar Relatório Excel");
        fileChooser.setInitialFileName("relatorio_financeiro.xlsx");

        // Adiciona um filtro para mostrar apenas arquivos .xlsx
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Arquivos Excel (*.xlsx)", "*.xlsx");
        fileChooser.getExtensionFilters().add(extFilter);

        // Pega a "janela" atual para que o FileChooser abra nela
        File file = fileChooser.showSaveDialog(transactionsTable.getScene().getWindow());

        if (file != null) {
            // 6. Tenta salvar o arquivo
            try (FileOutputStream fileOut = new FileOutputStream(file)) {
                workbook.write(fileOut);

                // Fecha os recursos
                workbook.close();

                // Mostra alerta de sucesso
                showAlert(Alert.AlertType.INFORMATION, "Sucesso", "Relatório exportado com sucesso!");

            } catch (IOException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Erro", "Não foi possível salvar o arquivo.");
            }
        }
    }

    /**
     * MÉTODO DE AJUDA: Para mostrar alertas
     */
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // FIM: NOVOS MÉTODOS PARA EXPORTAR EXCEL
    //
}