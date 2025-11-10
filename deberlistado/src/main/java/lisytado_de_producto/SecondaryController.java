package lisytado_de_producto;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

public class SecondaryController {
    @FXML private TextField nombreField;
    @FXML private TextField precioField;
    @FXML private ComboBox<String> categoriaCombo;
    @FXML private RadioButton dispRB;
    @FXML private RadioButton noDispRB;
    @FXML private CheckBox envioCheck;
    @FXML private CheckBox garantiaCheck;
    @FXML private CheckBox ofertaCheck;
    @FXML private TextArea descripcionArea;

    @FXML
    public void initialize() {
        // Configurar el grupo de radio buttons
        ToggleGroup disponibilidadGroup = new ToggleGroup();
        dispRB.setToggleGroup(disponibilidadGroup);
        noDispRB.setToggleGroup(disponibilidadGroup);
        
        // Agregar categorías al combo box
        categoriaCombo.getItems().addAll("Electrónica", "Hogar", "Ropa", "Juguetes", "Libros");
    }

    @FXML
    private void onGuardarProducto() throws IOException {
        if (validarCampos()) {
            // Crear nuevo producto
            Producto producto = new Producto(
                nombreField.getText(),
                Double.parseDouble(precioField.getText()),
                categoriaCombo.getValue(),
                dispRB.isSelected() ? "Disponible" : "No disponible",
                envioCheck.isSelected(),
                garantiaCheck.isSelected(),
                ofertaCheck.isSelected(),
                descripcionArea.getText()
            );
            
            // Volver a la vista principal
            App.setRoot("primary");
        }
    }

    @FXML
    private void onCancelar() throws IOException {
        App.setRoot("primary");
    }

    private boolean validarCampos() {
        if (nombreField.getText().isEmpty()) {
            mostrarError("El nombre es obligatorio");
            return false;
        }
        
        try {
            Double.parseDouble(precioField.getText());
        } catch (NumberFormatException e) {
            mostrarError("El precio debe ser un número válido");
            return false;
        }
        
        if (categoriaCombo.getValue() == null) {
            mostrarError("Debe seleccionar una categoría");
            return false;
        }
        
        if (!dispRB.isSelected() && !noDispRB.isSelected()) {
            mostrarError("Debe seleccionar la disponibilidad");
            return false;
        }
        
        return true;
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}