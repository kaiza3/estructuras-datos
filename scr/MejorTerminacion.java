import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MejorTerminacion {

    public static void main(String[] args) {
        String[] ejemplo = {"58975", "25894", "52985", "98598"};
        System.out.println(contarTerminaciones(ejemplo));
    }

    public static Map<Character, Integer> contarTerminaciones(String[] boletos) {
        Map<Character, Integer> frecuencias = new LinkedHashMap<>();
        if (boletos==null){
            return frecuencias;
        }
        for (String boleto : boletos) {
          char ultima = boleto.charAt(boleto.length() - 1);
          frecuencias.put(ultima, frecuencias.getOrDefault(ultima, 0 )+1);
        }

        return frecuencias;
    }

}
