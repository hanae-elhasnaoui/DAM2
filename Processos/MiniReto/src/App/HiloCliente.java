package App;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;



public class HiloCliente extends Thread {

	private Socket clienteSocket;
	private Producto producto;

	public HiloCliente(Socket clienteSocket , Producto producto) {
		this.clienteSocket = clienteSocket;
		this.producto=producto;
	}

	@Override
	public void run() {
		   DataInputStream entrada = null;
		    DataOutputStream salida = null;
		try {
			entrada=new DataInputStream(clienteSocket.getInputStream());
			 salida= new DataOutputStream(clienteSocket.getOutputStream());
			int cantidad=entrada.readInt();
			
			String msg=producto.comprar(cantidad);
			salida.writeUTF(msg);
			
		
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			try {
				entrada.close();
				salida.close();

			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		

	}

	
}
