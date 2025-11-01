package pconc.ar.unq.practicaMonitores;

public class Sala {

	private int asistentes;
	private int capacidad;
	private boolean charlaEnCurso = false;
	// INVARIANTE -> 3 CHARLAS -> [0 - 1 - 2]
	private int charlaActual = 0;

	public Sala(int capacidad) {
		this.capacidad = capacidad;
	}

	public synchronized void inicioCharla(int nroCharla) {
		while (asistentes == 0 || nroCharla != charlaActual) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		charlaEnCurso = true;
		System.out.println("INICIO DE CHARLA");
	}

	public synchronized void finCharla() {
		charlaEnCurso = false;
		charlaActual = (charlaActual + 1) % 3;
		System.out.println("FIN DE CHARLA");
		notifyAll();
	}

	public synchronized void entrar(int nroCharla) {
		while (asistentes == capacidad || charlaActual != nroCharla) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("ENTRA NUEVA PERSONA");
		asistentes++;
	}

	public synchronized void salir() {
		while (charlaEnCurso) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("SALE PERSONA");
		asistentes--;
		notifyAll();
	}
}
