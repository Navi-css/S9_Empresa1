package modelo;

/**
 * Clase abstracta base que representa un producto del inventario.
 * Aplica encapsulamiento y sirve como raíz de la jerarquía de herencia.
 */
public abstract class Producto {

    private String id;
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto(String id, String nombre, int cantidad, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters y Setters
    public String getId()                    { return id; }
    public String getNombre()               { return nombre; }
    public int getCantidad()                { return cantidad; }
    public double getPrecio()              { return precio; }

    public void setNombre(String nombre)    { this.nombre = nombre; }
    public void setCantidad(int cantidad)   { this.cantidad = cantidad; }
    public void setPrecio(double precio)   { this.precio = precio; }

    /**
     * Método polimórfico: cada subclase define su propia descripción de tipo.
     */
    public abstract String getTipo();

    /**
     * Método polimórfico: calcula el valor total en inventario según la lógica del subtipo.
     */
    public abstract double calcularValorTotal();

    @Override
    public String toString() {
        return String.format(
                "[%s] %-25s | Tipo: %-15s | Cant: %3d | Precio: $%7.2f | Valor total: $%9.2f",
                id, nombre, getTipo(), cantidad, precio, calcularValorTotal()
        );
    }
}