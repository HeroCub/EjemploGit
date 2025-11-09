package Generico;

import Interfaz.Identificador;

import java.util.ArrayList;
import java.util.Iterator;

public class Generico <T extends Identificador<R>, R>{

    public ArrayList<T> objetos;

    public Generico() {
        objetos = new ArrayList<>();
    }

    public boolean agregar(T objeto)
    {
        return objetos.add(objeto);
    }

    public String mostrarTodo()
    {
        String contenido = "";
        for(T objeto : objetos)
        {
            contenido += objeto.toString();
        }
        return contenido;
    }

    public String verInfo(R id)
    {
        String encontrado = "";
        for (T Objeto : objetos) {
            if(Objeto.getIdentificador().equals(id))
            {
                return encontrado += Objeto.toString();
            }
        }
        return null;
    }

    public boolean eliminar(R id)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T recorrido = it.next();
            if(recorrido.getIdentificador().equals(id))
            {
                return objetos.remove(recorrido);
            }
        }
        return false;
    }

    public T buscarObjeto(int id)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T recorrido = it.next();
            if(recorrido.getIdentificador().equals(id))
            {
                return recorrido;
            }
        }
        return null;
    }

    public boolean verificarExistencia(int id)
    {
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T recorrido = it.next();
            if(recorrido.getIdentificador().equals(id))
            {
                return true;
            }
        }
        return false;
    }

    public int maximo()
    {
        int cant = 0;
        Iterator<T> it = objetos.iterator();
        while(it.hasNext())
        {
            T recorrido = it.next();
            if(recorrido != null)
            {
                cant++;
            }
        }
        return cant;
    }

    public Iterator<T> iterator()
    {
        ArrayList<T> obj = new ArrayList<>();
        obj.addAll(objetos);
        return obj.iterator();
    }

}
