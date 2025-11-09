package Generico;

import Excepciones.elementoDuplicadoEx;
import Interfaz.Clave;

import java.util.ArrayList;
import java.util.Iterator;

public class Generico<T extends Clave<N>, N> {
    //Decimos que el tipo de clase T extiende de Clave<N> para que pueda definir el tipo de Objeto que se va a usar para
    // las llaves, y la otra N para poder usarlo en el Generico.

    private ArrayList<T> objetos;

    public Generico() {
        this.objetos = new ArrayList<>();
    }

    public void guardar(T obj)
    {
        objetos.add(obj);
    }

    public String verInfo(N clave)
    {
        for (int i = 0; i < objetos.size(); i++) {
            T obj = objetos.get(i);
            if(obj.getIdentificador().equals(clave)) //Tanto String como Integer USAN equals
            {
                return obj.toString();
            }
        }
        /*
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T obj = it.next();
            if(obj.getIdentificador().equals(clave)) //Tanto String como Integer USAN equals
            {
                return obj.toString();
            }
        }*/
        return null;
    }

    public boolean eliminar(N clave)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T obj = it.next();
            if(obj.getIdentificador().equals(clave)) //Tanto String como Integer USAN equals
            {
                return objetos.remove(obj);
                /*Para mas seguridad:
                it.remove();
                return true;
                Porque si hacemos objetos.remove(obj) para eliminar mas de uno, tirara excepcion*/

            }
        }
        return false;
    }

    public ArrayList<T> getLista()
    {
        return objetos;
    }

    public T obtenerPorClave(N clave)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T obj = it.next();
            if(obj.getIdentificador().equals(clave))
            {
                return obj;
            }
        }
        return null;
    }

    public boolean verificarExistencia(N clave)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T obj = it.next();
            if(obj.getIdentificador().equals(clave))
            {
                return true;
            }
        }
        return false;
    }

    public boolean buscarClave(N clave)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T obj = it.next();
            if(obj.getIdentificador().equals(clave))
            {
                return true;
            }
        }
        return false;
    }

}
