package edu.examen.grafo;

import edu.examen.modelo.Jugador;

public class Conexion {
    private Jugador origen;
    private Jugador destino;
    private int peso;

    public Conexion(Jugador origen, Jugador destino, int peso) {
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    public Jugador getOrigen() { return origen; }
    public Jugador getDestino() { return destino; }
    public int getPeso() { return peso; }
}
