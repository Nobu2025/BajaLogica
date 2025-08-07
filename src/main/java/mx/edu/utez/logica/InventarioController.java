package mx.edu.utez.logica;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;


import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.stage.Stage;


public class InventarioController implements Initializable {

    @FXML private TableView<tablita> tabla;

    @FXML private TableColumn<tablita, String> codigoBien;
    @FXML private TableColumn<tablita, String> descripcion;
    @FXML private TableColumn<tablita, String> marca;
    @FXML private TableColumn<tablita, String> modelo;
    @FXML private TableColumn<tablita, String> numSerie;
    @FXML private TableColumn<tablita, String> estado;
    @FXML private Button Eliminar;
    @FXML private Button Actualizar;
    @FXML private Button cambiarEstado;
    @FXML private Button cambiarEliminar;

    private ObservableList<tablita> datos2 = FXCollections.observableArrayList();

    @Override
   public void initialize(URL location, ResourceBundle resources) {
        codigoBien.setCellValueFactory(new PropertyValueFactory<>("codigoBien"));
        descripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        marca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        modelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        numSerie.setCellValueFactory(new PropertyValueFactory<>("numSerie"));
        estado.setCellValueFactory(new PropertyValueFactory<>("estado"));


        tabla.setItems(datos2);
        cargarDatos();

    }
    private void cargarDatos() {
        try (Connection conn = Conexion.obtenerConexion()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM INVENTARIO");


            while (rs.next()) {
                tablita fila = new tablita(
                        rs.getString("codigoBien"),
                        rs.getString("descripcion"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("numSerie"),
                        rs.getString("estado")
                );
                datos2.add(fila);


            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }



    }
    @FXML
    private void cambiarEstado(ActionEvent event) {
        tablita selecciona = tabla.getSelectionModel().getSelectedItem();
        String nuevoEstado;
        if (selecciona.getEstado().equals("ACTIVO")) {
                nuevoEstado = "INACTIVO";

        } else {
            nuevoEstado = "ACTIVO";
        }
        selecciona.setEstado(nuevoEstado);
        tabla.refresh();
    }
    @FXML
    private void cambiarEliminar() {
        tablita selecciona = tabla.getSelectionModel().getSelectedItem();
        String nuevoEstado;
        if (selecciona != null) {
            datos2.remove(selecciona);

        } else {

            System.out.println("Selecciona una columna");
        }
        tabla.refresh();
    }

    }















