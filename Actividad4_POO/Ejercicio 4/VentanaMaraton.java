package ejercicio4;

public class VentanaMaraton extends javax.swing.JFrame {

    public VentanaMaraton() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();

        lblEquipo = new javax.swing.JLabel();
        txtEquipo = new javax.swing.JTextField();

        lblUniversidad = new javax.swing.JLabel();
        txtUniversidad = new javax.swing.JTextField();

        lblLenguaje = new javax.swing.JLabel();
        txtLenguaje = new javax.swing.JTextField();

        lblProgramador1 = new javax.swing.JLabel();
        txtNombre1 = new javax.swing.JTextField();
        txtApellido1 = new javax.swing.JTextField();

        lblProgramador2 = new javax.swing.JLabel();
        txtNombre2 = new javax.swing.JTextField();
        txtApellido2 = new javax.swing.JTextField();

        lblProgramador3 = new javax.swing.JLabel();
        txtNombre3 = new javax.swing.JTextField();
        txtApellido3 = new javax.swing.JTextField();

        btnCrear = new javax.swing.JButton();

        jScrollPane1 = new javax.swing.JScrollPane();
        txtResultado = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ejercicio 4 - Validación de campos");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitulo.setText("EQUIPO MARATÓN DE PROGRAMACIÓN");

        lblEquipo.setText("Equipo:");
        lblUniversidad.setText("Universidad:");
        lblLenguaje.setText("Lenguaje:");

        lblProgramador1.setText("Programador 1:");
        lblProgramador2.setText("Programador 2:");
        lblProgramador3.setText("Programador 3:");

        btnCrear.setText("Crear equipo");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });

        txtResultado.setColumns(20);
        txtResultado.setRows(8);
        jScrollPane1.setViewportView(txtResultado);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)

                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEquipo)
                        .addGap(20)
                        .addComponent(txtEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblUniversidad)
                        .addGap(20)
                        .addComponent(txtUniversidad, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblLenguaje)
                        .addGap(20)
                        .addComponent(txtLenguaje, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addComponent(lblProgramador1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addComponent(lblProgramador2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addComponent(lblProgramador3)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre3, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(txtApellido3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))

                    .addComponent(btnCrear)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addContainerGap(25, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo)
                .addGap(20, 20, 20)

                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEquipo)
                    .addComponent(txtEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUniversidad)
                    .addComponent(txtUniversidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLenguaje)
                    .addComponent(txtLenguaje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(15)
                .addComponent(lblProgramador1)
                .addGap(5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellido1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(10)
                .addComponent(lblProgramador2)
                .addGap(5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellido2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(10)
                .addComponent(lblProgramador3)
                .addGap(5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellido3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(15)
                .addComponent(btnCrear)
                .addGap(15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)

                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {

        try {

            String nombreEquipo = txtEquipo.getText();
            String universidad = txtUniversidad.getText();
            String lenguaje = txtLenguaje.getText();

            EquipoMaratonProgramacion.validarCampo(nombreEquipo);
            EquipoMaratonProgramacion.validarCampo(universidad);
            EquipoMaratonProgramacion.validarCampo(lenguaje);

            EquipoMaratonProgramacion equipo =
                    new EquipoMaratonProgramacion(
                            nombreEquipo,
                            universidad,
                            lenguaje
                    );

            String[] nombres = {
                txtNombre1.getText(),
                txtNombre2.getText(),
                txtNombre3.getText()
            };

            String[] apellidos = {
                txtApellido1.getText(),
                txtApellido2.getText(),
                txtApellido3.getText()
            };

            for (int i = 0; i < 3; i++) {

                EquipoMaratonProgramacion.validarCampo(nombres[i]);

                EquipoMaratonProgramacion.validarCampo(apellidos[i]);

                Programador programador =
                        new Programador(nombres[i], apellidos[i]);

                equipo.anadir(programador);
            }

            txtResultado.setText(
                    "Equipo creado correctamente.\n\n"
                    + equipo.obtenerInformacion()
            );

        } catch (Exception e) {

            txtResultado.setText(
                    "Excepción:\n" + e.getMessage()
            );
        }
    }

    private javax.swing.JButton btnCrear;
    private javax.swing.JLabel lblEquipo;
    private javax.swing.JLabel lblLenguaje;
    private javax.swing.JLabel lblProgramador1;
    private javax.swing.JLabel lblProgramador2;
    private javax.swing.JLabel lblProgramador3;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUniversidad;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtApellido1;
    private javax.swing.JTextField txtApellido2;
    private javax.swing.JTextField txtApellido3;
    private javax.swing.JTextField txtEquipo;
    private javax.swing.JTextField txtLenguaje;
    private javax.swing.JTextField txtNombre1;
    private javax.swing.JTextField txtNombre2;
    private javax.swing.JTextField txtNombre3;
    private javax.swing.JTextField txtUniversidad;
    private javax.swing.JTextArea txtResultado;
}