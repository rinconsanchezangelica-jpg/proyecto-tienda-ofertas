import java.security.PrivateKey;

public class Controller {

    private View view;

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
                //manageProductos(); Debes crear este metodo aca en el controlador y agregarle el
                //y en ese mismo metodo le metes el view.showProductosMenu() en este caso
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
}
