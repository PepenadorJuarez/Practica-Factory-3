package CONTROLLER;

import MODEL.Producto;
import MODEL.ProductoFactory;
import VIEW.ProductoView;

public class ProductoController {

    private ProductoView vista;

    public ProductoController(ProductoView vista) {
        this.vista = vista;
    }

    public void mostrarProducto(String tipo) {
        Producto<?> producto = ProductoFactory.crearProducto(tipo);
        vista.mostrarProducto(producto);
    }
}