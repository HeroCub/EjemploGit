package Envolvente;

import Clases.Cargas;
import Clases.Empleados;
import Clases.Surtidores;
import Excepciones.accionImposibleEx;
import Excepciones.elementoDuplicadoEx;
import Generico.Generico;
import HerramientaJSON.JSONUtiles;
import Interfaz.JSONSerializar;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Gestor {

    Generico<Empleados, Integer> empleados;
    Generico<Surtidores, Integer> surtidores;
    Map<Integer, Cargas> cargas;

    public Gestor() {
        empleados = new Generico<Empleados, Integer>();
        surtidores = new Generico<Surtidores, Integer>();
        cargas = new HashMap<Integer, Cargas>();
    }

    public void agregarEmpleados(int dni, String nombre, String puesto, String turno) throws elementoDuplicadoEx
    {
        if(empleados.verificarExistencia(dni) != true)
        {
            throw new elementoDuplicadoEx("Identificador ya existente, no se permite duplicados");
        }
        empleados.verificarExistencia(dni);
        empleados.guardar(new Empleados(dni,nombre,puesto,turno));
    }

    public void cargarLitros(Integer id, int litrosCargar)
    {
        if(surtidores.buscarClave(id) == true)
        {
            Surtidores aux = surtidores.obtenerPorClave(id);
            aux.setLitrosDisponibles(aux.getLitrosDisponibles() + litrosCargar); //PREGUNTAR
        }
    }

    public void agregarCarga(int dni_empleado, int id_surtidor, String patente, String dni_conductor, float lts_cargo) throws accionImposibleEx
    {
        Cargas aux = new Cargas(dni_empleado, id_surtidor, patente, dni_conductor, lts_cargo);

        if(empleados.buscarClave(dni_empleado) != true)
        {
            throw new accionImposibleEx("Este Empleado no existe o no se encuentra en la Carga");
        }

        if(surtidores.buscarClave(id_surtidor) != true)
        {
            throw new accionImposibleEx("Este Surtidor no existe o no se encuentra en la Carga");
        }

        Surtidores sur = surtidores.obtenerPorClave(id_surtidor);
        if(sur.getLitrosDisponibles() < lts_cargo)
        {
            throw new accionImposibleEx("El surtidor no tiene Litros Disponibles");
        }

        sur.setLitrosDisponibles(sur.getLitrosDisponibles() - lts_cargo);
        aux.setTotal_ventas(lts_cargo * sur.getCombustible().getPrecioLitro());

        cargas.put(aux.getId(), aux);
    }

    public float TotalVentasCarga()
    {
        float total = 0;
        for(Cargas carga : cargas.values())
        {
            total += carga.getTotal_ventas();
        }
        return total;
    }

    public void serializarCargas(JSONObject json, String archivo)
    {
        JSONUtiles.uploadJSON(json, archivo);
    }

    public void serializarCargas(JSONArray json, String archivo)
    {
        JSONUtiles.uploadJSON(json, archivo);
    }

    public JSONObject deserealizar(String archive)
    {
        String contenido = JSONUtiles.downloadJSON(archive);
        JSONObject ContenidoJSON = new JSONObject(contenido);
        return ContenidoJSON;
    }


}
