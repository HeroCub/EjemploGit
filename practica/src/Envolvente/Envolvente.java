package Envolvente;

import Clases.Carrito;
import Clases.Usuario;
import Generico.Generico;
import org.json.JSONArray;
import org.json.JSONObject;
import JSONUtiles.JSONUtiles;

import java.util.ArrayList;
import java.util.Iterator;

public class Envolvente {

    private Generico<Usuario, Integer> usuarios;
    private Generico<Carrito, Integer> carritos;
    private Usuario listaUsuarios;

    public Envolvente() {
        usuarios = new Generico<Usuario, Integer>();
        carritos = new Generico<Carrito, Integer>();
    }

    public boolean deserealizar_usuario(String archivo)
    {
        String contenido = JSONUtiles.downloadJSON(archivo);
        JSONObject obj = new JSONObject(contenido);
        JSONObject usuario = obj.getJSONObject("usuario");
        return usuarios.agregar(Usuario.fromJSON(usuario));
    }

    public boolean deserealizar_carrito(String archivo)
    {
        String contenido = JSONUtiles.downloadJSON(archivo);
        JSONObject obj = new JSONObject(contenido);
        JSONObject carrito = obj.getJSONObject("carrito");
        return carritos.agregar(Carrito.fromJSON(carrito));
    }

    public void serializar_usuario(String archivo)
    {
        JSONArray array_personas = new JSONArray();
        Iterator<Usuario> it = usuarios.iterator();
        while (it.hasNext()) {
            Usuario recorrido = it.next();
            array_personas.put(recorrido.toJSON());
        }
        JSONUtiles.uploadJSON(array_personas, archivo);
    }

    public void serializar_carrito(String archivo)
    {
        JSONArray array_carritos = new JSONArray();
        Iterator<Carrito> it = carritos.iterator();
        while (it.hasNext()) {
            Carrito recorrido = it.next();
            array_carritos.put(recorrido.toJSON());
        }
        JSONUtiles.uploadJSON(array_carritos, archivo);
    }

    public void serializar_carritoUs(String archivo)
    {
        JSONObject obj = listaUsuarios.toJSON();
        JSONUtiles.uploadJSON(obj, archivo);
    }

    public boolean agregarUsuario(int id, String nombre, String email, boolean premium, String calle, String ciudad, String codigo_postal, String tipo, String ultimos_digitos)
    {
        return usuarios.agregar(new Usuario(id, nombre, email, premium, calle, ciudad, codigo_postal, tipo, ultimos_digitos));
    }

    public void agregarUsuarioLista(int id, String nombre, String email, boolean premium, String calle, String ciudad, String codigo_postal, String tipo, String ultimos_digitos)
    {
        listaUsuarios = new Usuario(id, nombre, email, premium, calle, ciudad, codigo_postal, tipo, ultimos_digitos);
    }

    public boolean agregarCarrito(float total, String fecha_compra, boolean entregado)
    {
        return carritos.agregar(new Carrito(total, fecha_compra, entregado));
    }

    public boolean agregarProducto(int id_objeto ,int id, String nombre, int cantidad, String categoria)
    {
        Carrito c = carritos.buscarObjeto(id_objeto);
        if(c != null)
        {
            return c.agregarProducto(id_objeto, nombre, cantidad, categoria);
        }
        return false;
    }

    public String mostrarUsuarios()
    {
        return usuarios.mostrarTodo();
    }

    public String mostrarCarritos()
    {
        return carritos.mostrarTodo();
    }

}
