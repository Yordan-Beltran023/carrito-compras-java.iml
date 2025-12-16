import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    private static List<Producto> catalogo = new ArrayList<>();
    private static Carrito carrito = new Carrito();
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        catalogo = ArchivoCatalogo.cargar();
        carrito.cargarCarrito(catalogo);
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> mostrarCatalogo();
                case 3 -> agregarAlCarrito();
                case 4 -> carrito.mostrarCarrito();
                case 5 -> eliminarDelCarrito();
                case 6 -> mostrarTotal();
                case 7 -> guardarDatos();
                case 8 -> salir();
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 8);
    }
    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Crear producto en catálogo");
        System.out.println("2. Mostrar catálogo");
        System.out.println("3. Agregar producto al carrito");
        System.out.println("4. Mostrar carrito");
        System.out.println("5. Eliminar producto del carrito");
        System.out.println("6. Calcular total");
        System.out.println("7. Guardar catálogo y carrito");
        System.out.println("8. Salir");
    }
    private static void crearProducto() {
        int id = leerEntero("Ingrese ID del producto: ");
        for (Producto p : catalogo) {
            if (p.getId() == id) {
                System.out.println("Ya existe un producto con ese ID.");
                return;
            }
        }
        System.out.print("Ingrese nombre del producto: ");
        String nombre = sc.nextLine();
        double precio = leerDouble("Ingrese precio del producto: ");
        Producto nuevo = new Producto(id, nombre, precio);
        catalogo.add(nuevo);
        System.out.println("Producto agregado al catálogo.");
    }
    private static void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            System.out.println("El catálogo está vacío.");
        } else {
            System.out.println("\n=== Catálogo de Productos ===");
            for (Producto p : catalogo) {
                System.out.println(p);
            }
        }
    }
    private static void agregarAlCarrito() {
        int id = leerEntero("Ingrese ID del producto a agregar: ");
        Producto producto = buscarProducto(id);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }
        int cantidad = leerEntero("Ingrese cantidad: ");
        carrito.agregarProducto(producto, cantidad);
    }
    private static void eliminarDelCarrito() {
        int id = leerEntero("Ingrese ID del producto a eliminar: ");
        int cantidad = leerEntero("Ingrese cantidad a eliminar: ");
        carrito.eliminarProducto(id, cantidad);
    }
    private static void mostrarTotal() {
        System.out.println("Total de la compra: $" + carrito.calcularTotal());
    }
    private static void guardarDatos() {
        ArchivoCatalogo.guardar(catalogo);
        carrito.guardarCarrito();
    }
    private static void salir() {
        guardarDatos();
        System.out.println("Saliendo del sistema...");
    }
    // Utilidades
    private static Producto buscarProducto(int id) {
        for (Producto p : catalogo) {
            if (p.getId() == id) return p;
        }
        return null;
    }
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            sc.next();
            System.out.print(mensaje);
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.println("Debe ingresar un número válido.");
            sc.next();
            System.out.print(mensaje);
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }
}