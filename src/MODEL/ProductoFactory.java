package MODEL;

public class ProductoFactory {

    public static Producto<?> crearProducto(String tipo) {

        if (tipo.equalsIgnoreCase("BARATO")) {
            return new Producto<Double>("Producto económico", 99.99);
        }
        else if (tipo.equalsIgnoreCase("CARO")) {
            return new Producto<Integer>("Producto premium", 1500);
        }

        return null;
    }
}