import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.zip.DeflaterOutputStream;

public class Altura {
    static List<Double> alturas = new ArrayList<>();
    static double media;
    public static void main(String[] args) {
        int numAlu= numeroAlumnos();
        leerAltura(numAlu);
        media= calcularMedia();
       mostrarResultados();


    }
    public static int numeroAlumnos(){
        System.out.println("Introduce la cantidad de alumnos: ");
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }
    public static void leerAltura(int cuantas){
        System.out.println("Introduce la altura de los alumnos: ");
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < cuantas; i++){
            alturas.add(sc.nextDouble());
        }
    }
    public static double calcularMedia (){
        double suma = 0;
        for(Double d: alturas){
            suma += d;
        }
        return suma / alturas.size();
    }
    public static int calcularAlumnosAlturaSuperior(){
        int contador = 0;
        for(double d: alturas){
            if(d >= media){
                contador++;
            }
        }
        return contador;
    }
    public static int calcularAlumnosAlturaInferior(){
        int contador = 0;
        for(double d: alturas){
            if(d < media){
                contador++;
            }
        }
        return contador;
    }
    public static void mostrarResultados(){
        System.out.println("Alumnos alturas: " + alturas);
        System.out.println("Alumnos media: " + media);
        System.out.println("mas altos que media: " + calcularAlumnosAlturaSuperior());
        System.out.println("menos altos que media: " + calcularAlumnosAlturaInferior());
    }
}
