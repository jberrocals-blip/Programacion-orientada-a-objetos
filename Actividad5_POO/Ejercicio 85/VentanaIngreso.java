package ejercicio85;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaIngreso extends JFrame
        implements ActionListener {

    private Hotel hotel;
    private int numeroHabitacion;

    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JTextField campoDocumento;
    private JTextField campoFechaIngreso;

    private JButton aceptar;
    private JButton cancelar;

    public VentanaIngreso(
            Hotel hotel,
            int numeroHabitacion) {

        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;

        inicio();

        setTitle("Ingreso de huésped");
        setSize(400, 300);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(false);
    }

    private void inicio() {

        setLayout(
                new GridLayout(6, 2, 10, 10)
        );

        add(new JLabel("Nombre:"));

        campoNombre =
                new JTextField();

        add(campoNombre);

        add(new JLabel("Apellidos:"));

        campoApellidos =
                new JTextField();

        add(campoApellidos);

        add(new JLabel("Documento:"));

        campoDocumento =
                new JTextField();

        add(campoDocumento);

        add(new JLabel(
                "Fecha ingreso (yyyy-MM-dd):"
        ));

        campoFechaIngreso =
                new JTextField();

        add(campoFechaIngreso);

        aceptar =
                new JButton("Aceptar");

        cancelar =
                new JButton("Cancelar");

        add(aceptar);
        add(cancelar);

        aceptar.addActionListener(this);
        cancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == aceptar) {

            try {

                if (campoNombre.getText().isEmpty()
                        || campoApellidos.getText().isEmpty()
                        || campoDocumento.getText().isEmpty()
                        || campoFechaIngreso.getText().isEmpty()) {

                    throw new Exception();
                }

                SimpleDateFormat formatoFecha =
                        new SimpleDateFormat(
                                "yyyy-MM-dd"
                        );

                Date fecha =
                        formatoFecha.parse(
                                campoFechaIngreso.getText()
                        );

                int documento =
                        Integer.parseInt(
                                campoDocumento.getText()
                        );

                Huesped huesped =
                        new Huesped(
                                campoNombre.getText(),
                                campoApellidos.getText(),
                                documento
                        );

                huesped.setFechaIngreso(fecha);

                for (int i = 0;
                        i < hotel.listaHabitaciones.size();
                        i++) {

                    Habitacion habitacion =
                            hotel.listaHabitaciones
                                    .elementAt(i);

                    if (habitacion
                            .getNumeroHabitacion()
                            == numeroHabitacion) {

                        habitacion.setHuesped(
                                huesped
                        );

                        habitacion.setDisponible(
                                false
                        );

                        hotel.listaHabitaciones
                                .set(i, habitacion);

                        break;
                    }
                }

                JOptionPane.showMessageDialog(
                        this,
                        "El huésped ha sido registrado.",
                        "Mensaje",
                        JOptionPane.INFORMATION_MESSAGE
                );

                setVisible(false);

            } catch (ParseException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha no está en el formato solicitado.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Campo nulo o error en formato de número.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        if (evento.getSource() == cancelar) {

            setVisible(false);
        }
    }
}