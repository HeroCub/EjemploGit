package Clases;

import Interfaz.Identificador;
import Interfaz.ToJSON;
import org.json.JSONObject;

public class Usuario implements ToJSON, Identificador<Integer> {

    private int id;
    private String nombre;
    private String email;
    private boolean premium;
    private Direccion direccion;
    private Metodo_Pago metodo_pago;

    public Usuario(int id, String nombre, String email, boolean premium, String calle, String ciudad, String codigo_postal, String tipo, String ultimos_digitos) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.premium = premium;
        this.direccion = new Direccion(calle, ciudad, codigo_postal);
        this.metodo_pago = new Metodo_Pago(tipo, ultimos_digitos);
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public Metodo_Pago getMetodo_pago() {
        return metodo_pago;
    }

    public void setMetodo_pago(Metodo_Pago metodo_pago) {
        this.metodo_pago = metodo_pago;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", premium=" + premium +
                ", direccion=" + direccion +
                ", metodo_pago=" + metodo_pago +
                '}';
    }

    public JSONObject toJSON()
    {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("nombre", nombre);
        json.put("email", email);
        json.put("premium", premium);
        json.put("direccion", direccion.toJSON());
        json.put("metodo_pago", metodo_pago.toJSON());
        return json;
    }

    public static Usuario fromJSON(JSONObject json)
    {
        int id = json.getInt("id");
        String nombre = json.getString("nombre");
        String email = json.getString("email");
         boolean premium = json.getBoolean("premium");
         JSONObject direccionJSON = json.getJSONObject("direccion");
         Direccion direccion = Direccion.fromJSON(direccionJSON);
         JSONObject metodo_pagoJSON = json.getJSONObject("metodo_pago");
         Metodo_Pago metodo_pago = Metodo_Pago.fromJSON(metodo_pagoJSON);
         return new Usuario(id, nombre, email, premium, direccion.getCalle(), direccion.getCiudad(), direccion.getCodigo_postal(),
                 metodo_pago.getTipo(), metodo_pago.getUltimos_digitos());
    }
}
