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
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JTextField;

public class VentanaSalida extends JFrame
        implements ActionListener {

    private Hotel hotel;

    private JSpinner numeroHabitacion;
    private JTextField fechaSalida;

    private JLabel fechaIngreso;
    private JLabel cantidadDias;
    private JLabel totalPago;

    private JButton calcular;
    private JButton registrarSalida;

    private Habitacion habitacionOcupada;
    private int posicionHabitacion;

    public VentanaSalida(Hotel hotel) {

        this.hotel = hotel;

        inicio();

        setTitle("Salida de huéspedes");
        setSize(400, 350);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(false);
    }

    private void inicio() {

        setLayout(
                new GridLayout(8, 2, 10, 10)
        );

        add(new JLabel(
                "Habitación:"
        ));

        numeroHabitacion =
                new JSpinner(
                        new SpinnerNumberModel(
                                1, 1, 10, 1
                        )
                );

        add(numeroHabitacion);

        add(new JLabel(
                "Fecha de ingreso:"
        ));

        fechaIngreso =
                new JLabel("-");

        add(fechaIngreso);

        add(new JLabel(
                "Fecha de salida:"
        ));

        fechaSalida =
                new JTextField();

        add(fechaSalida);

        add(new JLabel(
                "Cantidad de días:"
        ));

        cantidadDias =
                new JLabel("-");

        add(cantidadDias);

        add(new JLabel(
                "Total:"
        ));

        totalPago =
                new JLabel("-");

        add(totalPago);

        calcular =
                new JButton("Calcular");

        registrarSalida =
                new JButton("Registrar salida");

        registrarSalida.setEnabled(false);

        add(calcular);
        add(registrarSalida);

        JButton buscar =
                new JButton("Buscar habitación");

        add(buscar);
        add(new JLabel(""));

        calcular.addActionListener(this);
        registrarSalida.addActionListener(this);
        buscar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() instanceof JButton) {

            JButton boton =
                    (JButton) evento.getSource();

            if (boton.getText().equals(
                    "Buscar habitación")) {

                buscarHabitacion();
            }

            if (boton.getText().equals(
                    "Calcular")) {

                calcularPago();
            }

            if (boton.getText().equals(
                    "Registrar salida")) {

                registrarSalida();
            }
        }
    }

    private void buscarHabitacion() {

        int numero =
                (Integer) numeroHabitacion
                        .getValue();

        habitacionOcupada = null;

        for (int i = 0;
                i < hotel.listaHabitaciones.size();
                i++) {

            Habitacion habitacion =
                    hotel.listaHabitaciones
                            .elementAt(i);

            if (habitacion.getNumeroHabitacion()
                    == numero) {

                if (habitacion.getDisponible()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "La habitación no está ocupada.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                habitacionOcupada =
                        habitacion;

                posicionHabitacion = i;

                fechaIngreso.setText(
                        hotel.buscarFechaIngresoHabitacion(
                                numero
                        )
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "La habitación no existe.",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void calcularPago() {

        if (habitacionOcupada == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Primero debe buscar una habitación ocupada.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        try {

            SimpleDateFormat formatoFecha =
                    new SimpleDateFormat(
                            "yyyy-MM-dd"
                    );

            Date fecha2 =
                    formatoFecha.parse(
                            fechaSalida.getText()
                    );

            habitacionOcupada
                    .getHuesped()
                    .setFechaSalida(fecha2);

            Date fecha1 =
                    habitacionOcupada
                            .getHuesped()
                            .getFechaIngreso();

            if (fecha1.compareTo(fecha2) < 0) {

                int cantidad =
                        habitacionOcupada
                                .getHuesped()
                                .obtenerDiasAlojamiento();

                cantidadDias.setText(
                        String.valueOf(cantidad)
                );

                double valor =
                        cantidad
                        * habitacionOcupada
                                .getPrecioDia();

                totalPago.setText(
                        "$"
                        + String.format(
                                "%.2f",
                                valor
                        )
                );

                registrarSalida.setEnabled(
                        true
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha de salida es menor "
                        + "que la de ingreso.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (ParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La fecha no está en el formato solicitado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void registrarSalida() {

        habitacionOcupada.setHuesped(null);

        habitacionOcupada.setDisponible(
                true
        );

        hotel.listaHabitaciones.set(
                posicionHabitacion,
                habitacionOcupada
        );

        JOptionPane.showMessageDialog(
                this,
                "Se ha registrado la salida del huésped.",
                "Mensaje",
                JOptionPane.INFORMATION_MESSAGE
        );

        setVisible(false);
    }
}