package view;

import controller.crudUsuarios;
import javax.swing.JOptionPane;

public class frmRegistro extends javax.swing.JFrame {

    public frmRegistro() {
        initComponents();
        setSize(900, 500);
        setLocationRelativeTo(null);
    }
    
    crudUsuarios crudUsuario = new crudUsuarios();
    
    public void limpiar() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtRut.setText("");
        txtTelefono.setText("");
        txtContra.setText("");
        txtEmail.setText("");

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl3Login = new javax.swing.JPanel();
        lblPswrd = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtContra = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        btnLimpiar = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        txtTelefono = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        pnl2Login = new javax.swing.JPanel();
        lblCamion = new javax.swing.JLabel();
        lbl1 = new javax.swing.JLabel();
        txtContra2 = new javax.swing.JTextField();
        lblPswrd2 = new javax.swing.JLabel();
        lblRut = new javax.swing.JLabel();
        txtRut = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnl3Login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPswrd.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblPswrd.setText("Contraseña");
        lblPswrd.setToolTipText("");
        pnl3Login.add(lblPswrd, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 240, -1, -1));

        lblNombre.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblNombre.setText("Nombre");
        lblNombre.setToolTipText("");
        pnl3Login.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 120, -1, -1));

        txtContra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContraActionPerformed(evt);
            }
        });
        pnl3Login.add(txtContra, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 260, 260, -1));

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });
        pnl3Login.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 140, 260, -1));

        btnLimpiar.setBackground(new java.awt.Color(153, 119, 255));
        btnLimpiar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnl3Login.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, 270, 30));

        lblTitulo.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(153, 119, 255));
        lblTitulo.setText("¡Bienvenido a Hirata, registrate para comenzar!");
        pnl3Login.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 60, -1, -1));

        btnRegistrar.setBackground(new java.awt.Color(153, 119, 255));
        btnRegistrar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        btnRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        pnl3Login.add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 400, 270, 30));

        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        pnl3Login.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 200, 260, -1));

        lblTelefono.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblTelefono.setText("Telefono");
        lblTelefono.setToolTipText("");
        pnl3Login.add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, -1, -1));

        txtApellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApellidoActionPerformed(evt);
            }
        });
        pnl3Login.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 140, 260, -1));

        lblApellido.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblApellido.setText("Apellido");
        lblApellido.setToolTipText("");
        pnl3Login.add(lblApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 120, -1, -1));

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        pnl3Login.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 200, 260, -1));

        lblEmail.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblEmail.setText("Email");
        lblEmail.setToolTipText("");
        pnl3Login.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 180, -1, -1));

        pnl2Login.setBackground(new java.awt.Color(153, 119, 255));
        pnl2Login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblCamion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/entrega (1).png"))); // NOI18N
        pnl2Login.add(lblCamion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 110));

        lbl1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 36)); // NOI18N
        lbl1.setForeground(new java.awt.Color(255, 255, 255));
        lbl1.setText("Hirata");
        pnl2Login.add(lbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, -1, -1));

        pnl3Login.add(pnl2Login, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 500));

        txtContra2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContra2ActionPerformed(evt);
            }
        });
        pnl3Login.add(txtContra2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 320, 260, -1));

        lblPswrd2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblPswrd2.setText("Confirmar contraseña");
        lblPswrd2.setToolTipText("");
        pnl3Login.add(lblPswrd2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 300, -1, -1));

        lblRut.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        lblRut.setText("RUT");
        lblRut.setToolTipText("");
        pnl3Login.add(lblRut, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 240, -1, -1));

        txtRut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRutActionPerformed(evt);
            }
        });
        pnl3Login.add(txtRut, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 260, 260, -1));

        getContentPane().add(pnl3Login, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtContraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContraActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String email = txtEmail.getText().trim();
        String rut = txtRut.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String contrasena = String.valueOf(txtContra.getText());
        String contrasena2 = String.valueOf(txtContra2.getText());

        if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()
                || nombre.isEmpty() || contrasena.isEmpty() || contrasena2.isEmpty()) {

            JOptionPane.showMessageDialog(null, "Por favor completa todos los campos.");
            return;
        }

        if (!email.matches("^[A-Za-z0-9._%+-]+@(gmail\\.com|outlook\\.com|hotmail\\.com)$")) {
            JOptionPane.showMessageDialog(null,
                    "El correo debe ser Gmail, Outlook o Hotmail.");
            return;
        }

        if (!contrasena.equals(contrasena2)) {
            JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden.");
            return;
        }

        // Registrar en la BD
    try {
        crudUsuario.registrarUsuario(nombre, apellido, rut, telefono, email, contrasena);
        JOptionPane.showMessageDialog(this, "Registro exitoso.");

        // Limpiar campos
        txtNombre.setText("");
        txtApellido.setText("");
        txtEmail.setText("");
        txtContra.setText("");
        txtContra2.setText("");

    } catch (Exception e) {
    }
        crudUsuario.registrarUsuario(nombre, apellido, rut, telefono, email, contrasena);

        this.dispose();
        new frmLogin().setVisible(true);
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void txtApellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApellidoActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtContra2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContra2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContra2ActionPerformed

    private void txtRutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmRegistro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCamion;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPswrd;
    private javax.swing.JLabel lblPswrd2;
    private javax.swing.JLabel lblRut;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnl2Login;
    private javax.swing.JPanel pnl3Login;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtContra;
    private javax.swing.JTextField txtContra2;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtRut;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
