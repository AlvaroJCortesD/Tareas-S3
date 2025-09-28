package esports.modelo;

public class Jugador {
    private final int idJugador;
    private final String nombre;
    private final String alias;
    private final int ranking;

    public Jugador(int id, String nom, String al, int rank) {
        this.idJugador = id;
        this.nombre = nom;
        this.alias = al;
        this.ranking = rank;
    }

    public String getAlias() {
        return alias;
    }

    public String getNombre() {
        return nombre;
    }

    // Getter adicional para la defensa, si es necesario
    public int getRanking() {
        return ranking;
    }
}