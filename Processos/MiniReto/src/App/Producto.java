package App;

public class Producto {
	private int stock=10;
	
	public Producto() {
	}


	public synchronized String comprar(int cantidad) {
		String msg;
		if (cantidad > 0 && stock >= cantidad) {
			
			stock-=cantidad;
			msg="Pedido aceptado  "+" stock :" +stock;
		}else {
			msg="Stock insuficiente";
		}
		
		return msg;
	}
}
