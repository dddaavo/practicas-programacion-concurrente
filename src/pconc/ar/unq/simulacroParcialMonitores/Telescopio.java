package pconc.ar.unq.simulacroParcialMonitores;

public class Telescopio {

	private boolean calibradoEnCurso = false;
	private boolean observacionEnCurso = false;
	private int posicionActual = 1; // 2 - 3 - 4

	private int pedidoCalibracion = 0;

	public synchronized void iniciarObservacion(int posicion) throws InterruptedException {
		while (pedidoCalibracion != 0 || calibradoEnCurso || posicion != posicionActual) {
			wait();
		}
		observacionEnCurso = true;
		notifyAll();
	}

	public synchronized void finalizarObservacion() {
		observacionEnCurso = false;
		notifyAll();
	}

	public synchronized void iniciarCalibracion() throws InterruptedException {
		pedidoCalibracion++;
		while (calibradoEnCurso || observacionEnCurso) {
			wait();
		}
		this.calibradoEnCurso = true;
	}

	public synchronized void finalizarCalibracion() {
		this.calibradoEnCurso = false;
		pedidoCalibracion--;
		notifyAll();
	}
}
