package view;

import controller.crudUsuarios;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import model.Conexion;

public class frmLogin extends javax.swing.JFrame {

    Conexion objConexion = new Conexion();
    crudUsuarios crudUsuario = new crudUsuarios();
    
    public frmLogin() {
        initComponents();
        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondoLogin = new javax.swing.JPanel();
        pnl2Login = new javax.swing.JPanel();
        lblCamion = new javax.swing.JLabel();
        lbl1 = new javax.swing.JLabel();
        pnl3Login = new javax.swing.JPanel();
        lblIconImg = new javax.swing.JLabel();
        lblPswrd = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        btnIngresar = new javax.swing.JButton();
        lblChangePsswrd = new javax.swing.JLabel();
        lblRegister = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlFondoLogin.setBackground(new java.awt.Color(212, 208, 254));
        pnlFondoLogin.setToolTipText("");
        pnlFondoLogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnl2Login.setBackground(new java.awt.Color(153, 119, 255));
        pnl2Login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblCamion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/entrega (1).png"))); // NOI18N
        pnl2Login.add(lblCamion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, 130, 110));

        lbl1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 36)); // NOI18N
        lbl1.setForeground(new java.awt.Color(255, 255, 255));
        lbl1.setText("Hirata");
        pnl2Login.add(lbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, -1, -1));

        pnlFondoLogin.add(pnl2Login, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 500));

        pnl3Login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblIconImg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/avatar-masculino (1).png"))); // NOI18N
        pnl3Login.add(lblIconImg, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 40, -1, -1));

        lblPswrd.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblPswrd.setText("Contraseña");
        lblPswrd.setToolTipText("");
        pnl3Login.add(lblPswrd, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        lblEmail.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblEmail.setText("Email");
        lblEmail.setToolTipText("");
        pnl3Login.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        pnl3Login.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 260, -1));

        btnIngresar.setBackground(new java.awt.Color(153, 119, 255));
        btnIngresar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        pnl3Login.add(btnIngresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 260, 30));

        lblChangePsswrd.setForeground(new java.awt.Color(153, 119, 255));
        lblChangePsswrd.setText("¿Has olvidado tu contraseña?");
        pnl3Login.add(lblChangePsswrd, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 300, -1, -1));

        lblRegister.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 12)); // NOI18N
        lblRegister.setForeground(new java.awt.Color(153, 119, 255));
        lblRegister.setText("Registrarse");
        lblRegister.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblRegisterMouseClicked(evt);
            }
        });
        pnl3Login.add(lblRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 360, -1, -1));

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 119, 255));
        jLabel3.setText("Inicio de sesión");
        pnl3Login.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 10, -1, -1));

        txtContrasena.setToolTipText("");
        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContrasenaActionPerformed(evt);
            }
        });
        pnl3Login.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 260, 20));

        pnlFondoLogin.add(pnl3Login, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 60, 340, 380));

        getContentPane().add(pnlFondoLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed

    }//GEN-LAST:event_txtEmailActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
    String email = txtEmail.getText().trim();
    String contrasena = new String(txtContrasena.getPassword()).trim();

    // Validar campos vacíos
    if (email.isEmpty() || contrasena.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Complete todos los campos.");
        return;
    }

    // Validar correo Gmail, Outlook o Hotmail
    if (!email.matches("^[A-Za-z0-9+_.-]+@(gmail\\.com|outlook\\.com|hotmail\\.com)$")) {
        JOptionPane.showMessageDialog(this,
                "Correo inválido. Solo se permiten Gmail, Outlook o Hotmail.",
                "Correo inválido",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        ResultSet resultado = crudUsuario.login(email, contrasena);

        if (resultado != null && resultado.next()) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + resultado.getString("nombre"));

            // Abrir el menú principal
            frmMenu menu = new frmMenu();
            menu.setVisible(true);
            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Correo o contraseña incorrectos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

    } catch (Exception error) {
        JOptionPane.showMessageDialog(this, "Error: " + error.getMessage());
    }

    }//GEN-LAST:event_btnIngresarActionPerformed

    private void lblRegisterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblRegisterMouseClicked
            frmRegistro registro = new frmRegistro();
            registro.setVisible(true);
            this.dispose(); // cierra el frm actual (opcional)
    }//GEN-LAST:event_lblRegisterMouseClicked

    private void txtContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContrasenaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContrasenaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(frmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lblCamion;
    private javax.swing.JLabel lblChangePsswrd;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblIconImg;
    private javax.swing.JLabel lblPswrd;
    private javax.swing.JLabel lblRegister;
    private javax.swing.JPanel pnl2Login;
    private javax.swing.JPanel pnl3Login;
    private javax.swing.JPanel pnlFondoLogin;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtEmail;
    // End of variables declaration//GEN-END:variables
}
