package APP;

public class Cuenta {
	
	private Double saldo = 400.00; 
	
	public synchronized void retirarSaldo(Double retirSaldo) {
		
		if (retirSaldo<=saldo) {
			
			saldo-=retirSaldo;
			System.out.println("Te has retirado "+retirSaldo+" tu saldo "+saldo);
			
		} else {

			System.out.println("No tienes saldo suficiente");
	
		}
		
	}

	

}
