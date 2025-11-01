package pconc.ar.unq;

import pconc.ar.unq.practicaMonitores.EnergyNetworkA;

public class MainTest {

	public static void main(String[] args) {
		testEnergyNetwork();
	}

	public static void testProducerConsumer() {
		SuperBuffer buffer = new SuperBuffer(2);
		ProducerThread p = new ProducerThread(buffer);
		ConsumerThread c = new ConsumerThread(buffer);
		Thread ct = new Thread(c);
		p.start();
		ct.start();
	}

	public static void testSemaphores() {
		SemaphoreMonitor sem = new SemaphoreMonitor(1); // Semáforo binario

		Runnable tarea = () -> {
			String nombre = Thread.currentThread().getName();
			System.out.println(nombre + " intenta adquirir el semáforo...");
			try {
				sem.acquire();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(nombre + " entró en la sección crítica.");
			try {
				Thread.sleep(1000); // simula trabajo dentro del monitor
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			System.out.println(nombre + " libera el semáforo.");
			sem.release();
		};

		// Lanzamos varios hilos
		for (int i = 1; i <= 4; i++) {
			new Thread(tarea, "Hilo-" + i).start();
		}
	}

	public static void testEnergyNetwork() {
		EnergyNetworkA net = new EnergyNetworkA();

		Runnable productor = () -> {
			try {
				while (true) {
					net.inicioProduccion();
					Thread.sleep(500);
					net.finProduccion();
					Thread.sleep(200);
				}
			} catch (InterruptedException e) {
			}
		};

		Runnable consumidor = () -> {
			try {
				// while (true) {
				net.inicioConsumo();
				Thread.sleep(300);
				net.finConsumo();
				Thread.sleep(200);
				// }
			} catch (InterruptedException e) {
			}
		};

		for (int i = 0; i < 3; i++)
			new Thread(productor, "Prod-" + i).start();
		for (int i = 0; i < 3; i++)
			new Thread(consumidor, "Cons-" + i).start();
	}
}
