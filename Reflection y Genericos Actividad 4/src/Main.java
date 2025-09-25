import java.util.ArrayList;
import java.util.List;

public class Main {
    

    public static <T> void imprimirLista(List<T> lista) {
        System.out.println("Elementos de la lista:");
        for (T elemento : lista) {
            System.out.println("- " + elemento);
        }
        System.out.println("Total de elementos: " + lista.size());
        System.out.println();
    }
    
    public static void main(String[] args) {

        // Crear lista de enteros
        List<Integer> listaEnteros = new ArrayList<>();
        listaEnteros.add(10);
        listaEnteros.add(25);
        listaEnteros.add(30);
        listaEnteros.add(45);
        
        System.out.println("1- Lista de enteros:");
        imprimirLista(listaEnteros);
        
        // Crear lista de cadenas
        List<String> listaCadenas = new ArrayList<>();
        listaCadenas.add("Hola");
        listaCadenas.add("Spiderman");
        listaCadenas.add("Goku");
        listaCadenas.add("Genéricos");
        
        System.out.println("2- Lista de cadenas:");
        imprimirLista(listaCadenas);
        
        // Crear lista de números decimales para demostrar flexibilidad
        List<Double> listaDecimales = new ArrayList<>();
        listaDecimales.add(3.14);
        listaDecimales.add(2.71);
        listaDecimales.add(1.41);
        
        System.out.println("3- Lista de números decimales:");
        imprimirLista(listaDecimales);
    }
}