package Clases;

import Interfaz.Clave;
import Interfaz.JSONSerializar;
import org.json.JSONObject;

import java.util.Objects;

public class Empleados implements JSONSerializar, Clave<Integer> {

    private int dni;
    private String nombre;
    private String puesto;
    private String turno;

    public Empleados(int dni, String nombre, String puesto, String turno) {
        this.dni = dni;
        this.nombre = nombre;
        this.puesto = puesto;
        this.turno = turno;
    }

    @Override
    public Integer getIdentificador() {
        return this.dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Empleados empleados)) return false;
        return Objects.equals(dni, empleados.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(dni);
    }

    @Override
    public String toString() {
        return "Empleados{" +
                "dni=" + dni +
                ", nombre='" + nombre + '\'' +
                ", puesto='" + puesto + '\'' +
                ", turno='" + turno + '\'' +
                '}';
    }

    public JSONObject toJSON(){
        JSONObject json = new JSONObject();
        json.put("dni", dni);
        json.put("nombre", nombre);
        json.put("puesto", puesto);
        json.put("turno", turno);
        return json;
    }

    public static Empleados fromJSON (JSONObject json)
    {
        int dni = json.getInt("dni");
        String nombre = json.getString("nombre");
        String puesto = json.getString("puesto");
        String turno = json.getString("turno");
        return new Empleados(dni, nombre, puesto, turno);
    }
}
