package app;

public class Productor extends Thread {

	private static Contenedor cont;

	public void generarNumero() throws InterruptedException {
		for (int i = 1; i <= 5; i++) {
			System.out.println("producido"+ i);
			cont.producir(i);
		}
	}

	public Productor(Contenedor cont) {
		this.cont = cont;
	}

	@Override
	public void run() {
		try {
			generarNumero();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
