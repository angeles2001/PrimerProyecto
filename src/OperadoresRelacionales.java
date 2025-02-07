import java.util.Scanner;

public class OperadoresRelacionales {
    public static void main(String[] args) {
        int a=5, b=10, c=15;
        boolean resultado;
        /*
        == a es igual a b
        != a es distinto a b
        < a es menor que b
        <= a es menor o igual que b
        > a es mayor que b
        >= a es mayor o igual que b
         */
        resultado = a==b;
        System.out.println("resultado=a==b -> "+resultado);
        resultado = a!=b;
        System.out.println("resultado=a!=b -> "+resultado);
        resultado = a<b;
        System.out.println("resultado=a<b -> "+resultado);
        resultado = a<=b;
        System.out.println("resultado=a<=b -> "+resultado);
        resultado = a>b;
        System.out.println("resultado=a>b -> "+resultado);
        resultado = a>=b;
        System.out.println("resultado=a>=b -> "+resultado);
        /*
        *Solicita por teclado la edad e indica si es mayor de edad con true o false*
        *
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Indica la edad: ");
        int edad = sc.nextInt();
        resultado = edad>=18;
        System.out.println("¿Es mayor de edad? -> "+resultado);











    }


}
