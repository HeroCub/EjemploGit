package Clases;

import Interfaz.JSONSerializar;
import org.json.JSONObject;

public class Combustible implements JSONSerializar {

    private String nombre;
    private float precioLitro;

    public Combustible(String nombre, float precioLitro) {
        this.nombre = nombre;
        this.precioLitro = precioLitro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecioLitro() {
        return precioLitro;
    }

    public void setPrecioLitro(float precioLitro) {
        this.precioLitro = precioLitro;
    }

    @Override
    public String toString() {
        return "Combustible{" +
                "nombre='" + nombre + '\'' +
                ", precioLitro=" + precioLitro +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("nombre", nombre);
        json.put("precioLitro", precioLitro);
        return json;
    }

    public static Combustible fromJSON(JSONObject json)
    {
        String nombre = json.getString("nombre");
        float precioLitro = json.getFloat("precioLitro");
        return new Combustible(nombre, precioLitro);
    }
}
