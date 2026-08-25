import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EjercicioP03 {
    public static void main(String[] args) {
        Map<String, Double> productos = new HashMap<>();
        productos.put("Manzana", 1500.0);
        productos.put("Leche", 4200.0);
        productos.put("Pan", 2000.0);

        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== GESTIÓN DE PRODUCTOS ===");
            System.out.println("1. Agregar producto\n2. Consultar precio\n3. Actualizar precio\n4. Eliminar producto\n5. Salir");
            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Nombre: ");
                    String np = scanner.nextLine().trim();
                    System.out.print("Precio: ");
                    double pp = Double.parseDouble(scanner.nextLine());
                    productos.put(np, pp);
                    System.out.println("Producto agregado.");
                    break;
                case "2":
                    System.out.print("Nombre a consultar: ");
                    String nc = scanner.nextLine().trim();
                    if (productos.containsKey(nc)) {
                        System.out.println("Precio: $" + productos.get(nc));
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case "3":
                    System.out.print("Nombre a actualizar: ");
                    String na = scanner.nextLine().trim();
                    if (productos.containsKey(na)) {
                        System.out.print("Nuevo precio: ");
                        double npp = Double.parseDouble(scanner.nextLine());
                        productos.put(na, npp);
                        System.out.println("Precio actualizado.");
                    } else {
                        System.out.println("Producto no existe.");
                    }
                    break;
                case "4":
                    System.out.print("Nombre a eliminar: ");
                    String ne = scanner.nextLine().trim();
                    if (productos.remove(ne) != null) {
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println("Producto no existe.");
                    }
                    break;
                case "5":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }
}