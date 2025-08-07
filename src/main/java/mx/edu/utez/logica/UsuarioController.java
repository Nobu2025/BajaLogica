package mx.edu.utez.logica;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioController {

    @FXML private TextField codigoBienField;
    @FXML private TextField descripcionField;
    @FXML private TextField marcaField;
    @FXML private TextField modeloField;
    @FXML private TextField numSerieField;
    @FXML private TextField estadoField;
    @FXML private Button Menu;

    @FXML
    protected void initialize() {
        // Inicialización si se requiere
    }

    @FXML
    protected void onRegisterButtonClick() {
        if (validateFields()) {
            String codigoBien = codigoBienField.getText().trim();
            String descripcion = descripcionField.getText().trim();
            String marca = marcaField.getText().trim();
            String modelo = modeloField.getText().trim();
            String numSerie = numSerieField.getText().trim();
            String estado = estadoField.getText().trim();

            boolean exito = guardarInventario(codigoBien, descripcion, marca, modelo, numSerie, estado);

            if (exito) {
                showAlert("Registro Exitoso", "Inventario Registrado",
                        String.format("Código: %s\nDescripción: %s\nMarca: %s\nModelo: %s\nNúmero de Serie: %s\nEstado: %s",
                                codigoBien, descripcion, marca, modelo, numSerie, estado));
                clearForm();
            }
        }
    }

    @FXML
    protected void onCancelButtonClick() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Cancelar");
        alert.setHeaderText("¿Cancelar registro?");
        alert.setContentText("¿Está seguro que desea cancelar el registro del bien?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                clearForm();
                showAlert("Registro Cancelado", null, "El registro del bien ha sido cancelado.");
            }
        });
    }

    @FXML
    protected void Devolver(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Inventario.fxml")); // Asegúrate que este archivo exista
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    private boolean guardarInventario(String codigoBien, String descripcion, String marca, String modelo, String numSerie, String estado) {
        String sql = "INSERT INTO INVENTARIO (codigoBien, descripcion, marca, modelo, numSerie, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigoBien);
            stmt.setString(2, descripcion);
            stmt.setString(3, marca);
            stmt.setString(4, modelo);
            stmt.setString(5, numSerie);
            stmt.setString(6, estado);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al guardar inventario: " + e.getMessage());
            return false;
        }
    }

    private boolean validateFields() {
        StringBuilder errors = new StringBuilder();

        if (codigoBienField.getText().trim().isEmpty()) errors.append("• Código del bien es obligatorio\n");
        if (descripcionField.getText().trim().isEmpty()) errors.append("• Descripción es obligatoria\n");
        if (marcaField.getText().trim().isEmpty()) errors.append("• Marca es obligatoria\n");
        if (modeloField.getText().trim().isEmpty()) errors.append("• Modelo es obligatorio\n");
        if (numSerieField.getText().trim().isEmpty()) errors.append("• Número de serie es obligatorio\n");
        if (estadoField.getText().trim().isEmpty()) errors.append("• Estado es obligatorio\n");

        if (errors.length() > 0) {
            showAlert("Campos Requeridos", "Faltan campos por completar", errors.toString());
            return false;
        }

        return true;
    }

    private void clearForm() {
        codigoBienField.clear();
        descripcionField.clear();
        marcaField.clear();
        modeloField.clear();
        numSerieField.clear();
        estadoField.clear();
    }

    private void showAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
