package udla.dcollaguazo.pooh.p.p1;

    public class ProductonoPerecedero extends Producto{
        private String material;

        public ProductonoPerecedero(String idProducto, String nombre, int cantidad, double costoUnitario, String material) {
            // Llama al constructor de la clase base
            super(idProducto, nombre, cantidad, costoUnitario);
            this.material = material;
        }
        public double calcularValorTotal() {
            return getCantidad() * getCostoUnitario();
        }

        public String obtenerdetalles() {
            return super.obtenerdetalles() + ", Material: " + material +
                    ", Valor Total: " + String.format("%.2f", calcularValorTotal());
        }
    }