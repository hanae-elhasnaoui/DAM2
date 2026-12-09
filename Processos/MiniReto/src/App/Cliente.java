package App;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente extends Thread {

	public static Scanner sc = new Scanner(System.in);

    private int cantidad;

    public Cliente(int cantidad) {
        this.cantidad = cantidad;
    }
	/**public static void main(String[] args) {

		System.out.println("Cantidad que deseas comprar :");
		int cantidad = sc.nextInt();

		comprar(cantidad);
	}*/

	@Override
	public void run() {
		comprar(cantidad);

	}

	public static void comprar(int cantidad) {

		DataOutputStream salida = null;
		DataInputStream entrada = null;
		Socket cliente = null;

		try {
			cliente = new Socket("localhost", 6000);

			salida = new DataOutputStream(cliente.getOutputStream());
			entrada = new DataInputStream(cliente.getInputStream());

			salida.writeInt(cantidad);

			String msg = entrada.readUTF();
			System.out.println("Cliente (" + cantidad + "): " + msg);

		} catch (IOException e) {
			e.printStackTrace();

		} finally {
			try {
				if (entrada != null) {
					entrada.close();
				}

				if (salida != null) {
					salida.close();
				}

				if (cliente != null) {
					cliente.close();
				}

			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}