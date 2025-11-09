import Clases.Empleados;
import Clases.Surtidores;
import Envolvente.Gestor;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    /*2do Parcial Programación 2

    Una estación de servicio nos encomendó un sistema para el manejo de su empresa.

    En la tarea encontrarán un archivo adjunto con la información de sus surtidores y sus empleados.

    El sistema debería deserializar la información del archivo al comenzar la ejecución.

    Crear una clase genérica para guardar por un lado los surtidores y utilizarla también para guardar los empleados. Debe tener métodos para agregar, verInfo en base a un numero, si existe en base a un numero, etc….

    Por otro lado, el sistema requiere llevar un registro de las cargas que se realicen en la estación. Cada carga tendrá el id de el surtidor, el dni del empleado, el cliente, cuantos lts cargo y cuál fue el total de la venta.

    Del cliente guardaremos la patente del vehículo y el dni del conductor.

    El sistema debe permitir:
    Agregar un empleado al staff (no permitir dni duplicado, lanza elementoDuplicadoEx).(Solo en sistema, no es necesario actualizar el archivo dado)
    Cargar litros de combustible al surtidor.(Solo en sistema, no es necesario actualizar el archivo dado, pero suma un extra si lo hace)
    Agregar una nueva carga (debe validar que el id del surtidor y el dni existan en el sistema, caso contrario lanza accionImposibleEx con un mensaje de datos inválidos)(validar que el surtidor tenga suficiente combustible y restar los litros cargados del surtidor, si no hay suficiente lanzar accionImposibleEx con mensaje de combustible insuficiente). (No es necesario actualizar la información del archivo dado).
    Obtener recaudación total.
    Guardar la información de las cargas registradas en la última ejecución en un  nuevo archivo con formato JSON.(un archivo distinto al que recibieron en la consigna).*/

    Gestor g = new Gestor();
    ArrayList<Empleados> empleados = new ArrayList<>();
    ArrayList<Surtidores> surtidores = new ArrayList<>();

    JSONObject json = g.deserealizar("surtidores_y_empleados");

    JSONArray empleadosJSON = json.getJSONArray("empleados");
    JSONArray surtidoresJSON = json.getJSONArray("surtidores");

    for(int i = 0; i < empleadosJSON.length(); i++){
        JSONObject empleadoJSON = empleadosJSON.getJSONObject(i);
        Empleados empleado = Empleados.fromJSON(empleadoJSON);
        empleados.add(empleado);
    }

    for(int i = 0; i < surtidoresJSON.length(); i++)
    {
        JSONObject surtidorJSON = surtidoresJSON.getJSONObject(i);
        Surtidores surtidor = Surtidores.fromJSON(surtidorJSON);
        surtidores.add(surtidor);
    }

    for(Empleados em : empleados){
        System.out.println(em.toString());
    }
    for(Surtidores sur : surtidores){
        System.out.println(sur.toString());
    }

        System.out.println("Mensaje para comprobar que se hizo un segundo commit.");

    }
}