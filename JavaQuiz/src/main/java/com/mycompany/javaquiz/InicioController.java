package com.mycompany.javaquiz;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;

public class InicioController {
    
    @FXML
    private Button btnIniciar;

    @FXML
    private void onIniciarQuiz() {
        App.getInstance().mostrarQuiz();
        }
    
    @FXML
    private void onSalir() {
        System.out.println("Cerrando aplicación...");
        System.exit(0);
    }
    
    @FXML
    private void onPuntuaciones() {
    App.getInstance().mostrarPuntuaciones();
    }
    
    @FXML
    private void onInstrucciones() {
    Alert alerta = new Alert(Alert.AlertType.INFORMATION);
    alerta.setTitle("Instrucciones");
    alerta.setHeaderText("¿Cómo jugar?");
    alerta.setContentText(
        "1. Pulsa INICIAR QUIZ para comenzar.\n" +
        "2. Lee cada pregunta con atención.\n" +
        "3. Selecciona la respuesta correcta entre las 4 opciones.\n" +
        "4. Al final verás tu puntuación y estrellas.\n" +
        "5. ¡Intenta superar tu récord!"
    );
    alerta.showAndWait();
    }
}

