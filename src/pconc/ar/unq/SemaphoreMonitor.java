package pconc.ar.unq;

public class SemaphoreMonitor {

	private int permisos;

	public SemaphoreMonitor(int n) {
		this.permisos = n;
	}

	public synchronized void acquire() throws InterruptedException {
		while (permisos == 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		System.out.println("COMIENZO SECCIÓN CRÍTICA");
		Thread.sleep(1000);
		System.out.println("FIN SECCIÓN CRÍTICA");
		permisos--;
	}

	public synchronized void release() {
		permisos++;
		notify();
	}
}
