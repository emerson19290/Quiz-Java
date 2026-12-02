package com.mycompany.javaquiz;

import com.quiz.modelo.Quiz;
import com.quiz.modelo.Pregunta;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class QuizController {
    
    @FXML private Label lblPregunta;
    @FXML private Label lblNumeroPregunta;
    @FXML private Label lblPuntuacion;
    
    @FXML private Button btnOpcion1;
    @FXML private Button btnOpcion2;
    @FXML private Button btnOpcion3;
    @FXML private Button btnOpcion4;
    @FXML private Button btnSalir;

    private Quiz quiz;
    
    @FXML public void initialize() {
    quiz = App.getInstance().getQuiz();
    actualizarPantalla();
    }
    
    @FXML private void opcionSeleccionada(ActionEvent event) {
       
        Button botonPulsado = (Button) event.getSource();
        String respuestaUsuario = botonPulsado.getText();

        if (respuestaUsuario == null || respuestaUsuario.isEmpty()) {
            return; 
        }
        
        quiz.verificarRespuesta(respuestaUsuario);

        if (quiz.getPreguntaActualNumero() < quiz.getTotalPreguntas()) {
            quiz.siguientePregunta();
            actualizarPantalla();
        } else {
            finalizarJuego();
        }
    }

    private void actualizarPantalla() {
    
        Pregunta p = quiz.getPreguntaActualObjeto();

        // Actualizamos los textos
        lblNumeroPregunta.setText("Pregunta " + quiz.getPreguntaActualNumero() + " de " + quiz.getTotalPreguntas());
        lblPregunta.setText(p.getEnunciado());
        
        btnOpcion1.setText(p.getOpcion1());
        btnOpcion2.setText(p.getOpcion2());
        btnOpcion3.setText(p.getOpcion3());
        btnOpcion4.setText(p.getOpcion4());

        // Mostrar puntuación
        lblPuntuacion.setText("Aciertos: " + quiz.getAciertos());
    }

    private void finalizarJuego() {
       App.getInstance().mostrarResultado();
    }
    
    @FXML
    private void volverAlInicio(ActionEvent event) {
    App.getInstance().mostrarInicio();
    }
}

