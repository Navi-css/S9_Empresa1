package negocio;

import modelo.Producto;
import java.util.List;

/**
 * Interfaz que define el contrato de gestión del inventario.
 * Permite sustituir implementaciones sin cambiar el código cliente (polimorfismo de interfaz).
 */
public interface IGestionable {
    void agregarProducto(Producto p);
    boolean eliminarProducto(String id);
    Producto buscarProducto(String id);
    List<Producto> listarProductos();
    double calcularValorInventario();
}