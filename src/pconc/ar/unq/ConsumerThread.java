package pconc.ar.unq;

class ConsumerThread implements Runnable {

	private final SuperBuffer buffer;

	public ConsumerThread(SuperBuffer buffer) {
		this.buffer = buffer;
	}

	public void run() {
		while (true) {
			Object o = buffer.consumir();
			System.out.println(" Leido " + o.toString());
		}
	}
}