// Torneo.java
package esports.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Torneo {
    private final int idTorneo;
    private final String nombre;
    private final Date fechaInicio;

    // Composición (Partidas) y Asociación N:M (Equipos)
    private final List<Partida> partidas = new ArrayList<>();
    private final List<Equipo> equiposParticipantes = new ArrayList<>();

    public Torneo(int id, String nom, Date inicio) {
        this.idTorneo = id;
        this.nombre = nom;
        this.fechaInicio = inicio;
    }

    // Métodos de gestión
    public void agregarPartida(Partida partida) { this.partidas.add(partida); }
    public void inscribirEquipo(Equipo equipo) {
        if (!this.equiposParticipantes.contains(equipo)) {
            this.equiposParticipantes.add(equipo);
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public List<Partida> getPartidas() { return partidas; }
}
