package controllers;

import models.Persona;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class PersonaController {

    public Set<Persona> filtrarYOrdenar(List<Persona> personas, int edadMinima) {
        if (personas == null) {
            return new TreeSet<>();
        }

        Comparator<Persona> comparadorCustom = new Comparator<Persona>() {
            @Override
            public int compare(Persona p1, Persona p2) {

                int compEdad = Integer.compare(p2.getEdad(), p1.getEdad());
                if (compEdad != 0) {
                    return compEdad;
                }

                return p1.getNombre().compareToIgnoreCase(p2.getNombre());
            }
        };

        Set<Persona> resultado = new TreeSet<>(comparadorCustom);

        for (Persona p : personas) {
            if (p != null && p.getEdad() >= edadMinima) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    public Map<String, List<String>> agruparPorRangoEdad(List<Persona> personas) {

        Map<String, List<String>> mapaAgrupado = new TreeMap<>();

        mapaAgrupado.put("ADULTO", new ArrayList<>());
        mapaAgrupado.put("JOVEN", new ArrayList<>());
        mapaAgrupado.put("MAYOR", new ArrayList<>());

        if (personas == null) {
            return mapaAgrupado;
        }

        Map<String, Set<String>> controlPrimerNombre = new TreeMap<>();
        controlPrimerNombre.put("JOVEN", new TreeSet<>(String.CASE_INSENSITIVE_ORDER));
        controlPrimerNombre.put("ADULTO", new TreeSet<>(String.CASE_INSENSITIVE_ORDER));
        controlPrimerNombre.put("MAYOR", new TreeSet<>(String.CASE_INSENSITIVE_ORDER));

        for (Persona p : personas) {
            if (p == null || p.getNombre() == null) {
                continue;
            }

            String grupo;
            if (p.getEdad() < 30) {
                grupo = "JOVEN";
            } else if (p.getEdad() < 60) {
                grupo = "ADULTO";
            } else {
                grupo = "MAYOR";
            }

            String nombreCompleto = p.getNombre().trim();
            String primerNombre = nombreCompleto.split("\\s+")[0];

            Set<String> nombresRegistrados = controlPrimerNombre.get(grupo);
            if (!nombresRegistrados.contains(primerNombre)) {
                nombresRegistrados.add(primerNombre);

                mapaAgrupado.get(grupo).add(nombreCompleto);
            }
        }

        return mapaAgrupado;
    }
}