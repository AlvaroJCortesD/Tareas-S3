package esports.modelo;

public class Arbitro {
    private final int idArbitro;
    private final String nombre;
    private final String licencia;

    public Arbitro(int id, String nom, String lic) {
        this.idArbitro = id;
        this.nombre = nom;
        this.licencia = lic;
    }

    public String getNombre() {
        return nombre;
    }

    // Getter adicional para la defensa, si es necesario
    public int getIdArbitro() {
        return idArbitro;
    }
}