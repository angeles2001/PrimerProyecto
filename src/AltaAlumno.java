import java.util.Scanner;

public class AltaAlumno {
    public static void main(String[] args) {
        //Declarar el Scanner
        Scanner sc = new Scanner(System.in);
        //Solicitar el nombre del alumno
        System.out.println("Ingrese un Nombre: ");
        //Declarar la variable en donde guardamos el nombre y se lee el dato con el Scanner
        String nombre = sc.nextLine();
        System.out.println("Ingrese un apellido: ");
        //Declarar la variable en donde guardamos el nombre y se lee el dato con el Scanner
        String apellido = sc.nextLine();
        System.out.println("Ingrese una dirrecion: ");
        //Declarar la variable en donde guardamos el nombre y se lee el dato con el Scanner
        String direccion = sc.nextLine();
        System.out.println("Ingrese fecha de nacimiento: ");
        //Declarar la variable en donde guardamos el nombre y se lee el dato con el Scanner
        String fechaNacimiento = sc.nextLine();
        //Mostrar todos los datos leidos
        System.out.println("**Datos del alumno**"+
                "\n\tNombre: "+nombre+" "+apellido
                +"\n\tDireccion: "+direccion
                +"\n\tFecha de nacimiento: "+fechaNacimiento);









    }





}
