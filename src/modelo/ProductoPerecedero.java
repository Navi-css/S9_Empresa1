package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Representa productos con fecha de vencimiento.
 * Hereda de Producto y agrega lógica de caducidad.
 */
public class ProductoPerecedero extends Producto {

    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String id, String nombre, int cantidad,
                              double precio, LocalDate fechaVencimiento) {
        super(id, nombre, cantidad, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    /** Días restantes antes del vencimiento (negativo = ya venció). */
    public long diasParaVencer() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
    }

    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    @Override
    public String getTipo() {
        return "Perecedero";
    }

    /**
     * Si quedan menos de 5 días para vencer, aplica descuento del 20% al valor.
     */
    @Override
    public double calcularValorTotal() {
        double valorBase = getCantidad() * getPrecio();
        if (diasParaVencer() <= 5 && !estaVencido()) {
            return valorBase * 0.80;
        }
        return valorBase;
    }

    @Override
    public String toString() {
        String estado = estaVencido() ? "¡VENCIDO!" : diasParaVencer() + " días";
        return super.toString() + String.format(" | Vence: %s (%s)", fechaVencimiento, estado);
    }
}