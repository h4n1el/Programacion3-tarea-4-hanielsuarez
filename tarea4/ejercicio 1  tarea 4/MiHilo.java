public class MiHilo extends Thread
{
    private String archivo;

    public MiHilo(String Archivo)
    {
        this.archivo = Archivo;
    }

    @Override
    public void run()
    {
        System.out.println("descargando " + archivo);
        for(int i = 0; i <= 100; i += 10)// este es el bucle en el cual se actualizara de 10 en 10 hasra llegar a 100 simulando una descarga
        {
            try{
                Thread.sleep(1000);// el metodo sleep hace que el hilo tarde en ejecutarse 10 segundos 
                System.out.println(archivo + " " + i + "%");// mientras eso sucede se va imprimiendo este mesaje que actualiza el porcentaje de descarga de los archivos 

            }catch(Exception e)
            {
                e.printStackTrace();// esto le pide a java que imprima la hoja de ruta de este error
            }
        }
        System.out.println(archivo + " completado"); // este mesaje se muestra cuando se termina el buche que simula la descarga
    }
   
}