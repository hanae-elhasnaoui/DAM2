package APP;

public class Persona extends Thread{
	
	private Cuenta cuenta ;
	private Double cantidad;
	public Persona(Cuenta cuenta) {
		this.cuenta = cuenta;
	}
	public Persona() {
		super();
	
	}
	
	
	public Persona(Cuenta cuenta, Double saldo) {
		this.cuenta = cuenta;
		this.cantidad = saldo;
	}
	public void retir() {
		
		cuenta.retirarSaldo(cantidad);
	}
	
	@Override
	public void run() {
		
		retir();
		super.run();
	}
}
