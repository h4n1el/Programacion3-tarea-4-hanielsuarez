import java.util.Scanner;
import java.util.InputMismatchException;
public class Main
{
    public static void main(String[] args)
    {
        Calculadora();
        

    }
    //hice la calculadora en un metodo de la clase principal (Main)
    public static void Calculadora()
    {
        Scanner boton = new Scanner(System.in);
        double result = 0;

        try{
            System.out.println("ingresa el primer numero: ");
            double numero1 = boton.nextDouble();//aqui pido al usuario que ingrese el primer numero

            while(true)// en este while use la variable boleana que esta inicializada verdadero para que se repita la ejecucion de la calculadora 
            {
                //aqui tengo los operadores para cada calculo
                System.out.println("selecciona un operador (+, - , *, /) o =");
                char op = boton.next().charAt(0);// el charAt lo utilizo para leer solo un caracter ya que scanner no cuenta con esa funcion

                if(op == '=') //este igual es para terminar la repeticion del bucle y no hacer mas calculos
                {
                    break;
                }
                System.out.println("ingresa el segundo numero: ");
                double numero2 = boton.nextDouble();// aqui pido el segundo numero

                switch(op)
                {
                    //estos son los calculos de los numeros solicitados a partir de los operadores 
                    case '+': result = numero1 + numero2; break;
                    case '-': result = numero1 - numero2; break;
                    case '*': result = numero1 * numero2; break;
                    case '/':
                        try
                        {
                            //aqui hice un condicion en la que si el numerador es 0 mi lance la exception de que no se puede dividir entre 0
                            if(numero2 == 0){
                            throw  new ArithmeticException("no se puede dividir entre 0");
                            }
                           result = numero1 / numero2; y aqui esta la divicion que se ejecuta si no se cumple la condicion anterior
                        }catch(ArithmeticException e)
                        {
                            System.out.println(e.getMessage());//con el getMessage() mostramos el mensaje atrapado por la exception

                        }
                        break;
                        
                }
                System.out.println("el resultado es: " + result);

            }
        }catch(InputMismatchException e)// esta es la exception que evita entrar una cadena de texto en variables que solo admiten valores numericos 
        {
            System.out.println("error: formato invalido");
        } finally
        {
            System.out.println("proceso finalizado");
        }
    }
}