import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Telefonos {
    public static void main(String[] args) {
        Map<String, String> numtel = new HashMap<>();
        numtel.put("Marco", "645978432");
        numtel.put("Paco", "654423123");
        numtel.put("Marlon", "678422543");


        Scanner sc = new Scanner(System.in);
        System.out.println("introduzca el nombre del contacto: ");
        String contacto = sc.nextLine();
        System.out.println(numtel.getOrDefault(contacto, "no existe"));
    }
}
