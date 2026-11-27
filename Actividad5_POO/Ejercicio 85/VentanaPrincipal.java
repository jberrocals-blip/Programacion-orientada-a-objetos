package ejercicio85;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class VentanaPrincipal extends JFrame
        implements ActionListener {

    private Container contenedor;
    private JMenuBar barraMenu;
    private JMenu menuOpciones;
    private JMenuItem itemMenu1;
    private JMenuItem itemMenu2;

    private Hotel hotel;

    public VentanaPrincipal(Hotel hotel) {

        this.hotel = hotel;

        inicio();

        setTitle("Hotel");
        setSize(280, 380);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);
    }

    private void inicio() {

        contenedor = getContentPane();

        contenedor.setLayout(null);

        barraMenu = new JMenuBar();

        menuOpciones =
                new JMenu("Opciones");

        itemMenu1 =
                new JMenuItem(
                        "Consultar habitaciones"
                );

        itemMenu2 =
                new JMenuItem(
                        "Salida de huéspedes"
                );

        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);

        barraMenu.add(menuOpciones);

        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == itemMenu1) {

            VentanaHabitaciones ventana =
                    new VentanaHabitaciones(hotel);

            ventana.setVisible(true);
        }

        if (evento.getSource() == itemMenu2) {

            VentanaSalida ventana =
                    new VentanaSalida(hotel);

            ventana.setVisible(true);
        }
    }
}