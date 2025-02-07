import java.util.Scanner;

public class OperadoresLogicos {
    public static void main(String[] args) {

        //Operador Lógico and -> &&
        Scanner sc = new Scanner(System.in);
        System.out.println("Edad: ");
        int edad = sc.nextInt();
        System.out.println("Entrada [true] o [false]->");
        boolean entradaFase = sc.nextBoolean();
        boolean resultado = edad>=18 && entradaFase==true; //==true es redundante
        System.out.println("¿Puedes entrar al concierto? "+resultado);

        //Operador Lógico or -> ||
        resultado = edad>=18 || entradaFase;
        System.out.println("Si tienes 18 años o tienes entradas, ¿puedes entrar?-> "+resultado);

        //Operador Lógico not -> !variable a negar
        resultado=!entradaFase;
        System.out.println("Tienes entradas? -> "+resultado);



























    }



}
