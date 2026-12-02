package controlador;

import java.io.PrintWriter;
import java.io.IOException;
import java.io.BufferedOutputStream;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;

import org.apache.commons.net.PrintCommandListener;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPReply;

public class Conexion {

	private FTPClient cliente = new FTPClient();

	public Conexion() {

		cliente.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out), true));
	}

	// Realizar conexión

	public boolean conectar(String servidor, String usuario, String clave) throws IOException {

		cliente.connect(servidor);

		boolean login = cliente.login(usuario, clave);
		
		if (!FTPReply.isPositiveCompletion(cliente.getReplyCode())) {

			cliente.disconnect();
			login= false;
		}

		if (login) {

			cliente.enterLocalPassiveMode();

		} else {

			cliente.disconnect();
		}

		return login;
	}

	// Cambiar directorio de trabajo

	public boolean cambiarDirectorio(String directorio) throws IOException {

		return cliente.changeWorkingDirectory(directorio);
	}

	// Obtener directorio actual

	public String obtenerDirectorio() throws IOException {

		return cliente.printWorkingDirectory();
	}

	//volver al directorio padre

	public boolean directorioPadre() throws IOException {

		return cliente.changeToParentDirectory();
	}

	// Obtener ficheros y directorios

	public FTPFile[] listarFicheros() throws IOException {

		FTPFile[] ficheros = cliente.listFiles();

		if (!FTPReply.isPositiveCompletion(cliente.getReplyCode())) {
			throw new IOException("Error al listar ficheros");
		}

		return ficheros;
	}

	// Descargar fichero

	public boolean descargarFichero(String fichero, String destino) throws IOException {
		boolean descargado = false;
		BufferedOutputStream out = null;
		try {

			out = new BufferedOutputStream(new FileOutputStream(destino));

			descargado = cliente.retrieveFile(fichero, out);

		} finally {

			out.close();
		}
		return descargado;
	}

	// Subir fichero

	public boolean subirFichero(String nombreRuta, String nombre) throws IOException {

		boolean subido = false;
		BufferedInputStream in=null;
		try {
			
			in = new BufferedInputStream(new FileInputStream(nombreRuta));

			subido = cliente.storeFile(nombre, in);

		} finally {

			in.close();
		}
		return subido;
	}

	// Eliminar fichero

	public boolean eliminarFichero(String fichero) throws IOException {

		return cliente.deleteFile(fichero);
	}

	// Crear directorio

	public boolean crearDirectorio(String directorio) throws IOException {

		return cliente.makeDirectory(directorio);
	}

	// Eliminar directorio

	public boolean eliminarDirectorio(String directorio) throws IOException {

		return cliente.removeDirectory(directorio);
	}

	// Desconectar

	public void desconectar() throws IOException {

		if (cliente.isConnected()) {

			cliente.disconnect();
		}
	}
}