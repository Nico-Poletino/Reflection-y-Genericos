import java.util.ArrayList;
import java.util.List;

class Caja<T> {
    private T contenido;

    public Caja() {
        this.contenido = null;
    }

    public Caja(T contenido) {
        this.contenido = contenido;
    }

    public void guardar(T contenido) {
        this.contenido = contenido;
    }

    public T obtener() {
        return this.contenido;
    }
    
    public boolean estaVacia() {
        return this.contenido == null;
    }

    public void vaciar() {
        this.contenido = null;
    }
    
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Caja vacía";
        }
        return "Caja contiene: " + contenido.toString();
    }
}

public class Main {
    
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void demostrarColeccionesSinGenericos() {
        System.out.println("Sin Génericos (No tipo seguro)");
        List listaSinGenericos = new ArrayList(); // Lista sin genéricos
        listaSinGenericos.add("Texto");
        listaSinGenericos.add(123); // Se puede agregar cualquier tipo
        listaSinGenericos.add(45.67);
        
        System.out.println("Lista sin genéricos: " + listaSinGenericos);
        
        // Necesitamos casting y puede fallar en tiempo de ejecución
        try {
            String texto = (String) listaSinGenericos.get(0); // Casting necesario
            System.out.println("Primer elemento (con casting): " + texto);
            
            // Esto compilará pero fallará en tiempo de ejecución
            String numero = (String) listaSinGenericos.get(1); // Error Integer no es String
            System.out.println("Segundo elemento: " + numero);
        } catch (ClassCastException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        System.out.println();
    }
    
    public static void main(String[] args) {

        System.out.println("1- Demostración com Caja<String>:");
        Caja<String> cajaTexto = new Caja<>();
        System.out.println("Caja creada: " + cajaTexto);
        
        System.out.println("Después de guardar texto: " + cajaTexto);
        System.out.println("Contenido obtenido: " + cajaTexto.obtener());
        System.out.println("¿Está vacía? " + cajaTexto.estaVacia());
        System.out.println();
        
        System.out.println("2- Demostración Caja<Integer>:");
        Caja<Integer> cajaNumero = new Caja<>(42);
        System.out.println("Caja creada con constructor: " + cajaNumero);
        
        cajaNumero.guardar(100);
        System.out.println("Después de guardar número: " + cajaNumero);
        System.out.println("Contenido obtenido: " + cajaNumero.obtener());
        System.out.println();
        
        System.out.println("3- Demostración con diferentes tipos:");
        Caja<Double> cajaDecimal = new Caja<>();
        cajaDecimal.guardar(3.14159);
        System.out.println("Caja<Double>: " + cajaDecimal);
        
        Caja<Boolean> cajaBooleano = new Caja<>();
        cajaBooleano.guardar(true);
        System.out.println("Caja<Boolean>: " + cajaBooleano);
        System.out.println();
        
        System.out.println("4- Comparación con colecciones sin genéricos:");
        System.out.println("Con Génericos (Tipo seguro)");
        List<String> listaConGenericos = new ArrayList<String>();
        listaConGenericos.add("Elemento 1");
        listaConGenericos.add("Elemento 2");
        // listaConGenericos.add(123); // ¡ERROR DE COMPILACIÓN! No se puede agregar Integer a List<String>
        
        System.out.println("Lista con genéricos: " + listaConGenericos);
        String primerElemento = listaConGenericos.get(0); // No necesita casting
        System.out.println("Primer elemento (sin casting): " + primerElemento);
        System.out.println();
        
        // Llamada al método que demuestra colecciones sin genéricos
        demostrarColeccionesSinGenericos();

    }
}