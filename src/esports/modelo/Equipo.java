// Equipo.java
package esports.modelo;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private final int idEquipo;
    private final String nombre;
    // Agregación (Jugadores)
    private final List<Jugador> jugadores = new ArrayList<>();

    public Equipo(int id, String nom) {
        this.idEquipo = id;
        this.nombre = nom;
    }

    public void agregarJugador(Jugador jugador) {
        this.jugadores.add(jugador);
    }

    public String getNombre() { return nombre; }
    public List<Jugador> getJugadores() { return jugadores; }
}