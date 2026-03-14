public class CalculadoraCompras {
    
    // Método para calcular el total de una compra
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }
    
    // Método principal
    public static void main(String[] args) {
        // Declarar variables
        double precioProducto = 10.50;
        int cantidadProductos = 3;
        
        // Llamar al método calcularTotal
        double resultado = calcularTotal(precioProducto, cantidadProductos);
        
        // Mostrar el resultado en consola
        System.out.println("=== Calculadora de Compras ===");
        System.out.println("Precio por unidad: $" + precioProducto);
        System.out.println("Cantidad: " + cantidadProductos);
        System.out.println("Total de la compra: $" + resultado);
    }
}