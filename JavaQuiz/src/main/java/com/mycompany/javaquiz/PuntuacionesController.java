package com.mycompany.javaquiz;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableRow;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import java.io.*;
import java.util.*;
    

public class PuntuacionesController {

    @FXML private TableView<FilaPuntuacion> tablaPuntuaciones;
    @FXML private TableColumn<FilaPuntuacion, Integer> colNumero;
    @FXML private TableColumn<FilaPuntuacion, String>  colNombre;
    @FXML private TableColumn<FilaPuntuacion, String>  colPuntuacion;
    @FXML private TableColumn<FilaPuntuacion, String>  colFecha;

    @FXML public void initialize() {
        
        colNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPuntuacion.setCellValueFactory(new PropertyValueFactory<>("puntuacion"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        cargarPuntuaciones();
    }

    private void cargarPuntuaciones() {
        ObservableList<FilaPuntuacion> lista = FXCollections.observableArrayList();
        List<String[]> datos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("puntuaciones.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    datos.add(partes);
                }
            }
        } catch (IOException e) {
            System.err.println("No se encontró el archivo de puntuaciones.");
        }

        // Ordenar de mayor a menor puntuación
        datos.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));

        for (int i = 0; i < datos.size(); i++) {
            String[] d = datos.get(i);
            lista.add(new FilaPuntuacion(i + 1, d[0], d[1] + "%", d[2]));
        }

        tablaPuntuaciones.setItems(lista);

        // Poner en negrita la última fila (la más reciente antes de ordenar)
        
        tablaPuntuaciones.setRowFactory(tv -> new TableRow<FilaPuntuacion>() {
    @Override
    protected void updateItem(FilaPuntuacion item, boolean empty) {
        super.updateItem(item, empty);
        if (item == null || empty) {
            setStyle("");
        } else if (getIndex() == lista.size() - 1) {
            setStyle("-fx-font-weight: bold;");
        } else {
            setStyle("");
        }
        }
        });
    }

    @FXML
    private void onBorrarPuntuaciones(ActionEvent event) {
        try (FileWriter fw = new FileWriter("puntuaciones.txt", false)) {
            fw.write("");
        } catch (IOException e) {
            System.err.println("Error al borrar puntuaciones.");
        }
        tablaPuntuaciones.getItems().clear();
    }

    @FXML
    private void onVolver(ActionEvent event) {
        App.getInstance().mostrarInicio();
    }

    // Clase interna para la tabla
    public static class FilaPuntuacion {
        private final int numero;
        private final String nombre;
        private final String puntuacion;
        private final String fecha;

        public FilaPuntuacion(int numero, String nombre, String puntuacion, String fecha) {
            this.numero = numero;
            this.nombre = nombre;
            this.puntuacion = puntuacion;
            this.fecha = fecha;
        }

        public int getNumero() { return numero; }
        public String getNombre() { return nombre; }
        public String getPuntuacion() { return puntuacion; }
        public String getFecha() { return fecha; }
    }
}
    