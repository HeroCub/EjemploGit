package Clases;

import Interfaz.ToJSON;
import org.json.JSONObject;

public class Direccion implements ToJSON {

    private String calle;
    private String ciudad;
    private String codigo_postal;

    public Direccion(String calle, String ciudad, String codigo_postal) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigo_postal = codigo_postal;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigo_postal() {
        return codigo_postal;
    }

    public void setCodigo_postal(String codigo_postal) {
        this.codigo_postal = codigo_postal;
    }

    @Override
    public String toString() {
        return "DIreccion{" +
                "calle='" + calle + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", codigo_postal='" + codigo_postal + '\'' +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("calle", calle);
        json.put("ciudad", ciudad);
        json.put("codigo_postal", codigo_postal);
        return json;
    }

    public static Direccion fromJSON(JSONObject json)
    {
        String calle = json.getString("calle");
         String ciudad =  json.getString("ciudad");
         String codigo_postal =  json.getString("codigo_postal");
         return new Direccion(calle, ciudad, codigo_postal);
    }

}
