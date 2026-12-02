package com.mycompany.javaquiz;

import com.quiz.modelo.Quiz;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Stage primerStage;
    private static App instance; 
    private Quiz quiz;

    @Override
    public void start(Stage stage) throws Exception {
        instance = this;
        primerStage = stage;
        
        this.quiz = new Quiz(); 
        
        mostrarInicio();
    }

    public static App getInstance() {
        return instance;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    // primera pantalla
    public void mostrarInicio() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("inicio.fxml"));
            Parent root = loader.load();
            Scene sceneInicio = new Scene(root); 
            
            primerStage.setTitle("JavaQuizFX");
            primerStage.setScene(sceneInicio);
            primerStage.show();
        } catch (IOException e) {
            System.err.println("Error al cargar inicio.fxml: " + e.getMessage());
        }
    }

    // segunda pantalla
    public void mostrarQuiz() {
        try {
            this.quiz.reiniciarQuiz();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("quiz.fxml"));
            Parent root = loader.load();
            Scene sceneQuiz = new Scene(root);
            primerStage.setScene(sceneQuiz);
        } catch (IOException e) {
            System.err.println("Error al cargar quiz.fxml");
        }
    }

    // tercera pantalla
    public void mostrarResultado() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("resultado.fxml"));
            Parent root = loader.load();
            Scene sceneResultado = new Scene(root);
            primerStage.setScene(sceneResultado);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void mostrarPuntuaciones() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("puntuaciones.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        primerStage.setScene(scene);
    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    public static void main(String[] args) {
        launch(args);
    }
}