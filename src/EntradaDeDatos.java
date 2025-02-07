import java.util.Scanner;

public class EntradaDeDatos {
    public static void main(String[] args) {
        //La clase Scanner nos permite introducir datos en consola
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del usuario");
        String nombre = sc.nextLine(); //line
        System.out.println("El nombre del usuario es "+nombre);
        System.out.println("Indicar la edad del usuario");
        byte edad = sc.nextByte();
        System.out.println("La edad del usuario es "+edad);
        sc.nextLine();
        System.out.println("Ingrese la direccion del usuario");
        String direccion = sc.nextLine();
        System.out.println("La direccion del usuario es "+direccion);
        //Solicita el sueldo del usuario...
        System.out.println("Ingrese el sueldo del usuario");
        double sueldo = sc.nextDouble();
        System.out.println("El sueldo del usuario es "+sueldo);






        sc.close(); //se cierra la entrada de datos
    }
}
