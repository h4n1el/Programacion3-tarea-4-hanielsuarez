import java.util.Scanner;
import java.util.InputMismatchException;
public class Main
{
    public static void main(String[] args)
    {
        Scanner boton = new Scanner(System.in);
           
        try{
            System.out.println("ingresa tu edad: ");
            int numero = boton.nextInt();

            EdadServices.EdadValidaException(numero);
            Edad eda = new Edad(numero);

        } catch(EdadValidaException e)
        {
            System.out.println(e.getMessage());
        } catch( InputMismatchException e)
        {
            System.out.println("error, introduce un valor valido");

        } finally 
        {
            System.out.println("proceso finalizado");
        }
        

    }
}