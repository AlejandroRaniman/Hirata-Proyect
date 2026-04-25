package view;

import javax.swing.JOptionPane;
import java.sql.Connection;
import model.Conexion;
import model.Camiones;

public class frmMenu extends javax.swing.JFrame {

    public frmMenu() {
        initComponents();
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
private void limpiarCampos() {
    txtUser.setText("");
    txtUser1.setText("");
    txtUser2.setText("");
    txtUser3.setText("");
    txtUser4.setText("");
    txtUser5.setText("");
    txtUser6.setText("");
    txtUser8.setText("");
    txtUser9.setText("");
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lbl1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        txtUser1 = new javax.swing.JTextField();
        lblUser1 = new javax.swing.JLabel();
        txtUser2 = new javax.swing.JTextField();
        lblUser2 = new javax.swing.JLabel();
        lblUser3 = new javax.swing.JLabel();
        txtUser3 = new javax.swing.JTextField();
        txtUser4 = new javax.swing.JTextField();
        lblUser4 = new javax.swing.JLabel();
        txtUser5 = new javax.swing.JTextField();
        lblUser8 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        lblUser6 = new javax.swing.JLabel();
        txtUser6 = new javax.swing.JTextField();
        txtUser8 = new javax.swing.JTextField();
        lblUser7 = new javax.swing.JLabel();
        txtUser9 = new javax.swing.JTextField();
        lblUser9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 250));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 119, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lbl1.setForeground(new java.awt.Color(255, 255, 255));
        lbl1.setText("Sistema de Gestión Hirata");
        jPanel2.add(lbl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 220, 30));

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Bienvenido Usuario");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 30, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/hombre.png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 20, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 70));

        jPanel3.setBackground(new java.awt.Color(212, 208, 254));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(212, 208, 254));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/engranaje.png"))); // NOI18N
        jButton1.setText("  Configuración");
        jButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 200, 35));

        jButton2.setBackground(new java.awt.Color(212, 208, 254));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/velocimetro (1).png"))); // NOI18N
        jButton2.setText("  Registro de Kilometraje");
        jButton2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 200, 35));

        jButton3.setBackground(new java.awt.Color(212, 208, 254));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/camion (1).png"))); // NOI18N
        jButton3.setText("  Camiones");
        jButton3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 200, 35));

        jButton4.setBackground(new java.awt.Color(212, 208, 254));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/mantenimiento.png"))); // NOI18N
        jButton4.setText("  Mantenimiento");
        jButton4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 200, 35));

        jButton5.setBackground(new java.awt.Color(212, 208, 254));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/advertencia.png"))); // NOI18N
        jButton5.setText("  Alertas");
        jButton5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 200, 35));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 119, 255));
        jLabel2.setText("Cerrar sesión");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 570, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 210, 630));

        jPanel4.setBackground(new java.awt.Color(212, 208, 254));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 24)); // NOI18N
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/camion-de-carga (1).png"))); // NOI18N
        jLabel4.setText("     Registrar Nuevo Camión");
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 430, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 100, 660, 80));

        lblUser.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser.setText("Conductor");
        lblUser.setToolTipText("");
        jPanel1.add(lblUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, -1, -1));

        txtUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUserActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, 590, -1));

        txtUser1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser1ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 300, 260, -1));

        lblUser1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser1.setText("Patente");
        lblUser1.setToolTipText("");
        jPanel1.add(lblUser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 270, -1, -1));

        txtUser2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser2ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 380, 260, -1));

        lblUser2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser2.setText("Kilometraje Actual");
        lblUser2.setToolTipText("");
        jPanel1.add(lblUser2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 350, -1, -1));

        lblUser3.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser3.setText("Marca y módelo");
        lblUser3.setToolTipText("");
        jPanel1.add(lblUser3, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 270, 150, -1));

        txtUser3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser3ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser3, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 300, 260, -1));

        txtUser4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser4ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser4, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 380, 260, -1));

        lblUser4.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser4.setText("Última Mantención");
        lblUser4.setToolTipText("");
        jPanel1.add(lblUser4, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 350, -1, -1));

        txtUser5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser5ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser5, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, 260, -1));

        lblUser8.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser8.setText("Año");
        lblUser8.setToolTipText("");
        jPanel1.add(lblUser8, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 500, -1, -1));

        jButton6.setBackground(new java.awt.Color(153, 119, 255));
        jButton6.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Finalizar registro");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 580, 590, -1));

        lblUser6.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser6.setText("N° Teléfono conductor");
        lblUser6.setToolTipText("");
        jPanel1.add(lblUser6, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 430, -1, -1));

        txtUser6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser6ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser6, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 460, 260, -1));

        txtUser8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser8ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser8, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 530, 260, -1));

        lblUser7.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser7.setText("Fecha de registro");
        lblUser7.setToolTipText("");
        jPanel1.add(lblUser7, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 430, -1, -1));

        txtUser9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUser9ActionPerformed(evt);
            }
        });
        jPanel1.add(txtUser9, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 530, 260, -1));

        lblUser9.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        lblUser9.setText("Peso de carga");
        lblUser9.setToolTipText("");
        jPanel1.add(lblUser9, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 500, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1000, 700));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    String patente = JOptionPane.showInputDialog(this, "Ingrese la Patente del camión:", "Registro de Recorrido", JOptionPane.QUESTION_MESSAGE);
    
    if (patente != null && !patente.trim().isEmpty()) {
        
        String kmStr = JOptionPane.showInputDialog(this, "Ingrese el NUEVO kilometraje total del camión:", "Registro de Recorrido", JOptionPane.QUESTION_MESSAGE);
        
        if (kmStr != null && !kmStr.trim().isEmpty()) {
            try {
                int nuevoKm = Integer.parseInt(kmStr);
                
                controller.crudCamiones crud = new controller.crudCamiones();
                
                boolean actualizado = crud.actualizarKilometraje(patente, nuevoKm);
                
                if (actualizado) {
                    JOptionPane.showMessageDialog(this, "Kilometraje actualizado exitosamente en el sistema.");
                    
                    java.sql.ResultSet rs = crud.buscarCamion(patente);
                    
                    if (rs != null && rs.next()) {
                        if (nuevoKm > 0 && nuevoKm % 5000 == 0) { 
                            JOptionPane.showMessageDialog(this, 
                                "El camión con patente " + patente + " ha alcanzado los " + nuevoKm + " km.\n¡REQUIERE MANTENIMIENTO PREVENTIVO!", 
                                "ALERTA DE MANTENIMIENTO HIRATA", 
                                JOptionPane.WARNING_MESSAGE);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró ningún camión registrado con la patente: " + patente, "Error de Búsqueda", JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error: El kilometraje debe ser ingresado solo con números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            } catch (java.sql.SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al procesar la alerta: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void txtUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserActionPerformed

    private void txtUser1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser1ActionPerformed

    private void txtUser2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser2ActionPerformed

    private void txtUser3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser3ActionPerformed

    private void txtUser4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser4ActionPerformed

    private void txtUser5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser5ActionPerformed

    private void txtUser6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser6ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
       if (txtUser1.getText().isEmpty() || txtUser2.getText().isEmpty() || txtUser3.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, complete los campos de Patente, Marca/Modelo y KM");
        return;
    }
    try {
        String patente = txtUser1.getText();
        String marca = txtUser3.getText();
        String modelo = "";
        int km = Integer.parseInt(txtUser2.getText());
        String fechaMantencion = txtUser4.getText();

        int anio = Integer.parseInt(txtUser8.getText());
        float peso = Float.parseFloat(txtUser9.getText());

        String estado = "activo";

        controller.crudCamiones crud = new controller.crudCamiones();

        boolean exito = crud.registrarCamion(patente, marca, modelo, anio, peso, km, fechaMantencion, estado);

        if (exito) {
            JOptionPane.showMessageDialog(this, "¡Registro completado!");
            limpiarCampos();
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Error: Año, KM y Peso deben ser números.");
    }       

    }//GEN-LAST:event_jButton6ActionPerformed

    private void txtUser8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser8ActionPerformed

    private void txtUser9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUser9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUser9ActionPerformed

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
            java.util.logging.Logger.getLogger(frmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmMenu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lbl1;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblUser1;
    private javax.swing.JLabel lblUser2;
    private javax.swing.JLabel lblUser3;
    private javax.swing.JLabel lblUser4;
    private javax.swing.JLabel lblUser6;
    private javax.swing.JLabel lblUser7;
    private javax.swing.JLabel lblUser8;
    private javax.swing.JLabel lblUser9;
    private javax.swing.JTextField txtUser;
    private javax.swing.JTextField txtUser1;
    private javax.swing.JTextField txtUser2;
    private javax.swing.JTextField txtUser3;
    private javax.swing.JTextField txtUser4;
    private javax.swing.JTextField txtUser5;
    private javax.swing.JTextField txtUser6;
    private javax.swing.JTextField txtUser8;
    private javax.swing.JTextField txtUser9;
    // End of variables declaration//GEN-END:variables
}
