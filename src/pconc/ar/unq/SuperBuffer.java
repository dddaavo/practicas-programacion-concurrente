package pconc.ar.unq;

class SuperBuffer {

	private Object[] data;
	private int start = 0, end = 0, n;

	public SuperBuffer(int tamano) {
		n = tamano;
		data = new Object[n + 1];
	}

	public synchronized void producir(Object o) {
		while (lleno())
			try {
				wait();
			} catch (Exception e) {
				return;
			}
		data[start] = o;
		start = next(start);
		notifyAll();
	}

	public synchronized Object consumir() {
		while (vacio())
			try {
				wait();
			} catch (Exception e) {
				return e;
			}
		Object result = data[end];
		end = next(end);
		notifyAll();
		return result;
	}

	private boolean vacio() {
		return start == end;
	}

	private boolean lleno() {
		return next(start) == end;
	}

	private int next(int i) {
		return (i + 1) % (n + 1);
	}
}
