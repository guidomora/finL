package edu.examen.grafo;

import edu.examen.modelo.Jugador;

import java.util.ArrayList;
import java.util.List;

public class Grafo {
    private List<Jugador> jugadores = new ArrayList<>();
    private List<Conexion> conexiones = new ArrayList<>();

    public void agregarJugador(Jugador j) {
        jugadores.add(j);
    }

    public void conectarJugadores(Jugador j1, Jugador j2, int peso) {
        conexiones.add(new Conexion(j1, j2, peso));
        conexiones.add(new Conexion(j2, j1, peso)); // si el grafo es no dirigido
    }

    public List<Jugador> getJugadores() { return jugadores; }
    public List<Conexion> getConexiones() { return conexiones; }
}
