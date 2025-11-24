package udla.dcollaguazo.pooh.p.p1;

import java.time.LocalDate; // Importa LocalDate aunque no se use directamente aquí, es una buena práctica

public  class Producto {
    // Encapsulamiento: Atributos privados
    private String idProducto;
    private String nombre;
    private int cantidad;
    private double costoUnitario;
    private String Producto;
    // Constructor
    public Producto(String idProducto, String nombre, int cantidad, double costoUnitario) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
    }

    // Getters
    public String getIdProducto() { return idProducto; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getCostoUnitario() { return costoUnitario; }

    // Setter para modificar la cantidad (reabastecimiento/venta)
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }


    public double calcularValorTotal() {
        return 0;
    }



    public String toString() {
        return "ID: " + idProducto + ", Nombre: " + nombre + ", Cantidad: " + cantidad +
                ", Costo Unitario: " + String.format("%.2f", costoUnitario);
    }

    public String obtenerdetalles() {
        return "ID: " + idProducto + ", Nombre: " + nombre + ", Cantidad: " + cantidad +
                ", Costo Unitario: " + String.format("%.2f", costoUnitario);
    }
    }


