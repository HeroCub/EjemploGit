package Clases;

import Interfaz.JSONSerializar;
import org.json.JSONObject;

public class Cargas implements JSONSerializar {

    private static int contador = 1;
    private int id;
    private int id_surtidor;
    private int dni_empleado;
    private Cliente cliente;
    private float lts_cargo;
    private float total_ventas;

    public Cargas(int dni_empleado, int id_surtidor, String patente, String dni_conductor, float lts_cargo) {
        id = contador++;
        this.dni_empleado = dni_empleado;
        this.id_surtidor = id_surtidor;
        this.cliente = new Cliente(patente, dni_conductor);
        this.lts_cargo = lts_cargo;
    }

    public Cliente getCargas()
    {
        return this.cliente;
    }

    public void setCargas(String patente, String dni_conductor)
    {
        this.cliente = new Cliente(patente, dni_conductor);
    }

    public int getId() {
        return id;
    }

    public int getDni_empleado() {
        return dni_empleado;
    }

    public void setDni_empleado(int dni_empleado) {
        this.dni_empleado = dni_empleado;
    }

    public int getId_surtidor() {
        return id_surtidor;
    }

    public void setId_surtidor(int id_surtidor) {
        this.id_surtidor = id_surtidor;
    }

    public float getLts_cargo() {
        return lts_cargo;
    }

    public void setLts_cargo(float total) {
        this.lts_cargo = total;
    }

    public float getTotal_ventas() {
        return total_ventas;
    }

    public void setTotal_ventas(float precioTotal) {
        this.total_ventas = precioTotal;
    }

    @Override
    public String toString() {
        return "Cargas{" +
                "id=" + id +
                ", id_surtidor=" + id_surtidor +
                ", dni_empleado='" + dni_empleado + '\'' +
                ", cliente=" + cliente.toString() +
                ", lts_cargo=" + lts_cargo +
                ", total_ventas=" + total_ventas +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("dni_empleado", dni_empleado);
        json.put("id_surtidor", id_surtidor);
        json.put("cliente", cliente.toJSON());
        json.put("lts_cargo", lts_cargo);
        json.put("total_ventas", total_ventas);
        return json;
    }

    public static Cargas fromJSON(JSONObject json)
    {
        //No hace falta el id, porque lo hace automatico (Y si no esta el conjunto de arreglos la id vuelve a 0, tranqui)
        int dni_empleado = json.getInt("dni_empleado");
        int id_surtidor = json.getInt("id_surtidor");
        Cliente cliente = Cliente.fromJSON(json.getJSONObject("cliente"));
        float lts_cargo = json.getFloat("lts_cargo");
        float total_ventas = json.getFloat("total_ventas");
        Cargas c = new Cargas(dni_empleado, id_surtidor, cliente.getPatente(), cliente.getDni_conductor(), lts_cargo);
        c.setTotal_ventas(total_ventas);
        return c;
    }
}
