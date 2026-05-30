package Taller;

public class Caso3_Operacion {
    
    public int sumar(int a, int b) {
        return a + b;
    }

    public double sumar(double a, double b) {
        return a + b;
    }

    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Caso3_Operacion op = new Caso3_Operacion();
        
        System.out.println("--- Sobrecarga de Métodos ---");
        System.out.println("Suma de enteros (5+10): " + op.sumar(5, 10));
        System.out.println("Suma de doubles (5.5+2.5): " + op.sumar(5.5, 2.5));
        System.out.println("Suma de 3 enteros (1+2+3): " + op.sumar(1, 2, 3));
    }
}