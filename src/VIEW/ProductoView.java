package VIEW;

import MODEL.Producto;

public class ProductoView {

    public void mostrarProducto(Producto<?> producto) {
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio: " + producto.getPrecio());
    }
}