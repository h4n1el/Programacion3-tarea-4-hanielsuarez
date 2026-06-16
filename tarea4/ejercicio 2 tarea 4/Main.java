public class Main
{
    public static void main(String[] args)
    {
        MiHilo hilo = new MiHilo("haniel");
        MiHilo hilo2 = new MiHilo("andy");
        MiHilo hilo3 = new MiHilo("delcio");

        
        hilo.start();// arranca el hilo en segundo plano
        hilo2.start();
        hilo3.start();
        
        System.out.println("=== Estado inicial de los Corredores ===");
        System.out.println("Estado de haniel "+ hilo.getState());
        System.out.println("Estado de andy " + hilo2.getState());
        System.out.println("Estado de delcio "+ hilo3.getState());

        try{
           hilo.join();// el metodo join se para y espera a que termine el recorrido del corredor
           hilo2.join();
           hilo3.join();
        }catch(InterruptedException e)
        {
          e.printStackTrace();
        } finally {
            //aqui muestro el estado de los corredores luego de terminar el run
        System.out.println("=== Estado final de los Corredores ===");
        System.out.println("Estado de haniel "+ hilo.getState());
        System.out.println("Estado de andy " + hilo2.getState());
        System.out.println("Estado de delcio "+ hilo3.getState()); 
        }
        
        


    }
}