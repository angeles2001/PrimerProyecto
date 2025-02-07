import java.util.Scanner;

public class AreaCircunferencia {

    public static void main(String[] args) {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Pedir al usuario que ingrese el radio de la circunferencia
        System.out.print("Introduce el radio de la circunferencia: ");
        double radio = scanner.nextDouble();  // Leer el valor del radio (puede ser decimal)

        // Valor de PI
        double pi = Math.PI;

        // Calcular la longitud de la circunferencia: L = 2 * PI * radio
        double longitud = 2 * pi * radio;

        // Calcular el área de la circunferencia: A = PI * radio^2
        double area = pi * Math.pow(radio, 2);

        // Mostrar los resultados
        System.out.println("La longitud de la circunferencia es: " + longitud);
        System.out.println("El área de la circunferencia es: " + area);


    }
}

























