import java.util.LinkedHashMap;
import java.util.Map;

public class Botin {

    public static void main(String[] args) {
        int[] billetes = {10, 20, 50, 200, 500};
        Map<Integer, String> resultado = repartir(2, billetes);
        System.out.println(resultado); // {0=10 50 500, 1=20 200}
    }

    public static Map<Integer, String> repartir(int participantes, int[] billetes) {
        Map<Integer, String> reparto = new LinkedHashMap<>();

        if (participantes <= 0 || billetes == null) {
            return reparto;
        }

        for (int i = 0; i < participantes; i++) {
            reparto.put(i, "");
        }

        for (int i = 0; i < billetes.length; i++) {
            int turno = i % participantes;
            String actual = reparto.get(turno);
            reparto.put(turno, actual.isEmpty() ? String.valueOf(billetes[i]) : actual + " " + billetes[i]);
        }

        return reparto;
    }

}