public class Varibles {
    public static void main(String[] args) {
        //****TIPO ENTERO ****//
        //variable tipo byt -128 a 127

        byte numero1=100;
        int numero8=456546+numero1;

        System.out.println("El tipo caracter ");

        //**DECLARACIÓN DE VARIABLE TIPO OBJETO -> String **//
        String nombre="Angeles Gallego";
        System.out.println("El nombre es: "+nombre );
        //** DECLARACION DE CONSTANTES****//
        numero1=100; //variable porque su valor puede cambiar en la ejecución del programa
        final double IVA=1.21;
        final byte MAYOR_EDAD=18;

        //*** CON LAS CONSTANTES SE PUEDE OPERAR ***//
        double precio=numero1*IVA;
        System.out.println("El precio es: "+precio + "€");







    }
}
