package Taller;

public class Caso2_Persona {

    private String nombre;
    private int edad;

    // Constructor
    public Caso2_Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad);
    }

    public static void main(String[] args) {
        System.out.println("--- Creación de Objetos Persona ---");
        Caso2_Persona p1 = new Caso2_Persona("Carlos Ruiz", 21);
        Caso2_Persona p2 = new Caso2_Persona("Ana Gómez", 19);

        p1.mostrarDatos();
        p2.mostrarDatos();
    }
}