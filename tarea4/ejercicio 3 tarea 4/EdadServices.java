public class EdadServices
{
    public static void EdadValidaException(int edad) throws EdadValidaException
    {
        if(edad < 18 )
        {
            throw new EdadValidaException("debes ser mayor de edad");
        }
    }
}