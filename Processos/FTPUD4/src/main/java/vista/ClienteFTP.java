package vista;

import java.awt.EventQueue;
import java.awt.Color;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.io.IOException;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import org.apache.commons.net.ftp.FTPFile;

import controlador.Conexion;

public class ClienteFTP extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField JTusuario;
    private JPasswordField JTclave;
    private JTextField JLftp;

    private JList<String> list;

    private JButton btnConectar;
    private JButton btnSubir;
    private JButton btnDescargar;
    private JButton btnEliminar;
    private JButton btnSalir;
    private JButton btnCrearDir;
    private JButton btnEliminarDir;

    private JLabel lblmsgDir;
    private JLabel lblEror;

    // Atributos FTP

    private Conexion conexion = new Conexion();

    private final String directorioInicial = "/";

    private String direcSeleccionado = directorioInicial;

    private String ficheroSelec = "";

    private final String carpetaDestino =
        System.getProperty("user.home") + "/";


    // Launch the application

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    ClienteFTP frame = new ClienteFTP();
                    frame.setVisible(true);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });
    }


    // Create the frame

    public ClienteFTP() {

        setTitle("Cliente FTP");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setBounds(100, 100, 510, 502);

        contentPane = new JPanel();

        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);

        contentPane.setLayout(null);


        // Usuario

        JTusuario = new JTextField();

        JTusuario.setBounds(104, 11, 86, 20);

        contentPane.add(JTusuario);

        JTusuario.setColumns(10);


        // Clave

        JTclave = new JPasswordField();

        JTclave.setBounds(104, 53, 86, 20);

        contentPane.add(JTclave);

        JTclave.setColumns(10);


        // Servidor FTP

        JLftp = new JTextField();

        JLftp.setBounds(319, 11, 155, 20);

        contentPane.add(JLftp);

        JLftp.setColumns(10);


        JLabel lblusuario = new JLabel("Usuario :");

        lblusuario.setBounds(10, 14, 69, 14);

        contentPane.add(lblusuario);


        JLabel lblclave = new JLabel("Clave :");

        lblclave.setBounds(10, 56, 69, 14);

        contentPane.add(lblclave);


        JLabel lblServidor = new JLabel("Servidor FTP :");

        lblServidor.setBounds(212, 14, 100, 14);

        contentPane.add(lblServidor);


        // Botón Conectar

        btnConectar = new JButton("Conectar");

        btnConectar.setBounds(319, 52, 155, 23);

        contentPane.add(btnConectar);


        // Lista de ficheros

        list = new JList<>();

        list.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(list);

        scrollPane.setBounds(36, 92, 273, 276);

        contentPane.add(scrollPane);


        // Botón Subir

        btnSubir = new JButton("Subir");

        btnSubir.setBounds(319, 107, 155, 23);

        contentPane.add(btnSubir);


        // Botón Descargar

        btnDescargar = new JButton("Descargar");

        btnDescargar.setBounds(319, 142, 155, 23);

        contentPane.add(btnDescargar);


        // Botón Eliminar fichero

        btnEliminar = new JButton("Eliminar fichero");

        btnEliminar.setBounds(319, 177, 155, 23);

        contentPane.add(btnEliminar);


        // Botón Crear directorio

        btnCrearDir = new JButton("Crear directorio");

        btnCrearDir.setBounds(319, 212, 155, 23);

        contentPane.add(btnCrearDir);


        // Botón Eliminar directorio

        btnEliminarDir = new JButton("Eliminar directorio");

        btnEliminarDir.setBounds(319, 247, 155, 23);

        contentPane.add(btnEliminarDir);


        // Botón Salir

        btnSalir = new JButton("Salir");

        btnSalir.setBounds(319, 282, 155, 23);

        contentPane.add(btnSalir);


        // Label directorio

        lblmsgDir = new JLabel("");

        lblmsgDir.setBackground(Color.WHITE);

        lblmsgDir.setBounds(36, 401, 438, 14);

        contentPane.add(lblmsgDir);


        // Label errores

        lblEror = new JLabel("");

        lblEror.setForeground(Color.RED);

        lblEror.setBackground(Color.WHITE);

        lblEror.setBounds(36, 426, 438, 14);

        contentPane.add(lblEror);


        // Estado inicial

        btnSubir.setEnabled(false);

        btnDescargar.setEnabled(false);

        btnEliminar.setEnabled(false);

        btnCrearDir.setEnabled(false);

        btnEliminarDir.setEnabled(false);


        // Evento Conectar

        btnConectar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                realizarConexion();
            }
        });


        // Evento selección de elementos

        list.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                seleccionarElemento();
            }
        });


        // Evento Descargar

        btnDescargar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                descargarFichero();
            }
        });


        // Evento Subir

        btnSubir.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                subirFichero();
            }
        });


        // Evento Eliminar fichero

        btnEliminar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                eliminarFichero();
            }
        });


        // Evento Crear directorio

        btnCrearDir.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                crearDirectorio();
            }
        });


        // Evento Eliminar directorio

        btnEliminarDir.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                eliminarDirectorio();
            }
        });


        // Evento Salir

        btnSalir.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                salir();
            }
        });

    }


    // 1. REALIZAR CONEXIÓN

    private void realizarConexion() {

        String servidor = JLftp.getText();

        String usuario = JTusuario.getText();

        String clave = new String(JTclave.getPassword());

        try {

            boolean login = conexion.conectar(
                servidor, usuario, clave
            );

            if (login) {

                boolean cambiado =
                    conexion.cambiarDirectorio(directorioInicial);

                if (cambiado) {

                    direcSeleccionado = directorioInicial;

                    FTPFile[] ficheros =
                        conexion.listarFicheros();

                    this.llenarLista(
                        ficheros, directorioInicial
                    );

                    // Habilitar botones

                    btnSubir.setEnabled(true);

                    btnCrearDir.setEnabled(true);

                    btnSalir.setEnabled(true);


                    // Deshabilitar conexión

                    btnConectar.setEnabled(false);

                    JTusuario.setEnabled(false);

                    JTclave.setEnabled(false);

                    JLftp.setEnabled(false);


                    lblmsgDir.setText(
                        "Directorio actual " + direcSeleccionado
                    );

                    lblEror.setText("");

                } else {

                    conexion.desconectar();

                    lblEror.setText(
                        "Error al acceder al directorio inicial"
                    );
                }

            } else {

                lblEror.setText("Login incorrecto");
            }

        } catch (IOException e) {

            try {

                conexion.desconectar();

            } catch (IOException ex) {

                ex.printStackTrace();
            }

            lblEror.setText("Error de conexión");
        }
    }


    // 2. LLENAR LA LISTA

    private void llenarLista(FTPFile[] ficheros,
            String directorioActual) throws IOException {

        DefaultListModel<String> modelo =
            new DefaultListModel<>();

        // Primer elemento: directorio actual

        modelo.addElement(directorioActual);

        // Recorrer ficheros y directorios

        for (int i = 0; i < ficheros.length; i++) {

            // Saltar los directorios . y ..

            if (!(ficheros[i].getName()).equals(".")
                    && !(ficheros[i].getName()).equals("..")) {

                String f = ficheros[i].getName();

                // Añadir prefijo si es un directorio

                if (ficheros[i].isDirectory()) {

                    f = "(DIR) " + f;
                }

                modelo.addElement(f);
            }
        }

        list.setModel(modelo);
    }


    // 3. SELECCIÓN DE ELEMENTOS

    private void seleccionarElemento() {

        int indice = list.getSelectedIndex();

        if (indice == -1) {

            return;
        }

        String seleccionado = list.getSelectedValue();

        lblEror.setText("");

        try {

            // CASO 1: Primer elemento

            if (indice == 0) {

                if (!direcSeleccionado.equals(directorioInicial)) {

                    if (conexion.directorioPadre()) {

                        direcSeleccionado =
                            conexion.obtenerDirectorio();

                        actualizarLista();

                    } else {

                        lblEror.setText(
                            "Error al acceder al directorio padre"
                        );
                    }
                }

            // CASO 2: Directorio

            } else if (seleccionado.startsWith("(DIR) ")) {

                String directorio = seleccionado.substring(6);

                if (conexion.cambiarDirectorio(directorio)) {

                    direcSeleccionado =
                        conexion.obtenerDirectorio();

                    actualizarLista();

                } else {

                    lblEror.setText(
                        "Error al cambiar de directorio"
                    );
                }

            // CASO 3: Fichero

            } else {

                ficheroSelec = seleccionado;

                btnDescargar.setEnabled(true);

                btnEliminar.setEnabled(true);

                lblmsgDir.setText(
                    "Se ha seleccionado el fichero " + ficheroSelec
                );
            }

        } catch (IOException e) {

            lblEror.setText("Error al seleccionar elemento");
        }
    }


    // 4. ACTUALIZAR LISTA

    private void actualizarLista() throws IOException {

        ficheroSelec = "";

        btnDescargar.setEnabled(false);

        btnEliminar.setEnabled(false);

        FTPFile[] ficheros = conexion.listarFicheros();

        llenarLista(ficheros, direcSeleccionado);

        btnEliminarDir.setEnabled(
            !direcSeleccionado.equals(directorioInicial)
        );

        lblmsgDir.setText(
            "Directorio actual " + direcSeleccionado
        );
    }


    // 5. DESCARGAR FICHERO

    private void descargarFichero() {

        if (ficheroSelec.isEmpty()) {

            return;
        }

        String fichDestino = carpetaDestino + ficheroSelec;

        try {

            boolean descargado = conexion.descargarFichero(
                ficheroSelec, fichDestino
            );

            if (descargado) {

                lblEror.setText(
                    "Fichero descargado correctamente"
                );

            } else {

                lblEror.setText(
                    "Error al descargar fichero"
                );
            }

        } catch (IOException e) {

            lblEror.setText("Error al descargar fichero");
        }
    }


    // 6. SUBIR FICHERO

    private void subirFichero() {

        JFileChooser fChooser = new JFileChooser();

        fChooser.setFileSelectionMode(
            JFileChooser.FILES_ONLY
        );

        fChooser.setDialogTitle(
            "Seleccione el fichero a subir"
        );

        int retorno = fChooser.showDialog(this, "Subir");

        if (retorno == JFileChooser.APPROVE_OPTION) {

            File fichero = fChooser.getSelectedFile();

            String nombreRuta = fichero.getAbsolutePath();

            String nombre = fichero.getName();

            try {

                if (!conexion.cambiarDirectorio(direcSeleccionado)) {

                    lblEror.setText(
                        "Error al cambiar de directorio"
                    );

                    return;
                }

                boolean subido = conexion.subirFichero(
                    nombreRuta, nombre
                );

                if (subido) {

                    actualizarLista();

                    lblEror.setText(
                        "Fichero subido correctamente"
                    );

                } else {

                    lblEror.setText(
                        "Error al subir fichero"
                    );
                }

            } catch (IOException e) {

                lblEror.setText("Error al subir fichero");
            }
        }
    }


    // 7. ELIMINAR FICHERO

    private void eliminarFichero() {

        if (ficheroSelec.isEmpty()) {

            return;
        }

        try {

            boolean eliminado =
                conexion.eliminarFichero(ficheroSelec);

            if (eliminado) {

                actualizarLista();

                lblEror.setText(
                    "Fichero eliminado correctamente"
                );

            } else {

                lblEror.setText(
                    "Error al eliminar fichero"
                );
            }

        } catch (IOException e) {

            lblEror.setText("Error al eliminar fichero");
        }
    }


    // 8. CREAR DIRECTORIO (OPCIONAL)

    private void crearDirectorio() {

        String nombre = JOptionPane.showInputDialog(
            this,
            "Nombre del nuevo directorio:"
        );

        if (nombre != null && !nombre.trim().isEmpty()) {

            try {

                boolean creado =
                    conexion.crearDirectorio(nombre);

                if (creado) {

                    actualizarLista();

                    lblEror.setText(
                        "Directorio creado correctamente"
                    );

                } else {

                    lblEror.setText(
                        "Error al crear directorio"
                    );
                }

            } catch (IOException e) {

                lblEror.setText("Error al crear directorio");
            }
        }
    }


    // 9. ELIMINAR DIRECTORIO (OPCIONAL)

    private void eliminarDirectorio() {

        if (direcSeleccionado.equals(directorioInicial)) {

            lblEror.setText(
                "No se puede eliminar el directorio inicial"
            );

            return;
        }

        String directorio = direcSeleccionado;

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Eliminar el directorio " + directorio + "?",
            "Eliminar directorio",
            JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            try {

                if (!conexion.directorioPadre()) {

                    lblEror.setText(
                        "Error al acceder al directorio padre"
                    );

                    return;
                }

                direcSeleccionado =
                    conexion.obtenerDirectorio();

                boolean eliminado =
                    conexion.eliminarDirectorio(directorio);

                actualizarLista();

                if (eliminado) {

                    lblEror.setText(
                        "Directorio eliminado correctamente"
                    );

                } else {

                    lblEror.setText(
                        "Error al eliminar directorio"
                    );
                }

            } catch (IOException e) {

                lblEror.setText("Error al eliminar directorio");
            }
        }
    }


    // 10. SALIR

    private void salir() {

        try {

            conexion.desconectar();

            dispose();

        } catch (IOException e) {

            lblEror.setText("Error al desconectar");
        }
    }
}