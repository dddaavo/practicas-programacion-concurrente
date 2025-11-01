package pconc.ar.unq.practicaMonitores;

public class Contador {

	int conteo = 0;
	
	public synchronized void incrementar() {
		conteo++;
	}

	public synchronized void decrementar() {
		conteo--;
	}
}
