import java.util.ArrayList;

/**
 * Guarda y administra la lista de productos. Permite agregar, buscar
 * por id o por nombre, eliminar y listar los productos.
 * Las busquedas devuelven null cuando no encuentran nada.
 *
 * @author Angelica
 * @version 26/11/2026
 */
public class CatalogoProductos {
    private ArrayList<Producto> productos;

    public CatalogoProductos() {
        productos = new ArrayList<>();
    }

    public void agregar(Producto p) {
        if (p == null)
            throw new IllegalArgumentException("El producto no puede estar vacio");
        productos.add(p);
    }

    public Producto buscarPorId(int id) {
        for (Producto p : productos)
            if (p.getId() == id) return p;
        return null;
    }

    public Producto buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Producto p : productos)
            if (p.getNombre().equalsIgnoreCase(nombre.trim())) return p;
        return null;
    }

   
    public Producto eliminar(int id) {
        Producto p = buscarPorId(id);
        if (p != null) productos.remove(p);
        return p;
    }

    public ArrayList<Producto> listar() {
        return new ArrayList<>(productos);   // copia para recorrer los productos del catalogo, para evitar modificaciones 
    }

    public ArrayList<Producto> getCatalogo() {
        return new ArrayList<>(CatalogoProductos.crearProductos().productos);
    }



    public int size() {
        return productos.size();
    }

    public static CatalogoProductos crearProductos() {

        CatalogoProductos productos = new CatalogoProductos();

        productos.agregar(new Producto("Audífonos Bluetooth", "TechStore", 85000, 15, 20));
        productos.agregar(new Producto("Teclado mecánico", "GamerZone", 150000, 10, 12));
        productos.agregar(new Producto("Mouse inalámbrico", "TechStore", 65000, 20, 30));
        productos.agregar(new Producto("Monitor 24 pulgadas", "CompuMax", 580000, 5, 8));
        productos.agregar(new Producto("Micrófono USB", "AudioPro", 120000, 25, 15));
        productos.agregar(new Producto("Parlante Bluetooth", "AudioPro", 95000, 0, 18));
        productos.agregar(new Producto("Webcam HD", "CompuMax", 110000, 10, 10));
        productos.agregar(new Producto("Silla gamer", "GamerZone", 750000, 30, 5));
        productos.agregar(new Producto("Disco SSD 1TB", "TechStore", 320000, 15, 25));
        productos.agregar(new Producto("Tablet 10 pulgadas", "ElectroShop", 890000, 12, 7));
        productos.agregar(new Producto("Cargador USB-C", "ElectroShop", 45000, 5, 40));
        productos.agregar(new Producto("Control inalámbrico", "GamerZone", 180000, 20, 14));
        productos.agregar(new Producto("Memoria USB 64GB", "CompuMax", 35000, 10, 50));
        productos.agregar(new Producto("Impresora multifuncional", "ElectroShop", 420000, 0, 6));
        productos.agregar(new Producto("Laptop", "TechStore", 2800000, 8, 4));

        return productos;
    }
}
