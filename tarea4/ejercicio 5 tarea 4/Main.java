import java.io.File;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class Main
{
    public static void main(String[] args)
    {
        Scanner boton = new Scanner(System.in);
        int op;
        do{


            System.out.println("=== Menu de Archivo ===");
            System.out.println("1. Agregar Activida");
            System.out.println("2. Mostrar Actividad");
            System.out.println("3. Salir");

            System.out.println("elige una opcion: ");
            op = boton.nextInt();


            switch(op)
            {
                case 1:
                    AgregarActividad();
                    break;
                case 2:
                    MostrarActividad();
                    break; 
                case 3:
                    System.out.println("salir..");
                    break;
                default:
                    System.out.println("se acabo");
                    break;           
            }

        }while(op != 3);

    }
    public static void AgregarActividad()
    {
        try{
        Scanner boton = new Scanner(System.in);
        FileWriter fw = new FileWriter("Lista de Actividades.txt", true);
        BufferedWriter bw = new BufferedWriter(fw);

        System.out.println("ingresa una actividad: ");
        String actividad = boton.nextLine();

        bw.write(actividad);
        bw.newLine();
        bw.close();


    }catch(Exception e)
    {
        System.out.println("ha ocurrido un error");
    }
    
  }
  public static void MostrarActividad()
    {
        try{
        Scanner boton = new Scanner(System.in);
        FileReader fr = new FileReader("Lista de actividades.txt");
        BufferedReader br = new BufferedReader(fr);

        String l;

        while((l=br.readLine()) != null)// esto guarda todas la lineas
        {
            System.out.println(l);
        }
        br.close();
        }catch(FileNotFoundException e)
        {
            System.out.println("erro: no se ha encontrado un archivo");
        }catch(Exception n)
        {
            
        }
    }
}
