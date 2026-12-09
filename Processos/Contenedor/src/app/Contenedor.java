package app;

public class Contenedor {
	private int numero;
	private boolean disponible = false;

	public Contenedor() {

	}

	public Contenedor(int i, boolean disponible) {
		this.numero = i;
		this.disponible = disponible;

	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public synchronized void producir(int valor)throws InterruptedException  {

		while (disponible) {
				wait();
		}
		
		this.numero=valor;
		this.disponible=true;
		notifyAll();
	}
	
	public synchronized int consumir() throws InterruptedException {
		
		while (! disponible) {
			wait();
		}
		int valor = numero;
		this.disponible=false;
		notifyAll();
		return valor;
		
	}

}
