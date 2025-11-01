package pconc.ar.unq;

class ProducerThread extends Thread {

	private final SuperBuffer buffer;

	public ProducerThread(SuperBuffer buffer) {
		this.buffer = buffer;
	}

	public void run() {
		int i = 0;
		while (true) {
			buffer.producir(i);
			i++;
		}
	}
}
