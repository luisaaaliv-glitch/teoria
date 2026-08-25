import java.util.*;

public class EjercicioP02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una cadena de texto: ");
        String texto = scanner.nextLine().toLowerCase();

        Map<Character, Integer> frecuencias = new HashMap<>();

        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
            }
        }


        List<Map.Entry<Character, Integer>> lista = new ArrayList<>(frecuencias.entrySet());
        lista.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        System.out.println("\nFrecuencia de letras (ordenadas de mayor a menor):");
        for (Map.Entry<Character, Integer> entrada : lista) {
            System.out.println("Letra '" + entrada.getKey() + "': " + entrada.getValue() + " veces");
        }
        scanner.close();
    }
}