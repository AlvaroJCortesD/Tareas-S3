// Run.java
package Run;

import esports.modelo.*; // Importa todas las clases del modelo de negocio
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        System.out.println(" INICIO DE PRUEBAS DEL SISTEMA DE TORNEOS ");

        // 1. INICIALIZACIÓN DE ENTIDADES BÁSICAS
        Categoria moba = new Categoria(1, "MOBA");
        Juego lol = new Juego(101, "League of Legends", moba);
        Arbitro arbitro = new Arbitro(500, "Juan Perez", "A-2024");

        // 2. CREACIÓN DE JUGADORES Y EQUIPOS (DEMOSTRANDO AGREGACIÓN)
        // El Jugador existe independientemente del Equipo.
        Jugador j1 = new Jugador(1, "Ana", "KillerQueen", 950);
        Jugador j2 = new Jugador(2, "Luis", "Shadow", 880);

        Equipo equipoA = new Equipo(10, "Los Dragones");
        equipoA.agregarJugador(j1);

        Equipo equipoB = new Equipo(20, "Los Lobos Grises");
        equipoB.agregarJugador(j2);

        // 3. CREACIÓN DE TORNEO (Punto central)
        Torneo torneo = new Torneo(1, "Copa de Verano LOL", new Date());

        // 4. ASOCIACIÓN N:M (Inscribir equipos)
        torneo.inscribirEquipo(equipoA);
        torneo.inscribirEquipo(equipoB);

        // 5. CREACIÓN Y ADICIÓN DE PARTIDA (DEMOSTRANDO ASOCIACIÓN Y COMPOSICIÓN)
        Partida match1 = new Partida(1001, new Date(), equipoA, equipoB, arbitro, lol);
        match1.setResultado("2 - 1");

        // Composición: La partida se añade al Torneo. Si el Torneo se elimina, match1 se va.
        torneo.agregarPartida(match1);

        // --- 6. DEMOSTRACIÓN DE RESULTADOS Y RELACIONES (Para tu Defensa) ---

        System.out.println("\n DETALLES DEL TORNEO ");
        System.out.println("Nombre del Torneo: " + torneo.getNombre());
        System.out.println("Total de partidas (Composición): " + torneo.getPartidas().size());

        System.out.println("\n RELACIONES DE PARTIDA ");
        System.out.println("Partida jugada: " + match1);

        // Acceso a relaciones desde la Partida:
        System.out.println("  - Supervisada por Árbitro: " + match1.arbitro.getNombre());
        System.out.println("  - Jugada en el Juego: " + match1.juego.getNombre());
        System.out.println("  - Juego es de Categoría: " + match1.juego.getCategoria().getNombre());

        // Acceso a Agregación a través de la Partida:
        System.out.println("\n RELACIÓN EQUIPO-JUGADOR ");
        System.out.println("Capitán del " + match1.equipo1.getNombre() + ": " +
                match1.equipo1.getJugadores().get(0).getNombre());

        System.out.println("\n--- PRUEBA FINALIZADA ---");
    }
}