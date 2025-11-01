package pconc.ar.unq.practicaMonitores;

public class Barrera {

	private boolean barreraLevantada = false;
	private int threadsCount;

	public Barrera(int threadsCount) {
		this.threadsCount = threadsCount;
	}

	public synchronized void esperar() {
		if (barreraLevantada) {
			return;
		}
		threadsCount--;
		while (threadsCount > 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		notify();
		barreraLevantada = true;
	}

}
