package com.financeapp.main;

import com.financeapp.service.NavigationService;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Meu App Financeiro");

        // Inicializa o serviço de navegação com o Stage principal
        NavigationService navigationService = new NavigationService(primaryStage);

        // Navega para a primeira tela
        navigationService.navigateTo("view/MainDashboard.fxml");
    }

    public static void main(String[] args) {
        launch(args);
    }
}