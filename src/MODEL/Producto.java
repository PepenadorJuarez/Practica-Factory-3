package MODEL;

public class Producto<T> {

    private String nombre;
    private T precio;

    public Producto(String nombre, T precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public T getPrecio() {
        return precio;
    }
}