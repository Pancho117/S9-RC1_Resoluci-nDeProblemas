package udla.dcollaguazo.pooh.p.p;

import udla.dcollaguazo.pooh.p.p1.Producto;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> listaProductos;
    public double presupuestoMaximo;

    public Inventario(double presupuestoMaximo) {
        this.listaProductos = new ArrayList<>();
        this.presupuestoMaximo = presupuestoMaximo;
    }

    public Producto buscarProducto(String idProducto) {
        for (Producto p : listaProductos) {
            if (p.getIdProducto().equals(idProducto)) {
                return p;
            }
        }
        return null;
    }

    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
        System.out.println(" Producto '" + producto.getNombre() + "' agregado con éxito.");
    }

    public void realizarPedido(String idProducto, int cantidadPedida, double costoPedido) {
        if (costoPedido > presupuestoMaximo) {
            System.out.println(" ERROR: El costo del pedido (" + String.format("%.2f", costoPedido) +
                    ") excede el presupuesto máximo de " + String.format("%.2f", presupuestoMaximo));
            return;
        }

        Producto producto = buscarProducto(idProducto);
        if (producto != null) {
            producto.setCantidad(producto.getCantidad() + cantidadPedida);
            presupuestoMaximo -= costoPedido;
            System.out.println(" Reabastecimiento de " + cantidadPedida + " unidades de " + producto.getNombre() +
                    " realizado. Stock actualizado: " + producto.getCantidad());
        } else {
            System.out.println(" ERROR: Producto con ID " + idProducto + " no encontrado.");
        }
    }

    public void generarInforme() {
        double valorTotalInventario = 0;
        System.out.println("\n--- INFORME DE INVENTARIO ---");
        if (listaProductos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        }
        for (Producto p : listaProductos) {
            System.out.println(p.obtenerdetalles());
            valorTotalInventario += p.calcularValorTotal();
        }
        System.out.println("-----------------------------");
        System.out.println("Valor Total del Inventario: " + String.format("%.2f", valorTotalInventario));
        System.out.println("Presupuesto Restante para Compras: " + String.format("%.2f", presupuestoMaximo));
        System.out.println("-----------------------------\n");
    }
}