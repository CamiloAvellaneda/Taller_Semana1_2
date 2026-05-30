package Taller;

import java.util.Scanner;

public class Caso1_Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Calculadora Básica ---");
        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();
        
        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();
        
        System.out.print("Elija la operación (+, -, *, /): ");
        char operacion = sc.next().charAt(0);
        
        double resultado = calcular(num1, num2, operacion);
        System.out.println("El resultado es: " + resultado);
        
        sc.close();
    }

    public static double calcular(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': 
                if (b != 0) return a / b;
                else {
                    System.out.println("Error de Sintaxis: División por cero.");
                    return 0;
                }
            default:
                System.out.println("Operación no válida.");
                return 0;
        }
    }
}
