import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class Carrito {
    private List<ItemCarrito> items;
    public Carrito() {
        items = new ArrayList<>();
    }
    public void agregarProducto(Producto producto, int cantidad) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getId() == producto.getId()) {
                item.aumentarCantidad(cantidad);
                System.out.println("Cantidad agregada al producto existente.");
                return;
            }
        }
        items.add(new ItemCarrito(producto, cantidad));
        System.out.println("Producto agregado al carrito.");
    }
    public void mostrarCarrito() {
        if (items.isEmpty()) {
            System.out.println("El carrito está vacío.");
        } else {
            System.out.println("\n=== Carrito de Compras ===");
            for (ItemCarrito item : items) {
                System.out.println(item);
            }
        }
    }
    public void eliminarProducto(int id, int cantidad) {
        for (int i = 0; i < items.size(); i++) {
            ItemCarrito item = items.get(i);
            if (item.getProducto().getId() == id) {
                item.disminuirCantidad(cantidad);
                if (item.getCantidad() == 0) {
                    items.remove(i);
                    System.out.println("Producto eliminado del carrito.");
                } else {
                    System.out.println("Cantidad reducida correctamente.");
                }
                return;
            }
        }
        System.out.println("Producto no encontrado en el carrito.");
    }
    public double calcularTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.getSubtotal();
        }
        return total;
    }
    public void guardarCarrito() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("carrito.txt"))) {
            for (ItemCarrito item : items) {
                bw.write(item.getProducto().getId() + "," + item.getCantidad());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el carrito: " + e.getMessage());
        }
    }
    public void cargarCarrito(List<Producto> catalogo) {
        File archivo = new File("carrito.txt");
        if (!archivo.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                int id = Integer.parseInt(partes[0]);
                int cantidad = Integer.parseInt(partes[1]);
                for (Producto p : catalogo) {
                    if (p.getId() == id) {
                        items.add(new ItemCarrito(p, cantidad));
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el carrito: " + e.getMessage());
        }
    }
}