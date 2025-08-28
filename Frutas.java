import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class Frutas {
    public static void main(String[] args) {


        HashMap<String, Integer> frutas = new HashMap<String, Integer>();


        frutas.put("Manzana", 5);
        frutas.put("Naranja", 2);
        frutas.put("Frutilla", 8);
        frutas.put("Kiwi", 3);
        frutas.put("Pera", 7);

        System.out.println("cantidad de Naranjas compradas: " + frutas.get("Naranja"));

        Set<String> clavesFrutas = frutas.keySet();
        List<String> listaFrutas = new ArrayList<>(clavesFrutas);

        for (int i = 0; i < listaFrutas.size(); i++) {
            System.out.println(listaFrutas.get(i) + ": " + frutas.get(listaFrutas.get(i)));
        }
    }
}