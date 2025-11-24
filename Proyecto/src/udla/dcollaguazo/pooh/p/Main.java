import udla.dcollaguazo.pooh.p.p1.ProductoPerecedero;
import udla.dcollaguazo.pooh.p.p.Inventario;
import udla.dcollaguazo.pooh.p.p1.Producto;
import udla.dcollaguazo.pooh.p.p1.ProductonoPerecedero;

import java.time.LocalDate;

private static Scanner scanner = new Scanner(System.in);
private static Inventario miInventario = new Inventario(10000.00); // Presupuesto inicial

public static void main(String[] args) {
    int opcion;

    System.out.println("--- GESTIÓN DE INVENTARIO V1.0 ---");
    System.out.printf("Presupuesto Máximo Inicial: %.2f\n", miInventario.presupuestoMaximo);

    do {
        mostrarMenu();
        if (scanner.hasNextInt()) {
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    ingresarProductoNoPerecedero();
                    break;
                case 2:
                    ingresarProductoPerecedero();
                    break;
                case 3:
                    realizarPedidoMenu();
                    break;
                case 4:
                    miInventario.generarInforme();
                    break;
                case 5:
                    System.out.println("\n Saliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n Opción no válida. Inténtelo de nuevo.");
            }
        } else {
            System.out.println("\n Entrada no válida. Por favor, ingrese un número.");
            scanner.nextLine();
            opcion = 0;
        }

    } while (opcion != 5);

    scanner.close();
}

private static void mostrarMenu() {
    System.out.println("\n===========================================");
    System.out.println("        MENÚ DE GESTIÓN DE INVENTARIO");
    System.out.println("===========================================");
    System.out.println("1.  Ingresar Nuevo Producto NO Perecedero");
    System.out.println("2.  Ingresar Nuevo Producto Perecedero");
    System.out.println("3.  Realizar Pedido / Reabastecimiento");
    System.out.println("4.  Generar Informe de Inventario");
    System.out.println("5.  Salir");
    System.out.print(">>> Ingrese su opción: ");
}


private static void ingresarProductoNoPerecedero() {
    System.out.println("\n--- Ingreso de Producto NO Perecedero ---");
    System.out.print("ID del Producto: ");
    String id = scanner.nextLine();
    System.out.print("Nombre: ");
    String nombre = scanner.nextLine();

    int cantidad = leerEntero("Cantidad inicial: ");
    double costo = leerDoble("Costo unitario: ");

    System.out.print("Material (ej: Plástico, Acero): ");
    String material = scanner.nextLine();

    Producto nuevoProd = new ProductonoPerecedero(id, nombre, cantidad, costo, material);
    miInventario.agregarProducto(nuevoProd);
}

// Método para ingresar Producto Perecedero
private static void ingresarProductoPerecedero() {
    System.out.println("\n--- Ingreso de Producto Perecedero ---");
    System.out.print("ID del Producto: ");
    String id = scanner.nextLine();
    System.out.print("Nombre: ");
    String nombre = scanner.nextLine();

    int cantidad = leerEntero("Cantidad inicial: ");
    double costo = leerDoble("Costo unitario: ");

    System.out.print("Fecha de Caducidad (YYYY-MM-DD): ");
    String fechaStr = scanner.nextLine();
    LocalDate fechaCaducidad = LocalDate.now();
    try {
        fechaCaducidad = LocalDate.parse(fechaStr);
    } catch (Exception e) {
        System.out.println(" Formato de fecha inválido. Usando la fecha de hoy.");
    }

    double descuento = leerDoble("Tasa de Descuento (ej: 0.10 para 10%): ");

    Producto nuevoProd = new ProductoPerecedero(id, nombre, cantidad, costo, fechaCaducidad, descuento);
    miInventario.agregarProducto(nuevoProd);
}


private static void realizarPedidoMenu() {
    System.out.println("\n--- Realizar Pedido (Reabastecimiento) ---");
    System.out.print("ID del Producto a reabastecer: ");
    String id = scanner.nextLine();

    int cantidad = leerEntero("Cantidad del pedido: ");
    double costoTotal = leerDoble("Costo TOTAL del pedido: ");

    miInventario.realizarPedido(id, cantidad, costoTotal);
}

private static double leerDoble(String s) {
    return 0;
}

// Helper para leer un número entero con manejo de errores
private static int leerEntero(String mensaje) {
    int valor = 0;
    boolean valido = false;
    while (!valido) {
        System.out.print(mensaje);
        if (scanner.hasNextInt()) {
            valor = scanner.nextInt();
            valido = true;
        } else {
            System.out.println(" Entrada inválida. Ingrese un número entero.");
        }
        scanner.nextLine();
    }
    return valor;
}


