package Clases;

import Interfaz.JSONSerializar;
import org.json.JSONObject;

public class Cliente implements JSONSerializar {

    private String patente;
    private String dni_conductor;

    public Cliente(String patente, String dni_conductor) {
        this.patente = patente;
        this.dni_conductor = dni_conductor;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getDni_conductor() {
        return dni_conductor;
    }

    public void setDni_conductor(String dni_conductor) {
        this.dni_conductor = dni_conductor;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "patente='" + patente + '\'' +
                ", dni_conductor='" + dni_conductor + '\'' +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject obj = new JSONObject();
        obj.put("patente", patente);
        obj.put("dni_conductor", dni_conductor);
        return obj;
    }

    public static Cliente fromJSON(JSONObject obj)
    {
        String patente = obj.getString("patente");
        String dni_conductor = obj.getString("dni_conductor");
        return new Cliente(patente, dni_conductor);
    }
}
