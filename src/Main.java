import interfaz.Menu;
import modelo.ProductoNoPerecedero;
import modelo.ProductoPerecedero;
import negocio.Inventario;

import java.time.LocalDate;

/**
 * Punto de entrada de la aplicación.
 * Carga datos de prueba y lanza el menú.
 */
public class Main {

    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // ── Datos de prueba ──────────────────────────────────────────
        inventario.agregarProducto(new ProductoPerecedero(
                "P001", "Leche entera 1L", 50, 1.20,
                LocalDate.now().plusDays(3)));

        inventario.agregarProducto(new ProductoPerecedero(
                "P002", "Yogur frutado 200g", 30, 0.85,
                LocalDate.now().plusDays(10)));

        inventario.agregarProducto(new ProductoPerecedero(
                "P003", "Queso fresco 500g", 15, 3.50,
                LocalDate.now().minusDays(1)));   // ya vencido

        inventario.agregarProducto(new ProductoNoPerecedero(
                "N001", "Tornillos 1/2 pulgada (x100)", 8, 2.30, 10));

        inventario.agregarProducto(new ProductoNoPerecedero(
                "N002", "Aceite motor 10W-40 1L", 25, 8.75, 5));
        // ─────────────────────────────────────────────────────────────

        new Menu(inventario).iniciar();
    }
}