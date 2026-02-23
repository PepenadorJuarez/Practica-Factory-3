import CONTROLLER.ProductoController;
import VIEW.ProductoView;

public class Cliente {

    public static void main(String[] args) {

        ProductoView vista = new ProductoView();
        ProductoController controller = new ProductoController(vista);

        controller.mostrarProducto("BARATO");
        System.out.println("-----");
        controller.mostrarProducto("CARO");
    }
}