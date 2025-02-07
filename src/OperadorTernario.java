import java.util.Scanner;

public class OperadorTernario {
    public static void main(String[] args) {
        /**
         * Si tienes entre 1 y 18 años -> Entadra al cin es =4.50
         * Si eres mayor de 18 -> Entrada es 6€
         * Solicita la edad e indica el valor de la entrada
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la edad -> ");
        int edad = sc.nextInt();
        double valorEntrada=edad<=18?4.50:6;
        System.out.println("Debe pagar : "+valorEntrada);
        /*
        Solicita el valor de un número e indica si es par con un mensaje o es impar
        numero%2==0"el numero es par":"el numero es impar;
         */
        System.out.println("Ingrese un numero -> ");
        int numero = sc.nextInt();
        String msn=numero%2==0?"el numero es par":"el numero es impar";
        System.out.println(msn);












    }



}
