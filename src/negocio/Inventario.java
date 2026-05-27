package negocio;

import modelo.Producto;
import modelo.ProductoPerecedero;
import modelo.ProductoNoPerecedero;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación concreta de IGestionable.
 * Centraliza toda la lógica de negocio del inventario.
 */
public class Inventario implements IGestionable {

    private final List<Producto> productos = new ArrayList<>();

    // ──────────────────────────────────────────────
    //  CRUD
    // ──────────────────────────────────────────────

    @Override
    public void agregarProducto(Producto p) {
        if (buscarProducto(p.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con ID: " + p.getId());
        }
        productos.add(p);
    }

    @Override
    public boolean eliminarProducto(String id) {
        return productos.removeIf(p -> p.getId().equalsIgnoreCase(id));
    }

    @Override
    public Producto buscarProducto(String id) {
        return productos.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos);
    }

    // ──────────────────────────────────────────────
    //  Reportes
    // ──────────────────────────────────────────────

    @Override
    public double calcularValorInventario() {
        return productos.stream()
                .mapToDouble(Producto::calcularValorTotal)
                .sum();
    }

    /** Devuelve solo productos perecederos vencidos o próximos a vencer (≤ 7 días). */
    public List<ProductoPerecedero> alertasVencimiento() {
        return productos.stream()
                .filter(p -> p instanceof ProductoPerecedero)
                .map(p -> (ProductoPerecedero) p)
                .filter(p -> p.diasParaVencer() <= 7)
                .collect(Collectors.toList());
    }

    /** Devuelve productos no perecederos que requieren reabastecimiento. */
    public List<ProductoNoPerecedero> alertasStockBajo() {
        return productos.stream()
                .filter(p -> p instanceof ProductoNoPerecedero)
                .map(p -> (ProductoNoPerecedero) p)
                .filter(ProductoNoPerecedero::requiereReabastecimiento)
                .collect(Collectors.toList());
    }

    public int totalProductos() {
        return productos.size();
    }
}