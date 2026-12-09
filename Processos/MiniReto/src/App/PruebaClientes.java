package App;

public class PruebaClientes {
	
	  public static void main(String[] args) {

	        int[] cantidades = {3, 4, 2, 5, 1};

	        for (int cantidad : cantidades) {

	        	
	        	Cliente cliente=new Cliente(cantidad);
	        	
	        	cliente.start();
	        }

	    }

}
