public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException("El precio debe ser mayor a cero");
        }

        this.nombre = nombre;
        this.precio = precio;
    }
}