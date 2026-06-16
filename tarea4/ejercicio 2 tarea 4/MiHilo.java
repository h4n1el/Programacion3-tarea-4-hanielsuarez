import java.util.Random;
public class MiHilo extends Thread
{
    private String nombre;
    private  static boolean ganador = false; // esta variable pertenece a la clase no a un corredor individual

    public MiHilo(String Nombre)
    {
        this.nombre = Nombre;
    }

    @Override
    public void run()
    {
        System.out.println("el corredor " + nombre + " ha iniciado la carrera");
        
       

        for(int i = 0; i <= 100; i += 10)
        {
            try{
               
                Thread.sleep(2000);
                System.out.println("El corredor " + nombre + " ha avanzado " + i + " metros");
            }catch(InterruptedException e)// esta exception es para cuando se quiera interrumpir el hilo de forma brusca
            {
                e.printStackTrace();// este muestra la ruta de el error que ha sido capturado
            }
        }
        System.out.println("el corredor " + nombre + " ha llegado a la meta");
        
        //aqui hice una condicion en la que si no hay ganador, como es verdadero el primero en terminar entra al if.
        // y se cumple que el ganador es true por lo tanto ese ganador se imprime
        if(!ganador)
        {
            ganador = true;
            System.out.println("el ganador es "+ nombre);
        }
    }
}