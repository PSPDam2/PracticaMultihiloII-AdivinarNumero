package ejercicio1;

public class Jugador extends Thread{
	private int id;
    private Arbitro arbitro;

    public Jugador(int id, Arbitro arbitro) {
        this.id = id;
        this.arbitro = arbitro;
    }

    @Override
    public void run() {
        // Se repite hasta que el juego se acabe
        while (!arbitro.isJuegoAcabado()) {
            // Comprueba si es su turno
            if (arbitro.getTurno() == id) {
                int numero = 1 + (int) (10 * Math.random());
                arbitro.jugada(id, numero);
            }
        }
    }
}
