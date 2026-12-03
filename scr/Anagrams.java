import java.io.*;
import java.util.*;

public class Anagrams {
    public static void main(String[] args) throws IOException {
        System.out.println(anagrams(5));
    }
    public static String anagrams(int minGroupSize) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/spanish-dict.txt"));
        String anagrama;
        String palabra;
        String res="";
        Map<String, ArrayList<String>> anagramas = new HashMap<>();
        reader.readLine();
        while ((palabra = reader.readLine())!=null) {
            anagrama = alphabetizer(palabra);
            ArrayList<String> l = anagramas.getOrDefault(anagrama, new ArrayList<>());
            l.add(palabra);
            anagramas.put(anagrama, l);
        }
        reader.close();
        for (List<String> l : anagramas.values()) {
            if(l.size() >= minGroupSize){
                res += l.size() +  ": " + l.toString() + "\n";
            }
        }
        return res;
    }
    private static String alphabetizer(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }
}
