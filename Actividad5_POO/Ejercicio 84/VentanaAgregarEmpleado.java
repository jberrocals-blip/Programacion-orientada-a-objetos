package ejercicio84;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class VentanaAgregarEmpleado extends JFrame
        implements ActionListener {

    private ListaEmpleados empleados;

    private JLabel lblNombre;
    private JLabel lblApellidos;
    private JLabel lblCargo;
    private JLabel lblGenero;
    private JLabel lblSalario;
    private JLabel lblDias;
    private JLabel lblOtros;
    private JLabel lblSalud;
    private JLabel lblPensiones;

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtSalario;
    private JTextField txtOtros;
    private JTextField txtSalud;
    private JTextField txtPensiones;

    private JComboBox<String> cmbCargo;

    private JRadioButton rbMasculino;
    private JRadioButton rbFemenino;

    private ButtonGroup grupoGenero;

    private JSpinner spDias;

    private JButton btnAgregar;
    private JButton btnLimpiar;

    public VentanaAgregarEmpleado(ListaEmpleados empleados) {

        this.empleados = empleados;

        inicio();

        setTitle("Agregar empleado");
        setSize(400, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    public void inicio() {

        setLayout(null);

        lblNombre = new JLabel("Nombre:");
        lblApellidos = new JLabel("Apellidos:");
        lblCargo = new JLabel("Cargo:");
        lblGenero = new JLabel("Género:");
        lblSalario = new JLabel("Salario por día:");
        lblDias = new JLabel("Días trabajados:");
        lblOtros = new JLabel("Otros ingresos:");
        lblSalud = new JLabel("Pagos por salud:");
        lblPensiones = new JLabel("Aporte pensiones:");

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtSalario = new JTextField();
        txtOtros = new JTextField();
        txtSalud = new JTextField();
        txtPensiones = new JTextField();

        cmbCargo = new JComboBox<>();

        cmbCargo.addItem("DIRECTIVO");
        cmbCargo.addItem("ESTRATÉGICO");
        cmbCargo.addItem("OPERATIVO");

        rbMasculino = new JRadioButton("Masculino");
        rbFemenino = new JRadioButton("Femenino");

        grupoGenero = new ButtonGroup();

        grupoGenero.add(rbMasculino);
        grupoGenero.add(rbFemenino);

        rbMasculino.setSelected(true);

        spDias = new JSpinner(
                new SpinnerNumberModel(1, 1, 31, 1)
        );

        btnAgregar = new JButton("Agregar");
        btnLimpiar = new JButton("Limpiar");

        lblNombre.setBounds(20, 20, 130, 25);
        txtNombre.setBounds(150, 20, 210, 25);

        lblApellidos.setBounds(20, 55, 130, 25);
        txtApellidos.setBounds(150, 55, 210, 25);

        lblCargo.setBounds(20, 90, 130, 25);
        cmbCargo.setBounds(150, 90, 210, 25);

        lblGenero.setBounds(20, 125, 130, 25);
        rbMasculino.setBounds(145, 125, 100, 25);
        rbFemenino.setBounds(245, 125, 100, 25);

        lblSalario.setBounds(20, 160, 130, 25);
        txtSalario.setBounds(150, 160, 210, 25);

        lblDias.setBounds(20, 195, 130, 25);
        spDias.setBounds(150, 195, 210, 25);

        lblOtros.setBounds(20, 230, 130, 25);
        txtOtros.setBounds(150, 230, 210, 25);

        lblSalud.setBounds(20, 265, 130, 25);
        txtSalud.setBounds(150, 265, 210, 25);

        lblPensiones.setBounds(20, 300, 130, 25);
        txtPensiones.setBounds(150, 300, 210, 25);

        btnAgregar.setBounds(80, 350, 100, 35);
        btnLimpiar.setBounds(210, 350, 100, 35);

        add(lblNombre);
        add(txtNombre);

        add(lblApellidos);
        add(txtApellidos);

        add(lblCargo);
        add(cmbCargo);

        add(lblGenero);
        add(rbMasculino);
        add(rbFemenino);

        add(lblSalario);
        add(txtSalario);

        add(lblDias);
        add(spDias);

        add(lblOtros);
        add(txtOtros);

        add(lblSalud);
        add(txtSalud);

        add(lblPensiones);
        add(txtPensiones);

        add(btnAgregar);
        add(btnLimpiar);

        btnAgregar.addActionListener(this);
        btnLimpiar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == btnAgregar) {

            agregarEmpleado();
        }

        if (evento.getSource() == btnLimpiar) {

            limpiarCampos();
        }
    }

    public void agregarEmpleado() {

        try {

            String nombre = txtNombre.getText();
            String apellidos = txtApellidos.getText();

            if (nombre.isEmpty() || apellidos.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar nombre y apellidos."
                );

                return;
            }

            TipoCargo cargo;

            if (cmbCargo.getSelectedItem()
                    .equals("DIRECTIVO")) {

                cargo = TipoCargo.DIRECTIVO;

            } else if (cmbCargo.getSelectedItem()
                    .equals("ESTRATÉGICO")) {

                cargo = TipoCargo.ESTRATÉGICO;

            } else {

                cargo = TipoCargo.OPERATIVO;
            }

            TipoGenero genero;

            if (rbMasculino.isSelected()) {

                genero = TipoGenero.MASCULINO;

            } else {

                genero = TipoGenero.FEMENINO;
            }

            double salarioDia =
                    Double.parseDouble(txtSalario.getText());

            int diasTrabajados =
                    (Integer) spDias.getValue();

            double otrosIngresos =
                    Double.parseDouble(txtOtros.getText());

            double pagosSalud =
                    Double.parseDouble(txtSalud.getText());

            double aportePensiones =
                    Double.parseDouble(txtPensiones.getText());

            Empleado empleado = new Empleado(
                    nombre,
                    apellidos,
                    cargo,
                    genero,
                    salarioDia,
                    diasTrabajados,
                    otrosIngresos,
                    pagosSalud,
                    aportePensiones
            );

            empleados.agregarEmpleado(empleado);

            JOptionPane.showMessageDialog(
                    this,
                    "Empleado agregado correctamente."
            );

            limpiarCampos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Ingrese valores numéricos válidos."
            );
        }
    }

    public void limpiarCampos() {

        txtNombre.setText("");
        txtApellidos.setText("");
        txtSalario.setText("");
        txtOtros.setText("");
        txtSalud.setText("");
        txtPensiones.setText("");

        cmbCargo.setSelectedIndex(0);

        rbMasculino.setSelected(true);

        spDias.setValue(1);

        txtNombre.requestFocus();
    }
}