public class OperandosAritmeticos {
    public static void main(String[] args) {
        //declaramos 3 variables
        int numero1 =5,numero2=10,numero3=15,resultado;

        //Suma +
        resultado = numero1+numero2+numero3;
        System.out.println("El resultado de la suma : "+numero1+"+"+numero2+"+"+numero3+"="+resultado); //resultado=30

        //Resta -
        resultado=resultado-numero3; //reemplazamos el valor del resultado por la nueva operacion
        System.out.println("El resultado de la resta : 30-"+numero3+"="+resultado); //resultado=15

        //mutiplicacion *
        resultado=numero1*numero2;
        System.out.println("El resultado de la multiplicacion :"+numero1+"*"+numero2+"="+resultado);

        //Division
        double resultado2= (double) numero3 /2;
        System.out.println("El resultado de la division :"+numero3+"/2="+resultado2);

        //MOdulo %
        resultado=20619488%23;
        System.out.println("El modulo de nuestro dni %23="+resultado);

        //Operador de incremento numero1=numero1+1 -> numero1++ ó ++numero1;
        numero1++;
        System.out.println("Ahora numero1= "+numero1);
        //Operador de decremento numero1=numero1-1 -> numero1-- ó --numero1;
        --numero1;
        System.out.println("Ahora numero1= "+numero1);
        /*
        El comportamiento del incremento y decremento cuando es unicamente en la variable da igual que sea en el prefijo o posfijo pero cuando es una asignacion u operacion su comportamiento va a ser el siguiente:
        resultado=++a; ->incrementa a y luego se asigna a resultado
        resultado=a++ ->resultado acumula el valor de a y luego a es incrementada
         */
        int a=10;
        resultado=10;
        System.out.println("resultado="+resultado + " | a=" +a);//resultado=10 y a=10
        resultado=++a;
        System.out.println("resultado="+resultado + " | a=" +a);//resultado=11 y a=11
        resultado=a++;
        System.out.println("resultado="+resultado + " | a=" +a);//resultado=11 y a=12

        //si b=5 y c=0, realiza la siguiente operacion
        int incrementa,b=5, c=0;
        incrementa=b++;
        System.out.println(incrementa);
        System.out.println(b);











    }





}
