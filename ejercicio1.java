import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EjercicioP01 {
    public static void main(String[] args) {
        Map<String, String> agenda = new HashMap<>();
        agenda.put("Carlos", "3001234567");
        agenda.put("Ana", "3159876543");
        agenda.put("Luisa", "3105551234");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el nombre del contacto a buscar: ");
        String nombre = scanner.nextLine().trim();

        String resultado = agenda.getOrDefault(nombre, "Contacto no encontrado");
        System.out.println("Resultado: " + resultado);
        scanner.close();
    }
}