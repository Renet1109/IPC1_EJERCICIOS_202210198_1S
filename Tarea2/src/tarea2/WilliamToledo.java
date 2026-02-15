
package tarea2;
import java.util.Scanner;

public class WilliamToledo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double respuesta;

        System.out.println("Bienvenido a la calculadora");

        System.out.println("Ingresa el primer numero:");
        int n1 = sc.nextInt();

        System.out.println("Ingresa el segundo numero:");
        int n2 = sc.nextInt();

        sc.nextLine(); 

        System.out.println("Ingrese la operacin que desee (+, -, *, /):");
        String op = sc.nextLine();

        switch (op) {
            case "+":
                respuesta = n1 + n2;
                System.out.println("Su respuesta es: " + respuesta);
                break;

            case "-":
                respuesta = n1 - n2;
                System.out.println("Su respuesta es: " + respuesta);
                break;

            case "*":
                respuesta = n1 * n2;
                System.out.println("Su respuesta es: " + respuesta);
                break;

            case "/":
                if (n2 != 0) {
                    respuesta = (double) n1 / n2;
                    System.out.println("Su respuesta es: " + respuesta);
                }
                break;

            default:
                System.out.println("Operación no válida");
        }
    }
}