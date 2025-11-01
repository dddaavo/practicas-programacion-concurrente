package pconc.ar.unq.practicaMonitores;

public class EnergyNetworkB {

	int consumers, producers, maxProducersDiff;

	public EnergyNetworkB(int maxProducers) {
		this.consumers = 0;
		this.producers = 0;
		this.maxProducersDiff = maxProducers;
	}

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

	public synchronized void inicioProduccion() {
		while ((producers - consumers) >= maxProducersDiff) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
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
