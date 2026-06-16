public class Main
{
    public static void main(String[] args)
    {
        //aqui hice 3 instancias de la misma clase para hacer 3 hilos
        MiHilo hilo = new MiHilo("Archivo 1");
        MiHilo hilo2 = new MiHilo("Archivo 2");
        MiHilo hilo3 = new MiHilo("Archivo 3");
        
        hilo.start();// el metodo start crea un hilo y lo ejecuta
        hilo2.start();
        hilo3.start();
    }

}