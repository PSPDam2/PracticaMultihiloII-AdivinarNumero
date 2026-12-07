package ejercicio1;

public class Main {
	
	public static void main(String[] args) {
        int numJugadores = 3;

        Arbitro arbitro = new Arbitro(numJugadores);

        for (int i = 1; i <= numJugadores; i++) {
            Jugador jugador = new Jugador(i, arbitro);
            jugador.start();
        }
    }
}
