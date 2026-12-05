package APP;

public class App {
	
	public static void main(String[] args) {

		Cuenta cuenta= new Cuenta();
		
		Persona p1 = new Persona(cuenta ,400.00);
		Persona p2 = new Persona(cuenta,300.00);
		
		p1.start();
		p2.start();
	}
}
