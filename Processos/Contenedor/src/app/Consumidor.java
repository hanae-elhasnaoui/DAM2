package app;

public class Consumidor extends Thread {
	
	private  Contenedor cont;

	public Consumidor(Contenedor contenedor) {
		this.cont= contenedor;
	}
	
	public void consumir() throws InterruptedException {
		int valor;
	
			for (int i = 1; i <=5; i++) {
				valor = cont.consumir();
		        System.out.println("Consumido: " + valor);
			}
		
	}
	
	
	@Override
	public void run() {
		
		try {
			consumir();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
