package actividad6;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class VentanaCRUD extends JFrame {

    private GestorCalificaciones gestor;

    private JTextField txtNombre;
    private JTextField txtMateria;
    private JTextField txtCalificacion;

    private JButton btnCreate;
    private JButton btnRead;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnLimpiar;

    private JTable tabla;
    private DefaultTableModel modelo;

    private int idSeleccionado = -1;

    public VentanaCRUD() {

        gestor = new GestorCalificaciones();

        iniciarComponentes();

        setTitle("Sistema de Registro de Calificaciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 550);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(750, 480));

        cargarTabla();
    }

    private void iniciarComponentes() {

        setLayout(new BorderLayout(10, 10));

        // Título principal
        JLabel lblTitulo = new JLabel(
                "REGISTRO DE CALIFICACIONES",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel panelTitulo = new JPanel();
        panelTitulo.add(lblTitulo);

        add(panelTitulo, BorderLayout.NORTH);

        // Panel de ingreso de datos
        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder("Datos del estudiante")
        );

        panelFormulario.add(new JLabel("Nombre del estudiante:"));

        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Materia:"));

        txtMateria = new JTextField();
        panelFormulario.add(txtMateria);

        panelFormulario.add(new JLabel("Calificación (0.0 - 5.0):"));

        txtCalificacion = new JTextField();
        panelFormulario.add(txtCalificacion);

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 5, 10, 10));

        btnCreate = new JButton("Create");
        btnRead = new JButton("Read");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnCreate);
        panelBotones.add(btnRead);
        panelBotones.add(btnUpdate);
        panelBotones.add(btnDelete);
        panelBotones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));

        panelSuperior.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );

        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.CENTER);

        // Tabla de calificaciones
        modelo = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Estudiante",
                    "Materia",
                    "Calificación"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabla.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabla);

        scroll.setBorder(
                BorderFactory.createTitledBorder("Registros guardados")
        );

        add(scroll, BorderLayout.SOUTH);

        // Eventos de los botones
        btnCreate.addActionListener(e -> crear());

        btnRead.addActionListener(e -> cargarTabla());

        btnUpdate.addActionListener(e -> actualizar());

        btnDelete.addActionListener(e -> eliminar());

        btnLimpiar.addActionListener(e -> limpiarCampos());

        // Seleccionar un registro de la tabla
        tabla.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow() != -1) {

                seleccionarRegistro();
            }
        });

        // Ajustar espacio de la tabla
        scroll.setPreferredSize(new Dimension(800, 240));
    }

    // CREATE: registrar una nueva calificación
    private void crear() {

        try {

            String nombre = txtNombre.getText();
            String materia = txtMateria.getText();

            double nota = obtenerNota();

            gestor.crearCalificacion(nombre, materia, nota);

            JOptionPane.showMessageDialog(
                    this,
                    "Calificación registrada correctamente."
            );

            limpiarCampos();
            cargarTabla();

        } catch (NumberFormatException e) {

            mostrarMensaje("Ingrese una calificación numérica válida.");

        } catch (IllegalArgumentException e) {

            mostrarMensaje(e.getMessage());

        } catch (IOException e) {

            mostrarMensaje("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // READ: mostrar los registros guardados
    private void cargarTabla() {

        try {

            modelo.setRowCount(0);

            List<Calificacion> lista =
                    gestor.leerCalificaciones();

            for (Calificacion calificacion : lista) {

                modelo.addRow(new Object[]{
                    calificacion.getId(),
                    calificacion.getNombreEstudiante(),
                    calificacion.getMateria(),
                    calificacion.getCalificacion()
                });
            }

        } catch (IOException e) {

            mostrarMensaje("Error al leer el archivo: " + e.getMessage());
        }
    }

    // UPDATE: modificar un registro seleccionado
    private void actualizar() {

        if (idSeleccionado == -1) {

            mostrarMensaje("Seleccione un registro de la tabla.");

            return;
        }

        try {

            String nombre = txtNombre.getText();
            String materia = txtMateria.getText();

            double nota = obtenerNota();

            boolean actualizado =
                    gestor.actualizarCalificacion(
                            idSeleccionado,
                            nombre,
                            materia,
                            nota
                    );

            if (actualizado) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registro actualizado correctamente."
                );

                limpiarCampos();
                cargarTabla();

            } else {

                mostrarMensaje("No se encontró el registro.");
            }

        } catch (NumberFormatException e) {

            mostrarMensaje("Ingrese una calificación numérica válida.");

        } catch (IllegalArgumentException e) {

            mostrarMensaje(e.getMessage());

        } catch (IOException e) {

            mostrarMensaje("Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE: eliminar un registro seleccionado
    private void eliminar() {

        if (idSeleccionado == -1) {

            mostrarMensaje("Seleccione un registro de la tabla.");

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar este registro?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            try {

                boolean eliminado =
                        gestor.eliminarCalificacion(idSeleccionado);

                if (eliminado) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Registro eliminado correctamente."
                    );

                    limpiarCampos();
                    cargarTabla();

                } else {

                    mostrarMensaje("No se encontró el registro.");
                }

            } catch (IOException e) {

                mostrarMensaje("Error al eliminar: " + e.getMessage());
            }
        }
    }

    // Cargar los datos de la fila seleccionada en los campos
    private void seleccionarRegistro() {

        int fila = tabla.getSelectedRow();

        if (fila != -1) {

            idSeleccionado =
                    Integer.parseInt(
                            modelo.getValueAt(fila, 0).toString()
                    );

            txtNombre.setText(
                    modelo.getValueAt(fila, 1).toString()
            );

            txtMateria.setText(
                    modelo.getValueAt(fila, 2).toString()
            );

            txtCalificacion.setText(
                    modelo.getValueAt(fila, 3).toString()
            );
        }
    }

    // Obtener y convertir la calificación
    private double obtenerNota() {

        String texto = txtCalificacion.getText()
                .trim()
                .replace(",", ".");

        if (!texto.matches("\\d+(\\.\\d)?")) {

            throw new NumberFormatException();
        }

        double nota = Double.parseDouble(texto);

        if (nota < 0 || nota > 5) {

            throw new IllegalArgumentException(
                    "La calificación debe estar entre 0.0 y 5.0."
            );
        }

        return nota;
    }

    // Limpiar los campos
    private void limpiarCampos() {

        txtNombre.setText("");
        txtMateria.setText("");
        txtCalificacion.setText("");

        idSeleccionado = -1;

        tabla.clearSelection();

        txtNombre.requestFocus();
    }

    // Mostrar mensajes
    private void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}