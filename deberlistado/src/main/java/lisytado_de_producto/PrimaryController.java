package lisytado_de_producto;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;

public class PrimaryController {

    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, String> nombreColumn;
    @FXML
    private TableColumn<Producto, Double> precioColumn;
    @FXML
    private TableColumn<Producto, String> categoriaColumn;
    @FXML
    private TableColumn<Producto, String> disponibilidadColumn;
    @FXML
    private TableColumn<Producto, Boolean> envioGratuitoColumn;
    @FXML
    private TableColumn<Producto, Boolean> garantiaColumn;
    @FXML
    private TableColumn<Producto, Boolean> ofertaColumn;

    private ObservableList<Producto> productos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        precioColumn.setCellValueFactory(new PropertyValueFactory<>("precio"));
        categoriaColumn.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        disponibilidadColumn.setCellValueFactory(new PropertyValueFactory<>("disponibilidad"));
        envioGratuitoColumn.setCellValueFactory(new PropertyValueFactory<>("envioGratuito"));
        garantiaColumn.setCellValueFactory(new PropertyValueFactory<>("garantiaExtendida"));
        ofertaColumn.setCellValueFactory(new PropertyValueFactory<>("enOferta"));

        tablaProductos.setItems(productos);

        // Agregar algunos productos de ejemplo
        productos.add(new Producto("Producto 1", 10.0, "Electrónica", "Disponible", 
            true, false, false, "Descripción del producto 1"));
        productos.add(new Producto("Producto 2", 20.0, "Hogar", "No disponible", 
            false, true, true, "Descripción del producto 2"));
        productos.add(new Producto("Producto 3", 30.0, "Ropa", "Disponible", 
            true, true, false, "Descripción del producto 3"));
    }

    @FXML
    private void onCrearProducto() throws IOException {
        App.setRoot("secondary");
    }

    @FXML
    private void onVerDetalles() {
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Detalles del Producto");
            alert.setHeaderText(productoSeleccionado.getNombre());
            alert.setContentText("Descripción: " + productoSeleccionado.getDescripcion());
            alert.showAndWait();
        }
    }

    @FXML
    private void onEliminarProducto() {
        Producto productoSeleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (productoSeleccionado != null) {
            productos.remove(productoSeleccionado);
        }
    }
}
