// Juego.java
package esports.modelo;

public class Juego {
    private final int idJuego;
    private final String nombre;
    private final Categoria categoria; // Asociación N:1

    public Juego(int id, String nom, Categoria cat) {
        this.idJuego = id;
        this.nombre = nom;
        this.categoria = cat;
    }
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
}