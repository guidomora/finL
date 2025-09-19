package edu.examen.modelo;

public class Jugador {
    private String nombre;
    private int habilidad;

    public Jugador(String nombre, int habilidad) {
        this.nombre = nombre;
        this.habilidad = habilidad;
    }

    public String getNombre() { return nombre; }
    public int getHabilidad() { return habilidad; }
}
