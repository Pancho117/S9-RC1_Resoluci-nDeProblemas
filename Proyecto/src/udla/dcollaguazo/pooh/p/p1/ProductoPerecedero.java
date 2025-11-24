package udla.dcollaguazo.pooh.p.p1;

import java.time.LocalDate;

public class ProductoPerecedero extends Producto {
    private LocalDate fechaCaducidad;
    private double tasaDescuento;

    public ProductoPerecedero(String idProducto, String nombre, int cantidad, double costoUnitario,
                              LocalDate fechaCaducidad, double tasaDescuento) {
        // Llama al constructor de la clase base
        super(idProducto, nombre, cantidad, costoUnitario);
        this.fechaCaducidad = fechaCaducidad;
        this.tasaDescuento = tasaDescuento;
    }



    public double calcularValorTotal() {
        if (fechaCaducidad.isBefore(LocalDate.now().plusDays(7))) {
            System.out.print(" (¡Descuento por caducidad cercana!)");
            return getCantidad() * getCostoUnitario() * (1 - tasaDescuento);
        }
        return getCantidad() * getCostoUnitario();
    }


    public String obtenerdetalles() {
        return super.obtenerdetalles() + ", Fecha Caducidad: " + fechaCaducidad +
                ", Valor Total: " + String.format("%.2f", calcularValorTotal());
    }
}