package Taller;

public class Caso4_Contador {

    static int contador = 0;

    public Caso4_Contador() {
        contador++;
    }

    public static void main(String[] args) {
        System.out.println("--- Creando Objetos ---");
        Caso4_Contador obj1 = new Caso4_Contador();
        Caso4_Contador obj2 = new Caso4_Contador();
        Caso4_Contador obj3 = new Caso4_Contador();
        Caso4_Contador obj4 = new Caso4_Contador();

        /*COMENTARIO PARA SEGUNDO COMMIT*/
        System.out.println("Total de objetos creados: " + Caso4_Contador.contador);
    }
}
