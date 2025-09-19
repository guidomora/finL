package edu.examen.servicio;

import edu.examen.grafo.Conexion;
import edu.examen.grafo.Grafo;
import edu.examen.modelo.Jugador;

import java.util.*;

public class BuscadorRutas {

    public static Map<Jugador, Integer> encontrarRutasOptimas(Grafo grafo, Jugador origen, Map<Jugador, Jugador> predecesores) {
        Map<Jugador, Integer> distancias = new HashMap<>();
        Set<Jugador> visitados = new HashSet<>();

        PriorityQueue<Jugador> cola = new PriorityQueue<>(Comparator.comparingInt(distancias::get));

        for (Jugador j : grafo.getJugadores()) {
            distancias.put(j, Integer.MAX_VALUE);
        }
        distancias.put(origen, 0);
        cola.add(origen);

        while (!cola.isEmpty()) {
            Jugador actual = cola.poll();
            if (visitados.contains(actual)) continue;
            visitados.add(actual);

            for (Conexion c : grafo.getConexiones()) {
                if (c.getOrigen().equals(actual)) {
                    Jugador vecino = c.getDestino();
                    int nuevaDistancia = distancias.get(actual) + c.getPeso();
                    
                    if (nuevaDistancia < distancias.get(vecino)) {
                        distancias.put(vecino, nuevaDistancia);
                        predecesores.put(vecino, actual);
                        cola.add(vecino);
                    }
                }
            }
        }

        return distancias;
    }
}