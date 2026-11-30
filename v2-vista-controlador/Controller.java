/**
 * 
 * Author: Eric, Sergio
 * Version: 1.1V
 * 
 * 
 */

import javax.swing.*;
import java.security.PrivateKey;
import java.util.ArrayList;

public class Controller {

    private View view;
    private CatalogoProductos catalogo;
    private boolean productosCreados = false;
    private DefaultListModel<DetallePedido> carrito= new DefaultListModel<>();
    private DefaultListModel<DefaultListModel<DetallePedido>> pedidos= new DefaultListModel<>();
    public static void main(String[] args) {
        Controller controller = new Controller();
        controller.start();
    }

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
                manageCarrito(); 
            }
            if (selection.equals(MenuOptions.PEDIDOS)) {
                managePedidos(); 
            }
        }
    }


    
    

    // Metodos para de MenuOptions.PRODUCTOS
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
            if (selection.equals(MenuOptions.AGREGAR_CARRITO)) {
                agregarCarrito();
            }
            if (selection.equals(MenuOptions.VER_DESCUENTOS)) {
                verDescuentos();
            }            
        }
    }
    public void verDescuentos() {

        if (!productosCreados) {
            catalogo = CatalogoProductos.crearProductos();
            productosCreados = true;
        }
        
        
        String mensaje="";
        for (Producto producto : catalogo.getCatalogo()) {
            
            if (producto.getDescuento()!=0){
                mensaje+=producto.getNombre()+"| Descuento: "+ producto.getDescuento()+"%\n"
                +"Precio: "+producto.getPrecioNormal()+"---->"+producto.getPrecioFinal()+"\n";
            }
        }
        if (mensaje.equals("")) {
            JOptionPane.showMessageDialog(null, "No Existe Productos En Descuento En el Catalogo");
        }else{
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }      

    public void agregarCarrito() {

        if (!productosCreados) {
            catalogo = CatalogoProductos.crearProductos();
            productosCreados = true;
        }

        DefaultListModel<Producto> modelo = new DefaultListModel<>();

        for (Producto producto : catalogo.getCatalogo()) {
            modelo.addElement(producto);
        }
        //Crear lista seleccionable con los productos
        JList<Producto> lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0);
        //Dar Formato
        lista.setCellRenderer(new DefaultListCellRenderer() {
        @Override
        public java.awt.Component getListCellRendererComponent(
                JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Producto p) {
                setText(p.getNombre() + " | Stock: " + p.getStock());
            }
            return this;
            }
        });

        //Crear el scroll
        JScrollPane scroll = new JScrollPane(lista);
        int opcion = JOptionPane.showConfirmDialog(
            null,
            scroll,
            "Selecciona un producto para el carrito",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        // ver cual producto escogio y casos unitarios
        if (opcion != JOptionPane.OK_OPTION) {
                return;
            }

            Producto seleccionado = lista.getSelectedValue();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar un producto.");
            return;
        }

        String inputCantidad = JOptionPane.showInputDialog(
                null,
                "Producto: " + seleccionado.getNombre() + " (Stock disponible: " + seleccionado.getStock() + ")\n"
                + "¿Qué cantidad deseas añadir al carrito?",
                "Cantidad",
                JOptionPane.QUESTION_MESSAGE
        );

        if (inputCantidad == null) {
            return; // El usuario canceló
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(inputCantidad.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un número entero válido.");
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor que 0.");
            return;
        }

        if (cantidad > seleccionado.getStock()) {
            JOptionPane.showMessageDialog(null, "No hay suficiente stock disponible.");
            return;
        }        
        DetallePedido pedido= new DetallePedido(seleccionado, cantidad);
        carrito.addElement(pedido);

    }    

    public void mostrarProductos () {
        System.out.println(productosCreados);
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
    // Metodos para de MenuOptions.CARRITO
    
    public void manageCarrito () {
        boolean running = true;
        while (running) {
            String selection = view.showCarritoMenu();

            if (selection.equals(MenuOptions.SALIR)) {
                running = false;
            }
            if (selection.equals(MenuOptions.QUITAR_CARRITO)) {
                
                quitarCarrito();
            }
            if (selection.equals(MenuOptions.VER_CARRITO)) {
                verCarrito();
            }
            if (selection.equals(MenuOptions.VACIAR_CARRITO)) {
                vaciarCarrito();
            }            
        }
    }
    public void verCarrito(){
        if (carrito.size()==0){
            JOptionPane.showMessageDialog(null, "No hay nada en el Carrito");
            return;
        }

        DefaultListModel<String> modelo = new DefaultListModel<>();

        for (int i=0; i<carrito.size(); i++){
            modelo.addElement(carrito.getElementAt(i).getProducto().getNombre()+" Cantidad: "+carrito.getElementAt(i).getCantidadProducto());
        }
        JList<String> lista = new JList<>(modelo);
        JScrollPane scroll = new JScrollPane(lista);

        JOptionPane.showMessageDialog(null,
                scroll,
                "Productos En Carrito",
                JOptionPane.INFORMATION_MESSAGE);

    }

    public  void vaciarCarrito(){
        if (carrito.size()==0){
            JOptionPane.showMessageDialog(null, "No hay nada en el Carrito");
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(
            null,
            "¿Está Seguro de vaciar el carrito?",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );
        
        if( confirmacion == JOptionPane.YES_OPTION){
            carrito.clear();
            JOptionPane.showMessageDialog(null, "El carrito ha sido vaciado");      
        }

    }
    public void quitarCarrito(){
        if (carrito.size()==0){
            JOptionPane.showMessageDialog(null, "No hay nada en el Carrito");
            return;
        }

        DefaultListModel<String> modelo = new DefaultListModel<>();

        for (int i=0; i<carrito.size(); i++){
            modelo.addElement(carrito.getElementAt(i).getProducto().getNombre()+" Cantidad: "+carrito.getElementAt(i).getCantidadProducto());
        }
        JList<String> lista = new JList<>(modelo);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0);
        JScrollPane scroll = new JScrollPane(lista);

        int opcion = JOptionPane.showConfirmDialog(null,
            scroll,
            "Selecciona el producto a eliminar",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        int index= lista.getSelectedIndex();
        if ( opcion != JOptionPane.OK_OPTION || index == -1) { return; }
        carrito.remove(index);
        JOptionPane.showMessageDialog(null, "El producto ha sido eliminado");
    }    

    // Metodos para de MenuOptions.PEDIDOS
    // public static final String VER_PEDIDOS = "VER_PEDIDOS";
    // public static final String HACER_PEDIDO  = "HACER_PEDIDO";
        public void managePedidos () {
        boolean running = true;
        while (running) {
            String selection = view.showPedidosMenu();

            if (selection.equals(MenuOptions.SALIR)) {
                running = false;
            }
            if (selection.equals(MenuOptions.HACER_PEDIDO)) {
                hacerPedido();
            }
            if (selection.equals(MenuOptions.VER_PEDIDOS)) {
                verPedidos();
            }     
        }
    }

    public void hacerPedido(){
         if (carrito.size()==0) {
            JOptionPane.showMessageDialog(null, "Agregue productos al carrito para hacer el pedido");
            return; 
        }
        DefaultListModel<DetallePedido> pedidoGuardado = new DefaultListModel<>();
        for (int i = 0; i < carrito.getSize(); i++) {
            pedidoGuardado.addElement(carrito.getElementAt(i));
            Producto BajarStock=catalogo.buscarPorNombre(carrito.getElementAt(i).getProducto().getNombre());
            BajarStock.descontarStock(carrito.getElementAt(i).getCantidadProducto());
        }
        pedidos.addElement(pedidoGuardado);
        carrito.clear();
        JOptionPane.showMessageDialog(null, "Su pedido a sido agregado");
    }

    public void verPedidos(){
        if (pedidos.size()==0){
            JOptionPane.showMessageDialog(null, "No hay pedidos aún");
            return;
        }

        //Lista de pedidos
        DefaultListModel<String> cantidadPedidos = new DefaultListModel<>();

        
        for (int i=0; i<pedidos.size(); i++){
            cantidadPedidos.addElement("Pedidos "+(i+1));
        }
        JList<String> lista = new JList<>(cantidadPedidos);
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lista.setSelectedIndex(0);
        JScrollPane scroll = new JScrollPane(lista);

        int opcion= JOptionPane.showConfirmDialog(null,
            scroll,
            "Selecciona el pedido a observar",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
            );
        
        //Lista por pedido
        int indicePedido=lista.getSelectedIndex();
        if( opcion != JOptionPane.OK_OPTION || indicePedido == -1) {
            return;}
        DefaultListModel<DetallePedido> PedidoSeleccionado = pedidos.getElementAt(indicePedido);

        
        DefaultListModel<String> modelo = new DefaultListModel<>();

        for (int i=0; i<PedidoSeleccionado.size(); i++) {
            modelo.addElement(PedidoSeleccionado.getElementAt(i).getProducto().getNombre()+"| Cantidad: "+ PedidoSeleccionado.getElementAt(i).getCantidadProducto());
        }
        JList<String> lista2 = new JList<>(modelo);
        JScrollPane scroll2 = new JScrollPane(lista2);

        JOptionPane.showMessageDialog(null,
                scroll2,
                "Productos",        
                JOptionPane.INFORMATION_MESSAGE);
    }
}

