package Clases;

import Interfaz.Identificador;
import Interfaz.ToJSON;
import org.json.JSONObject;

import java.util.Objects;

public class Producto implements ToJSON, Identificador<Integer> {

    private int id;
    private String nombre;
    private int cantidad;
    private String categoria;

    public Producto(int id, String nombre, int cantidad, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public Integer getIdentificador()
    {
        return this.id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Producto producto)) return false;
        return id == producto.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", categoria='" + categoria + '\'' +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject obj = new JSONObject();
        obj.put("id", id);
        obj.put("nombre", nombre);
        obj.put("cantidad", cantidad);
        obj.put("categoria", categoria);
        return obj;
    }

    public static Producto fromJSON(JSONObject obj)
    {
        int id = obj.getInt("id");
        String nombre = obj.getString("nombre");
        int cantidad = obj.getInt("cantidad");
        String categoria = obj.getString("categoria");
        return new Producto(id, nombre, cantidad, categoria);
    }
}
