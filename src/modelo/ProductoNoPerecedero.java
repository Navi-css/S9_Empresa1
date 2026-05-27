package modelo;

/**
 * Representa productos sin fecha de vencimiento.
 * Agrega lógica de stock mínimo requerido.
 */
public class ProductoNoPerecedero extends Producto {

    private int stockMinimo;

    public ProductoNoPerecedero(String id, String nombre, int cantidad,
                                double precio, int stockMinimo) {
        super(id, nombre, cantidad, precio);
        this.stockMinimo = stockMinimo;
    }

    public int getStockMinimo()              { return stockMinimo; }
    public void setStockMinimo(int min)      { this.stockMinimo = min; }

    public boolean requiereReabastecimiento() {
        return getCantidad() <= stockMinimo;
    }

    @Override
    public String getTipo() {
        return "No Perecedero";
    }

    /**
     * Valor total directo: cantidad × precio (sin descuento).
     */
    @Override
    public double calcularValorTotal() {
        return getCantidad() * getPrecio();
    }

    @Override
    public String toString() {
        String alerta = requiereReabastecimiento() ? " |  STOCK BAJO" : "";
        return super.toString() + String.format(" | Stock mín: %d%s", stockMinimo, alerta);
    }
}