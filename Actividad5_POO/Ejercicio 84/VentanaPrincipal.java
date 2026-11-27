package ejercicio84;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private ListaEmpleados empleados;

    private JMenuBar barraMenu;
    private JMenu menuOpciones;

    private JMenuItem itemMenu1;
    private JMenuItem itemMenu2;
    private JMenuItem itemMenu3;

    public VentanaPrincipal() {

        empleados = new ListaEmpleados();

        inicio();

        setTitle("Nómina");
        setSize(280, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {

        barraMenu = new JMenuBar();

        menuOpciones = new JMenu("Menú");

        itemMenu1 = new JMenuItem("Agregar empleado");
        itemMenu2 = new JMenuItem("Calcular nómina");
        itemMenu3 = new JMenuItem("Guardar archivo");

        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        menuOpciones.add(new JSeparator());
        menuOpciones.add(itemMenu3);

        barraMenu.add(menuOpciones);

        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
        itemMenu3.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == itemMenu1) {

            VentanaAgregarEmpleado ventana =
                    new VentanaAgregarEmpleado(empleados);

            ventana.setVisible(true);
        }

        if (evento.getSource() == itemMenu2) {

            VentanaNomina ventana =
                    new VentanaNomina(empleados);

            ventana.setVisible(true);
        }

        if (evento.getSource() == itemMenu3) {

            guardarArchivo();
        }
    }

    private void guardarArchivo() {

        JFileChooser selector = new JFileChooser();

        selector.setFileSelectionMode(
                JFileChooser.DIRECTORIES_ONLY
        );

        int respuesta = selector.showOpenDialog(this);

        if (respuesta == JFileChooser.APPROVE_OPTION) {

            File directorio = selector.getSelectedFile();

            File archivo =
                    new File(directorio, "Nómina.txt");

            try {

                FileWriter fw = new FileWriter(archivo);
                BufferedWriter bw = new BufferedWriter(fw);

                bw.write(empleados.convertirTexto());

                bw.close();

                JOptionPane.showMessageDialog(
                        this,
                        "El archivo Nómina.txt fue guardado correctamente."
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo guardar el archivo."
                );
            }
        }
    }
}