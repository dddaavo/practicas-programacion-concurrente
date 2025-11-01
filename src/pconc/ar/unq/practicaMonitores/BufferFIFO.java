package pconc.ar.unq.practicaMonitores;

import java.util.PriorityQueue;
import java.util.Queue;

public class BufferFIFO {

	private Queue<Integer> data;

	public BufferFIFO(int size) {
		this.data = new PriorityQueue<Integer>(size);
	}

	// TODO: OPERACIONES

}
