package pconc.ar.unq.practicaMonitores;

public class SecuenciadorTerniario {

	private int secuencia = 1;
	private int max = 3;
	
	public synchronized void primero() {
		secuenciadorOp(1);
	}

	public synchronized void segundo() {
		secuenciadorOp(2);
	}

	public synchronized void tercero() {
		secuenciadorOp(3);
	}

	private synchronized void secuenciadorOp(int secuencia) {
		while (this.secuencia != secuencia) {
			try {
				wait();
			} catch (InterruptedException e) {
				return;
			}
		}
		this.secuencia = (this.secuencia % max) + 1;
		notifyAll();
	}
}
