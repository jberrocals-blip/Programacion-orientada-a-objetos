package ejercicio84;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentanaNomina extends JFrame
        implements ActionListener {

    private ListaEmpleados empleados;

    private JLabel lblTotal;
    private JTable tabla;
    private JScrollPane scroll;

    private JButton btnCalcular;

    public VentanaNomina(ListaEmpleados empleados) {

        this.empleados = empleados;

        inicio();

        setTitle("Nómina");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {

        setLayout(null);

        String[] columnas = {
            "Nombre",
            "Apellidos",
            "Sueldo"
        };

        DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0);

        tabla = new JTable(modelo);

        scroll = new JScrollPane(tabla);

        scroll.setBounds(20, 20, 440, 180);

        add(scroll);

        lblTotal = new JLabel("Total nómina: $0.00");

        lblTotal.setBounds(20, 215, 250, 30);

        add(lblTotal);

        btnCalcular = new JButton("Calcular");

        btnCalcular.setBounds(320, 215, 120, 30);

        add(btnCalcular);

        btnCalcular.addActionListener(this);

        cargarDatos();
    }

    public void cargarDatos() {

        DefaultTableModel modelo =
                (DefaultTableModel) tabla.getModel();

        modelo.setRowCount(0);

        String[][] datos =
                empleados.obtenerMatriz();

        for (int i = 0; i < datos.length; i++) {

            modelo.addRow(datos[i]);
        }

        double total =
                empleados.calcularTotalNomina();

        lblTotal.setText(
                "Total nómina: $"
                + String.format("%.2f", total)
        );
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == btnCalcular) {

            cargarDatos();
        }
    }
}