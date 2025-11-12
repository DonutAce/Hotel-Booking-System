package group.pkg1;

import java.awt.Color;
import javax.swing.JOptionPane;

public class AdminGoTo extends javax.swing.JFrame {

    public AdminGoTo() {
        setUndecorated(true);
        initComponents();
        setBackground(new Color(0.0f, 0.0f, 0.0f, 0.0f));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(98, 111, 71));
        jButton1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jButton1.setText("Go to ?");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 620, 160, 140));

        jButton6.setBackground(new java.awt.Color(254, 250, 224));
        jButton6.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jButton6.setText("Accounts");
        jButton6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 160, 170));

        jButton8.setBackground(new java.awt.Color(254, 250, 224));
        jButton8.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        jButton8.setText("Home");
        jButton8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 160, 170));

        jButton9.setBackground(new java.awt.Color(254, 250, 224));
        jButton9.setFont(new java.awt.Font("Dialog", 1, 30)); // NOI18N
        jButton9.setText("Booking");
        jButton9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 340, 160, 150));

        jButton10.setBackground(new java.awt.Color(254, 250, 224));
        jButton10.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jButton10.setText("Guest Details");
        jButton10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 160, 130));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 160, 760));

        jPanel3.setBackground(new java.awt.Color(98, 111, 71));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 215, 0));
        jLabel1.setFont(new java.awt.Font("Georgia", 2, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(254, 250, 224));
        jLabel1.setText("Romance Haven");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, 40));

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(254, 250, 224));
        jLabel2.setText("Admin Page");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1150, 0, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1300, 90));

        jButton2.setBackground(new java.awt.Color(211, 230, 113));
        jButton2.setFont(new java.awt.Font("Georgia", 1, 48)); // NOI18N
        jButton2.setText("HOME");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 90, 400, 230));

        jButton3.setBackground(new java.awt.Color(211, 230, 113));
        jButton3.setFont(new java.awt.Font("Georgia", 1, 48)); // NOI18N
        jButton3.setText("Login");
        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 90, 350, 230));

        jButton4.setBackground(new java.awt.Color(211, 230, 113));
        jButton4.setFont(new java.awt.Font("Georgia", 1, 32)); // NOI18N
        jButton4.setText("Create Account");
        jButton4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 90, 380, 230));

        jButton5.setBackground(new java.awt.Color(211, 230, 113));
        jButton5.setFont(new java.awt.Font("Georgia", 1, 48)); // NOI18N
        jButton5.setText("Rooms 2");
        jButton5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 320, 400, 290));

        jButton7.setBackground(new java.awt.Color(211, 230, 113));
        jButton7.setFont(new java.awt.Font("Georgia", 1, 48)); // NOI18N
        jButton7.setText("About Us");
        jButton7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 320, 350, 290));

        jButton11.setBackground(new java.awt.Color(211, 230, 113));
        jButton11.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        jButton11.setText("Rooms 1");
        jButton11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 320, 380, 290));

        jButton13.setBackground(new java.awt.Color(211, 230, 113));
        jButton13.setFont(new java.awt.Font("Georgia", 1, 28)); // NOI18N
        jButton13.setText("Customer details");
        jButton13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 610, 550, 240));

        jButton14.setBackground(new java.awt.Color(211, 230, 113));
        jButton14.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        jButton14.setText("Guest details");
        jButton14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 610, 580, 240));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1290, 850));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        AdminAccount ac = new AdminAccount();
        ac.show();
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        AdminHome ah = new AdminHome();
        ah.show();
        this.dispose();
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        AdminGuestDetails ag = new AdminGuestDetails();
        ag.show();
        this.dispose();
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
               boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof loginForm && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        loginForm lf = new loginForm();
        
        lf.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
      boolean isOpen = false;

    // Step 1: Check if createAccount is already open
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof createAccount && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        // Step 2: Dispose other open windows (e.g., LoginPage, AboutUS, etc.)
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof AboutUS || window instanceof Rooms || window instanceof Rooms2 || window instanceof Booking2 || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }

        // Step 3: Now open createAccount
        createAccount ac = new createAccount();
        ac.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
           boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof Home && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof createAccount || window instanceof AboutUS || window instanceof Rooms || window instanceof Rooms2 || window instanceof Booking2 || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }
        Home h = new Home();
        h.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
       boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof AboutUS && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof createAccount || window instanceof Rooms || window instanceof Rooms2 || window instanceof Booking2 || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }
        AboutUS au = new AboutUS();
        au.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
              boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof Rooms && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof AboutUS || window instanceof createAccount || window instanceof Rooms2 || window instanceof Booking2 || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }
        Rooms r1 = new Rooms();
        r1.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }          
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
             boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof Rooms2 && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof AboutUS || window instanceof Rooms || window instanceof createAccount || window instanceof Booking2 || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }
        Rooms2 r2 = new Rooms2();
        r2.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }         
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
               boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof Booking1 && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof AboutUS || window instanceof Rooms || window instanceof Rooms2 || window instanceof Booking2 || window instanceof createAccount) && window.isShowing()) {
                window.dispose();
            }
        }
        Booking1 b1 = new Booking1();
        b1.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
               boolean isOpen = false;
    for (java.awt.Window window : java.awt.Window.getWindows()) {
        if (window instanceof Booking2 && window.isShowing()) {
            isOpen = true;
            break;
        }
    }

    if (!isOpen) {
        for (java.awt.Window window : java.awt.Window.getWindows()) {
            if ((window instanceof loginForm || window instanceof Home || window instanceof AboutUS || window instanceof Rooms || window instanceof Rooms2 || window instanceof createAccount || window instanceof Booking1) && window.isShowing()) {
                window.dispose();
            }
        }
        Booking2 b2 = new Booking2();
        b2.setVisible(true);
    } else {
        JOptionPane.showMessageDialog(this, "The page is already open.");
    }
    }//GEN-LAST:event_jButton14ActionPerformed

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
                if ("Metal".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AdminGoTo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminGoTo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminGoTo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminGoTo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminGoTo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
