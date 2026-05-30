package Taller;

import java.util.ArrayList;
import java.util.Scanner;

public class Caso5_ListaEstudiantes {
    public static void main(String[] args) {
        ArrayList<String> estudiantes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("--- Registro de Estudiantes ---");
        System.out.println("Escribe 'salir' para terminar.");

        while (true) {
            System.out.print("Ingrese nombre del estudiante: ");
            input = sc.nextLine();

            if (input.equalsIgnoreCase("salir")) {
                break;
            }

            try {
                if (input.trim().isEmpty()) {
                    throw new Exception("El nombre no puede estar en blanco.");
                }
                if (input.matches(".*\\d.*")) {
                    throw new Exception("El nombre no debe contener números.");
                }
                estudiantes.add(input);
            } catch (Exception e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        }

        System.out.println("\n--- Lista Final de Estudiantes ---");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println((i + 1) + ". " + estudiantes.get(i));
        }
        
        /*COMENTARIO PARA SEGUNDO COMMIT*/
        sc.close();
    }
}
