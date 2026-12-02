package com.quiz.modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Quiz {
    private ArrayList<Pregunta> preguntas;
    private int preguntaActual;
    private int aciertos;
    private int errores;
    
    public Quiz(){
        this.preguntas = new ArrayList<>();
        this.preguntaActual = 0;
        this.aciertos = 0;
        this.errores = 0;
        cargarPreguntas();
    }
    
    //Gestion de archivos
    public void cargarPreguntas(){
        String archivo = "preguntas.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = br.readLine()) != null){
            if (linea.trim().isEmpty()) continue;       //para validar lineas vacias
            
            String[] partes = linea.split(";");         //para separar los datos
            
            if (partes.length == 6){
                Pregunta p = new Pregunta(partes[0], partes[1], partes[2], partes[3], partes[4], partes[5]);
                preguntas.add(p);
            }
          }
        }catch (IOException e ){
            System.err.println("Error al leer el archivo: " + e.getMessage());
        } 
    }
    
    //puntuacion
    public boolean verificarRespuesta(String respuestaUsuario){
        if (respuestaUsuario == null || respuestaUsuario.isEmpty()) return false;
        
        Pregunta p = preguntas.get(preguntaActual);
        if (p.esCorrecta(respuestaUsuario)){
            aciertos ++;
            return true;
        }else {
            errores ++;
            return false;
        }
        }
    public double calcularNota(){
        if (preguntas.isEmpty()) return 0;
        return (double) aciertos / preguntas.size() * 10;
    }
    
    public double calcularPorcentaje() {
        if (preguntas.isEmpty()) return 0.0;
        return ((double) aciertos / preguntas.size()) * 100;
    }
    
    //getters
    
    public Pregunta getPreguntaActualObjeto(){
        return preguntas.get(preguntaActual);
    }
    
    public int getPreguntaActualNumero(){
        return preguntaActual + 1;
    }
    
    public int getTotalPreguntas(){
        return preguntas.size();
    }
    
    public int getAciertos(){
        return aciertos;
    }
    
    public int getErrores(){
        return errores;
    }
    
   public void siguientePregunta() {
        if (preguntaActual < preguntas.size() - 1) {
            preguntaActual++;
        }
    }
   
    public void reiniciarQuiz() {
        this.preguntaActual = 0;
        this.aciertos = 0;
        this.errores = 0;
    } 

}

    
