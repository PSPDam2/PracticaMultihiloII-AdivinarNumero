package ejercicio1;

public class Arbitro {
	private int numJugadores;
    private int turno;
    private int numeroAdivinar;
    private boolean juegoAcabado;

    public Arbitro(int numJugadores) {
        this.numJugadores = numJugadores;
        this.numeroAdivinar = 1 + (int) (10 * Math.random());
        this.turno = 1;
        this.juegoAcabado = false;
        System.out.println("NÚMERO A ADIVINAR: " + numeroAdivinar);
    }

    /** devuelve el turno actual */
    public synchronized int getTurno() {
        return turno;
    }

    /** indica si el juego se ha acabado o no */
    public synchronized boolean isJuegoAcabado() {
        return juegoAcabado;
    }

    
    public synchronized void jugada(int idJugador, int numero) {
        System.out.println("Jugador" + idJugador + " dice: " + numero);

        if (numero == numeroAdivinar) {
            // ha acertado: se acaba el juego
            juegoAcabado = true;
            System.out.println("\tJugador " + idJugador + " gana, adivinó el número!!!");
        } else {
            // pasa el turno al siguiente
            turno = (turno % numJugadores) + 1;
            System.out.println("\tLe toca a Jug" + turno);
        }
    }
}
