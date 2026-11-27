package ejercicio5;

import javax.swing.JFileChooser;

public class VentanaArchivo extends javax.swing.JFrame {

    public VentanaArchivo() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        btnSeleccionar = new javax.swing.JButton();
        lblArchivo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtResultado = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Ejercicio 5 - Lectura de archivos");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitulo.setText("LECTURA DE ARCHIVOS");

        btnSeleccionar.setText("Seleccionar archivo");
        btnSeleccionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeleccionarActionPerformed(evt);
            }
        });

        lblArchivo.setText("Ningún archivo seleccionado");

        txtResultado.setColumns(20);
        txtResultado.setRows(10);
        jScrollPane1.setViewportView(txtResultado);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(btnSeleccionar)
                    .addComponent(lblArchivo)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitulo)
                .addGap(20, 20, 20)
                .addComponent(btnSeleccionar)
                .addGap(15, 15, 15)
                .addComponent(lblArchivo)
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnSeleccionarActionPerformed(java.awt.event.ActionEvent evt) {

        JFileChooser selector = new JFileChooser();

        int resultado =
                selector.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            String ruta =
                    selector.getSelectedFile().getAbsolutePath();

            lblArchivo.setText(
                    selector.getSelectedFile().getName()
            );

            LeerArchivo archivo =
                    new LeerArchivo();

            String contenido =
                    archivo.leer(ruta);

            txtResultado.setText(contenido);
        }
    }

    private javax.swing.JButton btnSeleccionar;
    private javax.swing.JLabel lblArchivo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtResultado;
}