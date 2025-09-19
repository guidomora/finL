package edu.examen;

import edu.examen.grafo.Grafo;
import edu.examen.modelo.Jugador;
import edu.examen.servicio.BuscadorRutas;
import edu.examen.servicio.Reconstruccion;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRutasOptimas {

    @Test
    public void testExamen() {
        // Crear jugadores
        Jugador j1 = new Jugador("Jugador1", 60);
        Jugador j2 = new Jugador("Jugador2", 50);
        Jugador j3 = new Jugador("Jugador3", 40);

        // Crear grafo
        Grafo grafo = new Grafo();
        grafo.agregarJugador(j1);
        grafo.agregarJugador(j2);
        grafo.agregarJugador(j3);

        // Conectar jugadores
        grafo.conectarJugadores(j1, j2, 10); // directo
        grafo.conectarJugadores(j1, j3, 5);  // más corto a j3
        grafo.conectarJugadores(j3, j2, 2);  //

        Map<Jugador, Jugador> predecesores = new HashMap<>();
        Map<Jugador, Integer> distancias = BuscadorRutas.encontrarRutasOptimas(grafo, j1, predecesores);

        assertEquals(0, distancias.get(j1));
        assertEquals(5, distancias.get(j3));
        assertEquals(7, distancias.get(j2));

        List<Jugador> camino = Reconstruccion.reconstruir(j2, predecesores);
        List<Jugador> esperado = Arrays.asList(j1, j3, j2);
        assertEquals(esperado, camino);

        System.out.println("Rutas óptimas desde " + j1.getNombre() + ":");
        for (Jugador j : distancias.keySet()) {
            System.out.println(" - hasta " + j.getNombre() + ": " + distancias.get(j));
        }

        System.out.print("Ruta óptima a " + j2.getNombre() + ": ");
        for (Jugador j : camino) {
            System.out.print(j.getNombre() + " ");
        }
        System.out.println();
    }
}