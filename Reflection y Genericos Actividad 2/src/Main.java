import java.lang.reflect.*;

public class Main {
    public static void main(String[] args) {
        try {
            Class<?> personaClass = Class.forName("Persona");
            
            System.out.println();
            
            System.out.println("1- Constructores de la clase persona:");
            Constructor<?>[] constructores = personaClass.getConstructors();
            for (int i = 0; i < constructores.length; i++) {
                System.out.println("Constructor " + (i + 1) + ": " + constructores[i]);
            }
            System.out.println();
            
            System.out.println("2- Instanciando objeto usando reflection:");
            Object persona = constructores[1].newInstance("Juan Pérez", 25);
            System.out.println("Objeto creado: " + persona);
            System.out.println();
            
            System.out.println("3- Modificando valor de nombre en tiempo de ejecución:");
            Field nombreField = personaClass.getDeclaredField("nombre");
            nombreField.setAccessible(true);
            System.out.println("Nombre original: " + nombreField.get(persona));
            nombreField.set(persona, "María García");
            System.out.println("Nombre modificado: " + nombreField.get(persona));
            System.out.println();
            
            System.out.println("4- Invocando método para mostrar información:");
            Method mostrarInfoMethod = personaClass.getMethod("mostrarInformacion");
            String informacion = (String) mostrarInfoMethod.invoke(persona);
            System.out.println("Información de la persona: " + informacion);
            System.out.println();
            
            System.out.println("5- Modificando ecapsulamiendo de saludar() a private:");
            Method saludarMethod = personaClass.getMethod("Saludar");
            System.out.println("Modificadores originales de Saludar(): " + Modifier.toString(saludarMethod.getModifiers()));
            System.out.println();
            
            System.out.println("Demostración de acceso a métodos privados:");
            System.out.println("Invocando método Saludar() (público): " + saludarMethod.invoke(persona));
            
        } catch (Exception e) {
            System.err.println("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();
        }
    }
}