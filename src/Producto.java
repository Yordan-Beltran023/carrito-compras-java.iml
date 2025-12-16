import java.io.Serializable;
public class Producto implements Serializable {
    private int id;
    private String nombre;
    private double precio;
    // Constructor
    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    // Getters
    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }
    // Devuelve texto amigable
    @Override
    public String toString() {
        return id + " - " + nombre + " ($" + precio + ")";
    }
    // Para guardar en archivo
    public String formatoArchivo() {
        return id + "," + nombre + "," + precio;
    }
    // Crea producto desde una línea de texto
    public static Producto desdeLinea(String linea) {
        String[] partes = linea.split(",");
        int id = Integer.parseInt(partes[0]);
        String nombre = partes[1];
        double precio = Double.parseDouble(partes[2]);
        return new Producto(id, nombre, precio);
    }
}
