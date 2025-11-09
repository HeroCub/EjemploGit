package Clases;

import Interfaz.ToJSON;
import org.json.JSONObject;

public class Metodo_Pago implements ToJSON {

    private String tipo;
    private String ultimos_digitos;

    public Metodo_Pago(String tipo, String ultimos_digitos) {
        this.tipo = tipo;
        this.ultimos_digitos = ultimos_digitos;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUltimos_digitos() {
        return ultimos_digitos;
    }

    public void setUltimos_digitos(String ultimos_digitos) {
        this.ultimos_digitos = ultimos_digitos;
    }

    @Override
    public String toString() {
        return "Metodo_Pago{" +
                "tipo='" + tipo + '\'' +
                ", ultimos_digitos='" + ultimos_digitos + '\'' +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("tipo", tipo);
        json.put("ultimos_digitos", ultimos_digitos);
        return json;
    }

    public static Metodo_Pago fromJSON(JSONObject json)
    {
        String tipo = json.getString("tipo");
         String ultimos_digitos = json.getString("ultimos_digitos");
        return new Metodo_Pago(tipo, ultimos_digitos);
    }
}
