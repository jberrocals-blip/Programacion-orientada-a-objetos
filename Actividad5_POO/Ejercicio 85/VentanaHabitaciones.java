package ejercicio85;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class VentanaHabitaciones extends JFrame
        implements ActionListener {

    private Hotel hotel;

    private JLabel[] habitaciones;
    private JSpinner numeroHabitacion;
    private JButton aceptar;

    public VentanaHabitaciones(Hotel hotel) {

        this.hotel = hotel;

        inicio();

        setTitle("Habitaciones");
        setSize(400, 400);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(false);
    }

    private void inicio() {

        setLayout(new GridLayout(12, 1, 5, 5));

        habitaciones = new JLabel[10];

        for (int i = 0; i < 10; i++) {

            Habitacion habitacion =
                    hotel.listaHabitaciones.elementAt(i);

            String estado;

            if (habitacion.getDisponible()) {
                estado = "Disponible";
            } else {
                estado = "No disponible";
            }

            habitaciones[i] =
                    new JLabel(
                            "Habitación "
                            + habitacion.getNumeroHabitacion()
                            + " - "
                            + estado
                    );

            add(habitaciones[i]);
        }

        JLabel titulo =
                new JLabel(
                        "Seleccione número de habitación:"
                );

        add(titulo);

        numeroHabitacion =
                new JSpinner(
                        new SpinnerNumberModel(
                                1, 1, 10, 1
                        )
                );

        add(numeroHabitacion);

        aceptar =
                new JButton("Aceptar");

        add(aceptar);

        aceptar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == aceptar) {

            int numero =
                    (Integer) numeroHabitacion
                            .getValue();

            if (hotel.buscarHabitacionOcupada(numero)) {

                JOptionPane.showMessageDialog(
                        this,
                        "La habitación está ocupada.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

            } else {

                VentanaIngreso ventana =
                        new VentanaIngreso(
                                hotel,
                                numero
                        );

                ventana.setVisible(true);

                setVisible(false);
            }
        }
    }
}