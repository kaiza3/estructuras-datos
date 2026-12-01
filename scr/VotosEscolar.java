import java.util.*;

public class VotosEscolar {
    public static void main(String[] args) {
       List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        System.out.println(recuento(votos));
    }
    public static String recuento (List<String> votos) {
        String normalizado;
        String ganador="";
        int maxVotos=0;
        Map<String, Integer> recuentos = new HashMap<>();
        for (String voto : votos) {
            normalizado = voto.trim().toLowerCase();
            recuentos.put(normalizado, recuentos.getOrDefault(normalizado, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : recuentos.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
            if (entry.getValue() > maxVotos) {
                maxVotos = entry.getValue();
                ganador= entry.getKey().substring(0,1).toUpperCase() + entry.getKey().substring(1);
            }
        }
        return ganador;
    }

}
