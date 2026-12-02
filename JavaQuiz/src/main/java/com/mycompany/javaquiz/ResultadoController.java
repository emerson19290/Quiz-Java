package com.mycompany.javaquiz;

import com.quiz.modelo.Quiz;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.event.ActionEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

public class ResultadoController {

    @FXML private Label lblAciertos;
    @FXML private Label lblErrores;
    @FXML private Label lblTotal;
    @FXML private Label lblPuntuacion;
    @FXML private Label lblEstrellas;

    @FXML
    public void initialize() {
        Quiz quiz = App.getInstance().getQuiz();

        int aciertos   = quiz.getAciertos();
        int errores    = quiz.getErrores();
        int total      = quiz.getTotalPreguntas();
        int porcentaje = (int) Math.round((aciertos * 100.0) / total);

        lblAciertos.setText(String.valueOf(aciertos));
        lblErrores.setText(String.valueOf(errores));
        lblTotal.setText(String.valueOf(total));
        lblPuntuacion.setText(porcentaje + "%");
        lblEstrellas.setText(generarEstrellas(calcularEstrellas(porcentaje)));

        // Pedir nombre y guardar
        pedirNombreYGuardar(porcentaje);
    }

    private void pedirNombreYGuardar(int porcentaje) {
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setTitle("Guardar puntuación");
        dialogo.setHeaderText("¡Has terminado el quiz!");
        dialogo.setContentText("Introduce tu nombre y apellido:");

        Optional<String> resultado = dialogo.showAndWait();
        String nombre = resultado.orElse("Anónimo").trim();
        if (nombre.isEmpty()) nombre = "Anónimo";

        guardarPuntuacion(nombre, porcentaje);
    }

    private void guardarPuntuacion(String nombre, int porcentaje) {
        String fecha = LocalDate.now().toString(); // formato: 2026-05-19
        try (FileWriter fw = new FileWriter("puntuaciones.txt", true)) {
            fw.write(nombre + ";" + porcentaje + ";" + fecha + "\n");
        } catch (IOException e) {
            System.err.println("Error al guardar puntuación: " + e.getMessage());
        }
    }

    private int calcularEstrellas(int porcentaje) {
        if (porcentaje >= 90) return 5;
        if (porcentaje >= 75) return 4;
        if (porcentaje >= 60) return 3;
        if (porcentaje >= 40) return 2;
        if (porcentaje >= 20) return 1;
        return 0;
    }

    private String generarEstrellas(int llenas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < llenas; i++) sb.append("★");
        for (int i = llenas; i < 5; i++) sb.append("☆");
        return sb.toString();
    }

    @FXML
    private void onVerPuntuaciones(ActionEvent event) {
        App.getInstance().mostrarPuntuaciones();
    }

    @FXML
    private void onReiniciarQuiz(ActionEvent event) {
    App.getInstance().mostrarQuiz();
    }

    @FXML
    private void onMenuPrincipal(ActionEvent event) {
        App.getInstance().mostrarInicio();
    }
}