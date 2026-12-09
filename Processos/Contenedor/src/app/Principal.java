package app;

public class Principal {

	
	
	  public static void main(String[] args) throws InterruptedException {

			Contenedor cont = new Contenedor();
			Productor p = new Productor(cont);
			Consumidor con = new Consumidor(cont);
					
			
			p.start();
			con.start();

			p.join();
			con.join();
			
			
	    }
	

}
