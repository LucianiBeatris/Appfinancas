package com.financeapp.service;

import com.financeapp.controller.BaseController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class NavigationService {

    private Stage mainStage;

    public NavigationService(Stage stage) {
        this.mainStage = stage;
    }

    /**
     * Carrega a cena principal no Stage.
     */
    public void navigateTo(String fxmlFile) {
        try {
            FXMLLoader loader = createLoader(fxmlFile);
            Parent root = loader.load();

            // Passa este serviço para o controlador
            if (loader.getController() instanceof BaseController) {
                ((BaseController) loader.getController()).initService(this);
            }

            Scene scene = new Scene(root);
            scene.getStylesheets().add(getCSS());

            mainStage.setScene(scene);
            mainStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Abre uma tela (ex: formulário) em uma nova janela MODAL.
     */
    public void openModal(String fxmlFile) {
        try {
            FXMLLoader loader = createLoader(fxmlFile);
            Parent root = loader.load();

            Stage modalStage = new Stage();
            modalStage.initModality(Modality.APPLICATION_MODAL); // Trava a janela principal
            modalStage.initOwner(mainStage);

            // Passa este serviço para o controlador
            if (loader.getController() instanceof BaseController) {
                ((BaseController) loader.getController()).initService(this);
            }

            Scene scene = new Scene(root);
            scene.getStylesheets().add(getCSS());

            modalStage.setScene(scene);
            modalStage.showAndWait(); // Espera a janela fechar

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private FXMLLoader createLoader(String fxmlFile) {
        // Importante: O caminho começa com / pois é absoluto
        String fxmlPath = "/com/financeapp/" + fxmlFile;
        URL fxmlUrl = getClass().getResource(fxmlPath);
        if (fxmlUrl == null) {
            throw new RuntimeException("Não foi possível encontrar o FXML: " + fxmlPath);
        }
        return new FXMLLoader(fxmlUrl);
    }

    private String getCSS() {
        return getClass().getResource("/com/financeapp/css/styles.css").toExternalForm();
    }
}