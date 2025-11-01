package pconc.ar.unq.practicaMonitores;

public class Event {

	private int currentSuscribers = 0;

	public synchronized void publish() {
		currentSuscribers++;
		notifyAll();
	}

	public synchronized void suscribe() {
		int counter = currentSuscribers;
		while (counter == currentSuscribers) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
