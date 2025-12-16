import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class ArchivoCatalogo {
    public static void guardar(List<Producto> productos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("catalogo.txt"))) {
            for (Producto p : productos) {
                bw.write(p.formatoArchivo());
                bw.newLine();
            }
            System.out.println("Catálogo guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar el catálogo: " + e.getMessage());
        }
    }
    public static List<Producto> cargar() {
        List<Producto> productos = new ArrayList<>();
        File archivo = new File("catalogo.txt");
        if (!archivo.exists()) return productos;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                productos.add(Producto.desdeLinea(linea));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar el catálogo: " + e.getMessage());
        }
        return productos;
    }
}