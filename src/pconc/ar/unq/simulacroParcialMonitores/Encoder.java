package pconc.ar.unq.simulacroParcialMonitores;

import java.util.ArrayList;
import java.util.List;

public class Encoder {

	private List<Object> frames;
	private final int getPackLimit;
	private int getPackCalls;
	private boolean hasLastGetPackCall = false;

	// INVARIANTE: framesPerPack < framesSize
	public Encoder(int framesSize, int getPackLimit) {
		frames = new ArrayList<>(framesSize);
		this.getPackLimit = getPackLimit;
	}

	public synchronized void putRawFrame(Object frame) {
		frames.add(frame);
		hasLastGetPackCall = false;
		notify();
	}

	public synchronized void putEncodedPack(List<Object> encodedPack) {
		while (!hasLastGetPackCall) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		frames.addAll(encodedPack);
	}

	// TODO: Hacer que ejecute luego de putEncodedPack correspondiente, NO CLARO en
	// práctica.
	public synchronized List<Object> getPack(int p) {
		while (frames.size() < p || getPackCalls > getPackLimit) {
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		List<Object> framesToGet = new ArrayList<>();
		for (Object frame : frames) {
			framesToGet.add(frame);
			frames.remove(frame);
		}
		getPackCalls++;
		hasLastGetPackCall = true;
		notifyAll();
		return framesToGet;
	}

}
