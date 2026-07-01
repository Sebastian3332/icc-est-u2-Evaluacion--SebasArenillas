import models.Persona;
import controllers.PersonaController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class App {
    public static void main(String[] args) {
        List<Persona> datos = new ArrayList<>();

        String[] nombres = { "Juan", "juan", "Ana", "Carlos", "Beatriz", "Luis", "Maria", "Pedro", "Elena", "Diego",
                "Sofia", "Jorge", "Laura", "Andres", "Lucia" };
        String[] apellidos = { "Perez", "Gomez", "Ruiz", "Sosa", "Morales", "Torres", "Lopez", "Flores", "Martinez",
                "Silva" };

        int contador = 0;
        for (int i = 0; i < nombres.length; i++) {
            for (int j = 0; j < apellidos.length; j++) {
                if (contador >= 100)
                    break;

                String nombreCompleto = nombres[i] + " " + apellidos[j];
                int edad = 15 + (contador * 3) % 61;

                datos.add(new Persona(nombreCompleto, edad));
                contador++;
            }
            if (contador >= 100)
                break;
        }

        datos.add(new Persona("Juan Perez", 25));
        datos.add(new Persona("juan perez", 25));
        datos.add(new Persona("Ana Gomez", 35));
        datos.add(new Persona("Ana Silva", 35));

        PersonaController controller = new PersonaController();

        System.out.println("--- RESULTADO METODO A (Edad >= 25, Ordenado) ---");
        Set<Persona> filtrados = controller.filtrarYOrdenar(datos, 25);
        for (Persona p : filtrados) {
            System.out.println(p);
        }

        System.out.println("\n--- RESULTADO METODO B (Agrupado por Rango) ---");
        Map<String, List<String>> agrupados = controller.agruparPorRangoEdad(datos);
        for (Map.Entry<String, List<String>> entrada : agrupados.entrySet()) {
            System.out.println(entrada.getKey() + " (" + entrada.getValue().size() + "):");
            System.out.println(entrada.getValue());
            System.out.println();
        }
    }
}