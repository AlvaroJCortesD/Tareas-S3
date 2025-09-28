// Partida.java
package esports.modelo;

import java.util.Date;

public class Partida {
    private final int idPartida;
    private final Date fecha;
    private String resultado = "Pendiente"; // Único atributo mutable

    // Referencias de Asociaciones
    public final Arbitro arbitro;
    public final Equipo equipo1;
    public final Equipo equipo2;
    public final Juego juego;

    // Se hacen públicas las referencias para acceso directo (Partida.arbitro.getNombre())
    public Partida(int id, Date f, Equipo e1, Equipo e2, Arbitro a, Juego j) {
        this.idPartida = id;
        this.fecha = f;
        this.equipo1 = e1;
        this.equipo2 = e2;
        this.arbitro = a;
        this.juego = j;
    }

    public void setResultado(String resultado) { this.resultado = resultado; }
    public String getResultado() { return resultado; }

    @Override
    public String toString() {
        return String.format("Partida [%d] %s vs %s | %s",
                idPartida, equipo1.getNombre(), equipo2.getNombre(), resultado);
    }
}
