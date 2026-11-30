import javax.swing.*;
import java.security.PrivateKey;
import java.util.ArrayList;

public class Controller {

    private View view;
    private CatalogoProductos catalogo;
    private boolean productosCreados = false;

    public Controller () {
        this.view = new View();
    }

    public void start() {
        view.showWelcomeMessage();

        boolean running = true;

        while (running) {
            String selection = view.showMainMenu();
            if (selection.equals(MenuOptions.SALIR)){
                running = false;
                view.showExitMessage();
            }
            if (selection.equals(MenuOptions.PRODUCTOS)) {
                manageProductos();
            }
            if (selection.equals(MenuOptions.CARRITO)) {
                //manageCarrito(); //Ya cree como unas variables finales como para que te guíes
                                 //que debe tener el menu de cada cosa
            }
            if (selection.equals(MenuOptions.PEDIDOS)) {
                //managePedidos(); //Lo mismo con esto
            }
        }
    }

    public void manageProductos () {
        boolean running = true;
        while (running) {
            String selection = view.showProductosMenu();

            if (selection.equals(MenuOptions.SALIR)) {
                running = false;
            }
            if (selection.equals(MenuOptions.VER_PRODUCTOS)) {
                mostrarProductos();
            }
        }
    }





























    public void mostrarProductos () {

        if (!productosCreados) {
            catalogo = CatalogoProductos.crearProductos();
            productosCreados = true;
        }

        DefaultListModel<Producto> modelo = new DefaultListModel<>();

        for (Producto producto : catalogo.getCatalogo()) {
            modelo.addElement(producto);
        }
        JList<Producto> lista = new JList<>(modelo);
        JScrollPane scroll = new JScrollPane(lista);

        JOptionPane.showMessageDialog(null,
                scroll,
                "Productos",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
