package pconc.ar.unq.practicaMonitores;

public class EnergyNetworkA {

	int producers = 0;
	int consumers = 0;

	// INICIO DE CONSUMO SÓLO CUANDO PRODUCTORES < CONSUMIDORES
	public synchronized void inicioConsumo() {
		while (consumers >= producers) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		consumers++;
		System.out.println("INICIO CONSUMO");
	}

	public synchronized void finConsumo() {
		System.out.println("FIN CONSUMO");
		consumers--;
		notifyAll();
	}

	// USUARIOS SIEMPRE PUEDEN COMPORTARSE COMO PRODUCTORES (NO HAY WAIT)
	public synchronized void inicioProduccion() {
		System.out.println("INICIO PRODUCCIÓN");
		producers++;
		notifyAll();
	}

	// FIN DE PRODUCCIÓN SÓLO CUANDO PRODUCTORES > CONSUMIDORES
	public synchronized void finProduccion() {
		while (producers <= consumers) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		producers--;
		System.out.println("FIN PRODUCCIÓN");
	}
}
