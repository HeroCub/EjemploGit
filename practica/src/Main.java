import Envolvente.Envolvente;
import JSONUtiles.JSONUtiles;
import org.json.JSONObject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Envolvente env = new Envolvente();

        env.deserealizar_usuario("JSONej3.txt");
        env.deserealizar_carrito("JSONej3.txt");

        //System.out.println(env.mostrarUsuarios());
        //System.out.println(env.mostrarCarritos());

        String str = JSONUtiles.downloadJSON("JSONej3.txt");
        JSONObject obj = new JSONObject(str);

        System.out.println(obj.toString(4));


        env.serializar_usuario("Ejemplo45.txt");
        env.serializar_carrito("Ejemplo45.txt");

        env.agregarUsuarioLista(540, "esteban", "esf4@gmail.com", true, "wallstrheet", "manga",
                "964", "Credito", "4674");

        env.serializar_carritoUs("Ejemplo55.txt");

    }
}