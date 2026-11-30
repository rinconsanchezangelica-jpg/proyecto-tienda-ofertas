import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * @author Erick
 * @version 1.1v
 */

public class View {
    public void showWelcomeMessage() {
        JOptionPane.showMessageDialog(null,
                "Bienvenido a la tienda de descuentos",
                "Tienda de Descuentos",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void showExitMessage() {
        JOptionPane.showMessageDialog(null,
                "Gracias por visitar nuestra tienda.",
                "Tienda de Descuentos",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public String showMainMenu() {
        String [] options = {
                "Productos",
                "Carrito",
                "Pedidos",
                "Salir"};

        String selection = (String) JOptionPane.showInputDialog(null,
                "Selecciona una opcion: ",
                "Tienda de Ofertas - Menu Principal",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options [0]);

        if (selection == null || selection.equals(options[options.length-1])) {
            return MenuOptions.SALIR;
        }

        if (selection.equals(options[0])) {
            return MenuOptions.PRODUCTOS;
        }

        if (selection.equals(options[1])) {
            return MenuOptions.CARRITO;
        }

        if (selection.equals(options[2])) {
            return MenuOptions.PEDIDOS;
        }

        throw new IllegalArgumentException("Opcion Desconocida del Menu: " + selection);
    }

    public String showProductosMenu() {
        String [] options = {
                "Ver productos",
                "Agregar al Carrito",
                "Ver Descuentos",
                "Salir"};

        String selection = (String) JOptionPane.showInputDialog(null,
                "Selecciona una opcion: ",
                "Tienda de Ofertas - Menu Productos",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options [0]);

        if (selection == null || selection.equals(options[options.length-1])) {
            return MenuOptions.SALIR;
        }

        if (selection.equals(options[0])) {
            return MenuOptions.VER_PRODUCTOS;
        }

        if (selection.equals(options[1])) {
            return MenuOptions.AGREGAR_CARRITO;
        }

        if (selection.equals(options[2])) {
            return MenuOptions.VER_DESCUENTOS;
        }

        throw new IllegalArgumentException("Opcion Desconocida del Menu: " + selection);
    }
    public String showCarritoMenu() {
        String [] options = {
                "Quitar Producto del Carrito",
                "Vaciar Carrito",
                "Ver Carrito",
                "Salir"
        };

        String selection = (String) JOptionPane.showInputDialog(null,
                "Selecciona una opcion: ",
                "Tienda de Ofertas - Menu Carrito",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options [0]);

        if (selection == null || selection.equals(options[options.length-1])) {
            return MenuOptions.SALIR;
        }

        if (selection.equals(options[0])) {
            return MenuOptions.QUITAR_CARRITO;
        }

        if (selection.equals(options[1])) {
            return MenuOptions.VACIAR_CARRITO;
        }

        if (selection.equals(options[2])) {
            return MenuOptions.VER_CARRITO;
        }


        throw new IllegalArgumentException("Opcion Desconocida del Menu: " + selection);
    }
    public String showPedidosMenu() {
        String [] options = {
                "Ver Pedidos",
                "Hacer Pedido",
                "Salir"
        };

        String selection = (String) JOptionPane.showInputDialog(null,
                "Selecciona una opcion: ",
                "Tienda de Ofertas - Menu Productos",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options [0]);

        if (selection == null || selection.equals(options[options.length-1])) {
            return MenuOptions.SALIR;
        }

        if (selection.equals(options[0])) {
            return MenuOptions.VER_PEDIDOS;
        }

        if (selection.equals(options[1])) {
            return MenuOptions.HACER_PEDIDO;
        }


        throw new IllegalArgumentException("Opcion Desconocida del Menu: " + selection);
    }


}
