package Clases;

import Interfaz.Identificador;
import Interfaz.ToJSON;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Carrito implements ToJSON, Identificador<Integer> {

    private static int contador = 1;
    private int id;
    private ArrayList<Producto> productos;
    private float total;
    private String fecha_compra;
    private boolean entregado;

    public Carrito(float total, String fecha_compra, boolean entregado) {
        this.productos = new ArrayList<>();
        this.total = total;
        this.fecha_compra = fecha_compra;
        this.entregado = entregado;
    }

    public Integer getIdentificador() {
        return this.id;
    }

    public boolean agregarProducto(int id, String nombre, int cantidad, String categoria)
    {
        return productos.add(new Producto(id, nombre, cantidad, categoria));
    }

    public void setProductos(ArrayList<Producto> productos)
    {
        this.productos = productos;
    }

    public Producto buscarProducto(int id)
    {
        for (int i = 0; i < productos.size(); i++) {
            if(productos.get(i).getId() == id)
            {
                return productos.get(i);
            }
        }
        return null;
    }

    public String mostrarTodoProductos()
    {
        String contenido = "";
        for (int i = 0; i < productos.size(); i++) {
            contenido += productos.get(i).toString();
        }
        return contenido;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public String getFecha_compra() {
        return fecha_compra;
    }

    public void setFecha_compra(String fecha_compra) {
        this.fecha_compra = fecha_compra;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public void setEntregado(boolean entregado) {
        this.entregado = entregado;
    }

    @Override
    public String toString() {
        return "Carrito{" +
                "productos=" + mostrarTodoProductos() +
                ", total=" + total +
                ", fecha_compra='" + fecha_compra + '\'' +
                ", entregado=" + entregado +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject obj = new JSONObject();
        JSONArray objarray = new JSONArray();
        for (int i = 0; i < productos.size(); i++)
        {
            JSONObject pos = productos.get(i).toJSON();
            objarray.put(pos);
        }
        obj.put("productos", objarray);

        return obj;
    }

    public static Carrito fromJSON(JSONObject obj)
    {
         float total = obj.getFloat("total");
         String fecha_compra  = obj.getString("fecha_compra");
         boolean entregado  = obj.getBoolean("entregado");
        Carrito c = new Carrito(total, fecha_compra, entregado);

        JSONArray objArray = obj.getJSONArray("productos");
        ArrayList<Producto> productos = new ArrayList<>();
        for(int i = 0; i < objArray.length(); i++)
        {
            JSONObject pos = objArray.getJSONObject(i);
            Producto p = Producto.fromJSON(pos);
            productos.add(p);
        }
        c.setProductos(productos);
        return c;
    }
}
