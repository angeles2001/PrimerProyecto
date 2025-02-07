import java.util.Scanner;
public class ifcd53A4 {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar si está lloviendo
        System.out.print("¿Está lloviendo? (true/false): ");
        boolean lluvia = scanner.nextBoolean();

        // Solicitar si ha terminado las tareas
        System.out.print("¿Has terminado las tareas? (true/false): ");
        boolean tarea = scanner.nextBoolean();

        // Solicitar si necesita ir a la biblioteca
        System.out.print("¿Necesitas ir a la biblioteca? (true/false): ");
        boolean biblioteca = scanner.nextBoolean();

        // Usar operadores lógicos para determinar si se puede salir
        boolean resultado = (!lluvia && tarea) || biblioteca;

        // Mostrar el resultado
        System.out.println("¿Puedes salir a la calle? " + resultado);


    }
}

