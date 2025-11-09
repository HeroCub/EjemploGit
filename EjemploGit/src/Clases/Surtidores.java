package Clases;

import Interfaz.Clave;
import Interfaz.JSONSerializar;
import org.json.JSONObject;

import java.util.Objects;

public class Surtidores implements JSONSerializar, Clave<Integer> {

    private static int contador = 1;
    private int id;
    private Combustible combustible;
    private float litrosDisponibles;

    public Surtidores(Combustible combustible, float litrosDisponibles) {
        id = contador++;
        this.combustible = combustible;
        this.litrosDisponibles = litrosDisponibles;
    }

    @Override
    public Integer getIdentificador() {
        return this.id;
    }

    public Combustible getCombustible() {
        return combustible;
    }

    public void setCombustible(Combustible combustible) {
        this.combustible = combustible;
    }

    public float getLitrosDisponibles() {
        return litrosDisponibles;
    }

    public void setLitrosDisponibles(float litrosDisponibles) {
        this.litrosDisponibles = litrosDisponibles;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Surtidores that)) return false;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Surtidores{" +
                "id=" + id +
                ", combustible=" + combustible +
                ", litrosDisponibles=" + litrosDisponibles +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("combustible", combustible.toJSON());
        json.put("litrosDisponibles", litrosDisponibles);
        return json;
    }

    public static Surtidores fromJSON(JSONObject json)
    {
        //No hace falta el id, porque lo hace automatico (Y si no esta el conjunto de arreglos la id vuelve a 0, tranqui)
        Combustible combustible = Combustible.fromJSON(json.getJSONObject("combustible"));
        float litrosDisponibles = json.getFloat("litrosDisponibles");
        return new Surtidores(combustible, litrosDisponibles);
    }
}
