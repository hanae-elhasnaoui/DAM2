package App;

import java.io.DataInputStream;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	private int puerto = 6000;

	public static void main(String[] args) {
		new Servidor();
	}

	public Servidor() {
		Socket clienteSocket = null;
		ServerSocket server = null;
		DataInputStream entrada = null;
		Producto producto = new Producto();
		HiloCliente hiloCliente;
		try {
			server = new ServerSocket(puerto);

			while (true) {

				clienteSocket = server.accept();
				hiloCliente = new HiloCliente(clienteSocket,producto);
				hiloCliente.start();
			}
			
			

		} catch (IOException e) {
			System.out.println("Erro en el server ");
			e.printStackTrace();
		} finally {
			try {

				if (entrada != null) {
					entrada.close();
				}

				if (clienteSocket != null) {
					clienteSocket.close();
				}

				if (server != null) {
					server.close();
				}

			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
