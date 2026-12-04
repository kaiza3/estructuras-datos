import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    public static void main(String[] args) {
        int[] pendientes={1,6,7,4,1,5,6,4};
        System.out.println(parejasDePendientes(pendientes));
    }
    public static int parejasDePendientes(int[] pendientes){
        Map<Integer,Integer> mapa =new HashMap<>();

        for(int i=0;i<pendientes.length;i++){
            mapa.put(pendientes[i], mapa.getOrDefault(pendientes[i], 0)+1);
        }
        int parejas =0;
        for(Integer value:mapa.values()){
            parejas += value /2;

        }
        return parejas;
    }
}
