import java.util.Scanner;

public class Actividad {
    public static void main(String[] args) {
        //Crear el objeto Scanner para leer las notas del usuario
        Scanner sc = new Scanner(System.in);

        //Pedir la primera nota
        System.out.println("Ingrese la primera nota: ");
        int nota1=sc.nextInt();
        //Leer la primera nota

        //Pedir la segunda nota
        System.out.println("Ingrese la segunda nota: ");
        int nota2=sc.nextInt();
        //Leer la segunda nota

        //Calcular la media
        double media = (double) (nota1+nota2)/2.0;
        //Usamos 2.0 para que la división sea de tipo double

        //Mostrar el resultado
        System.out.println("La media es: "+media);







    }



}
