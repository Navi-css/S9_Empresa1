package interfaz;

import modelo.Producto;
import modelo.ProductoPerecedero;
import modelo.ProductoNoPerecedero;
import negocio.Inventario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Capa de interfaz: menú de consola.
 * Solo se comunica con la capa de negocio, nunca con el modelo directamente de forma lógica.
 */
public class Menu {

    private final Inventario inventario;
    private final Scanner sc;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Menu(Inventario inventario) {
        this.inventario = inventario;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Opción: ");
            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> eliminarProducto();
                case 3 -> buscarProducto();
                case 4 -> listarProductos();
                case 5 -> mostrarAlertas();
                case 6 -> mostrarValorTotal();
                case 0 -> System.out.println("\nSistema cerrado. ¡Hasta pronto!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ──────────────────────────────────────────────
    //  Opciones del menú
    // ──────────────────────────────────────────────

    private void registrarProducto() {
        System.out.println("\n══ REGISTRAR PRODUCTO ══");

        String id = leerTextoObligatorio("ID del producto: ");
        if (inventario.buscarProducto(id) != null) {
            System.out.println("⚠ Ya existe un producto con ese ID.");
            return;
        }

        String nombre = leerTextoObligatorio("Nombre: ");
        int cantidad  = leerEnteroPositivo("Cantidad: ");
        double precio = leerDecimalPositivo("Precio unitario ($): ");

        System.out.println("Tipo de producto:");
        System.out.println("  1. Perecedero");
        System.out.println("  2. No Perecedero");
        int tipo = leerEntero("Tipo: ");

        Producto nuevo;
        if (tipo == 1) {
            LocalDate fecha = leerFecha("Fecha de vencimiento (dd/MM/yyyy): ");
            nuevo = new ProductoPerecedero(id, nombre, cantidad, precio, fecha);
        } else if (tipo == 2) {
            int stockMin = leerEnteroPositivo("Stock mínimo: ");
            nuevo = new ProductoNoPerecedero(id, nombre, cantidad, precio, stockMin);
        } else {
            System.out.println("Tipo no reconocido. Operación cancelada.");
            return;
        }

        inventario.agregarProducto(nuevo);
        System.out.println("Producto registrado exitosamente.");
    }

    private void eliminarProducto() {
        System.out.println("\n══ ELIMINAR PRODUCTO ══");
        String id = leerTextoObligatorio("ID del producto a eliminar: ");
        if (inventario.eliminarProducto(id)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("No se encontró un producto con ID: " + id);
        }
    }

    private void buscarProducto() {
        System.out.println("\n══ BUSCAR PRODUCTO ══");
        String id = leerTextoObligatorio("ID del producto: ");
        Producto p = inventario.buscarProducto(id);
        if (p != null) {
            System.out.println("\n" + p);
        } else {
            System.out.println(" Producto no encontrado.");
        }
    }

    private void listarProductos() {
        System.out.println("\n══ INVENTARIO COMPLETO ══");
        List<Producto> lista = inventario.listarProductos();
        if (lista.isEmpty()) {
            System.out.println("  (Sin productos registrados)");
            return;
        }
        lista.forEach(p -> System.out.println("  " + p));
        System.out.printf("\nTotal de productos: %d%n", inventario.totalProductos());
    }

    private void mostrarAlertas() {
        System.out.println("\n══ ALERTAS DEL SISTEMA ══");

        List<ProductoPerecedero> vencidos = inventario.alertasVencimiento();
        System.out.println("\n Perecederos próximos a vencer o vencidos:");
        if (vencidos.isEmpty()) {
            System.out.println("  (Ninguno)");
        } else {
            vencidos.forEach(p -> System.out.println("  " + p));
        }

        List<ProductoNoPerecedero> stockBajo = inventario.alertasStockBajo();
        System.out.println("\n No Perecederos con stock bajo:");
        if (stockBajo.isEmpty()) {
            System.out.println("  (Ninguno)");
        } else {
            stockBajo.forEach(p -> System.out.println("  " + p));
        }
    }

    private void mostrarValorTotal() {
        System.out.printf("%n══ VALOR TOTAL DEL INVENTARIO ══%n");
        System.out.printf("  $ %.2f%n", inventario.calcularValorInventario());
    }

    // ──────────────────────────────────────────────
    //  Helpers de entrada
    // ──────────────────────────────────────────────

    private void mostrarMenuPrincipal() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   SISTEMA DE INVENTARIO POO  ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Registrar producto       ║");
        System.out.println("║  2. Eliminar producto        ║");
        System.out.println("║  3. Buscar producto          ║");
        System.out.println("║  4. Listar productos         ║");
        System.out.println("║  5. Ver alertas              ║");
        System.out.println("║  6. Valor total inventario   ║");
        System.out.println("║  0. Salir                    ║");
        System.out.println("╚══════════════════════════════╝");
    }

    private String leerTextoObligatorio(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = sc.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("Este campo es obligatorio.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    private int leerEntero(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int v = Integer.parseInt(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private int leerEnteroPositivo(String prompt) {
        while (true) {
            int v = leerEntero(prompt);
            if (v >= 0) return v;
            System.out.println("El valor no puede ser negativo.");
        }
    }

    private double leerDecimalPositivo(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= 0) return v;
                System.out.println("El precio no puede ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un valor decimal válido (ej: 1.50).");
            }
        }
    }

    private LocalDate leerFecha(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return LocalDate.parse(sc.nextLine().trim(), FMT);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use dd/MM/yyyy (ej: 31/12/2025).");
            }
        }
    }
}