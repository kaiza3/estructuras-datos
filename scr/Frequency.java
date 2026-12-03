import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> frecuencias = new LinkedHashMap<>();

        System.out.println("Introduce palabras (línea en blanco para terminar):");

        while (true) {
            String linea = sc.nextLine();
            if (linea.trim().isEmpty()) {
                break;
            }
            String[] palabras = linea.trim().split("\\s+");

            for (String palabra : palabras) {
                frecuencias.put(palabra, frecuencias.getOrDefault(palabra, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entrada : frecuencias.entrySet()) {
            System.out.println(entrada.getKey() + " - " + entrada.getValue());
        }

        sc.close();
    }
}