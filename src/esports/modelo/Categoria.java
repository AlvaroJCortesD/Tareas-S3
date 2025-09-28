package esports.modelo;

public class Categoria {
    private final int idCategoria;
    private final String nombre;

    public Categoria(int id, String nom) {
        this.idCategoria = id;
        this.nombre = nom;
    }

    public String getNombre() {
        return nombre;
    }

    // Getter adicional para la defensa, si es necesario
    public int getIdCategoria() {
        return idCategoria;
    }
}