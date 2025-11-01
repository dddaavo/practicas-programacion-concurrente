package pconc.ar.unq.practicaMonitores;

public class EnergyNetworkC {

	int consumers, producers, producersToExit, maxProducersDiff;

	public EnergyNetworkC(int maxProducers) {
		this.consumers = 0;
		this.producers = 0;
		this.producersToExit = 0;
		this.maxProducersDiff = maxProducers;
	}

	// INICIO DE CONSUMO SÓLO CUANDO PRODUCTORES < CONSUMIDORES
	// Y NO HAY PRODUCTORES QUERIENDO SALIR
	public synchronized void inicioConsumo() {
		while (consumers >= producers || producersToExit != 0) {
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
		producersToExit++;
		while (producers <= consumers) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		producers--;
		producersToExit--;
		System.out.println("FIN PRODUCCIÓN");
		notifyAll();
	}
}
