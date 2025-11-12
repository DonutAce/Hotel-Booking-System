package group.pkg1;

import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.UIManager;

public class Booking2 extends javax.swing.JFrame {

    public Booking2() {
        setUndecorated(true);
        initComponents();
        setBackground(new Color(0.0f, 0.0f, 0.0f, 0.0f));
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(15);
        jPanel4.setBackground(new Color(0, 0, 0, 200));
        jPanel3.setBackground(new Color(255, 255, 255, 150));
        loadOrderDetails();
        updatePriceBasedOnLabel();
        Time();
        Timout();
        minin();
        minout();
    }

    private void minout() {
        String selectedItem = Minuteout.getText();

        if (selectedItem.equals("0")) {
            Minuteout.setText("00");
        } else if (selectedItem.equals("1")) {
            Minuteout.setText("01");
        } else if (selectedItem.equals("2")) {
            Minuteout.setText("02");
        } else if (selectedItem.equals("3")) {
            Minuteout.setText("03");
        } else if (selectedItem.equals("4")) {
            Minuteout.setText("04");
        } else if (selectedItem.equals("5")) {
            Minuteout.setText("05");
        } else if (selectedItem.equals("6")) {
            Minuteout.setText("06");
        } else if (selectedItem.equals("6")) {
            Minuteout.setText("06");
        } else if (selectedItem.equals("7")) {
            Minuteout.setText("07");
        } else if (selectedItem.equals("8")) {
            Minuteout.setText("08");
        } else if (selectedItem.equals("8")) {
            Minuteout.setText("09");
        }
    }

    private void Timout() {
        String selectedItem = Hourout.getText();

        if (selectedItem.equals("1")) {
            Hourout.setText("01");
        } else if (selectedItem.equals("2")) {
            Hourout.setText("02");
        } else if (selectedItem.equals("3")) {
            Hourin.setText("03");
        } else if (selectedItem.equals("4")) {
            Hourout.setText("04");
        } else if (selectedItem.equals("5")) {
            Hourout.setText("05");
        } else if (selectedItem.equals("6")) {
            Hourout.setText("06");
        } else if (selectedItem.equals("6")) {
            Hourout.setText("06");
        } else if (selectedItem.equals("7")) {
            Hourout.setText("07");
        } else if (selectedItem.equals("8")) {
            Hourout.setText("08");
        } else if (selectedItem.equals("8")) {
            Hourout.setText("09");
        }
    }

    private void minin() {
        String selectedItem = Minutein.getText();

        if (selectedItem.equals("0")) {
            Minutein.setText("00");
        } else if (selectedItem.equals("1")) {
            Minutein.setText("01");
        } else if (selectedItem.equals("2")) {
            Minutein.setText("02");
        } else if (selectedItem.equals("3")) {
            Minutein.setText("03");
        } else if (selectedItem.equals("4")) {
            Minutein.setText("04");
        } else if (selectedItem.equals("5")) {
            Minutein.setText("05");
        } else if (selectedItem.equals("6")) {
            Minutein.setText("06");
        } else if (selectedItem.equals("6")) {
            Minutein.setText("06");
        } else if (selectedItem.equals("7")) {
            Minutein.setText("07");
        } else if (selectedItem.equals("8")) {
            Minutein.setText("08");
        } else if (selectedItem.equals("8")) {
            Minutein.setText("09");
        }
    }

    private void Time() {
        String selectedItem = Hourin.getText();

        if (selectedItem.equals("1")) {
            Hourin.setText("01");
        } else if (selectedItem.equals("2")) {
            Hourin.setText("02");
        } else if (selectedItem.equals("3")) {
            Hourin.setText("03");
        } else if (selectedItem.equals("4")) {
            Hourin.setText("04");
        } else if (selectedItem.equals("5")) {
            Hourin.setText("05");
        } else if (selectedItem.equals("6")) {
            Hourin.setText("06");
        } else if (selectedItem.equals("6")) {
            Hourin.setText("06");
        } else if (selectedItem.equals("7")) {
            Hourin.setText("07");
        } else if (selectedItem.equals("8")) {
            Hourin.setText("08");
        } else if (selectedItem.equals("8")) {
            Hourin.setText("09");
        }
    }

    private void updatePriceBasedOnLabel() {
        String selectedItem = pay.getText();

        if (selectedItem.equals("Check")) {
            idk.setText("Show the receipt to front desk");

            jButton6.show(false);
        } else if (selectedItem.equals("Gcash")) {
            idk.setText("0910-056-9540");
        } else if (selectedItem.equals("Paypal")) {
            idk.setText("RomanceAcc@gmail.com");
        } else if (selectedItem.equals("Paymaya")) {
            idk.setText("0928-987-6543");
        } else if (selectedItem.equals("BPI")) {
            idk.setText("0123456789");
        } else if (selectedItem.equals("Crypto")) {
            idk.setText("BTC: 1C36KRYj7sQgYRX1cD1WhVp83BWpSAaaWS");
        } else {
            idk.setText("Unknown item");
        }
    }

    private void loadOrderDetails() {

        try {
            Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/room details", "root", "");
            Statement st = con.createStatement();

            String query = "SELECT Room, Guest, Price, Arrival, Departure, Payment, Hour_in, Minute_in, Time_in,Hour_out, Minute_out, Time_out FROM order_details ORDER BY id DESC LIMIT 1";
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                rooom.setText(rs.getString("Room"));
                Guuest.setText(rs.getString("Guest"));
                pricee.setText(rs.getString("Price"));
                ci.setText(rs.getString("Arrival"));
                co.setText(rs.getString("Departure"));
                pay.setText(rs.getString("Payment"));
                Hourin.setText(rs.getString("Hour_in"));
                Minutein.setText(rs.getString("Minute_in"));
                Timein.setText(rs.getString("Time_in"));
                Hourout.setText(rs.getString("Hour_out"));
                Minuteout.setText(rs.getString("Minute_out"));
                Timeout.setText(rs.getString("Time_out"));

            } else {
                JOptionPane.showMessageDialog(new JFrame(), "No data found in order_details", "Error", JOptionPane.ERROR_MESSAGE);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        pay = new javax.swing.JLabel();
        rooom = new javax.swing.JLabel();
        Guuest = new javax.swing.JLabel();
        pricee = new javax.swing.JLabel();
        ci = new javax.swing.JLabel();
        co = new javax.swing.JLabel();
        idk = new javax.swing.JLabel();
        idk1 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        Hourin = new javax.swing.JLabel();
        Minutein = new javax.swing.JLabel();
        Timein = new javax.swing.JLabel();
        Hourout = new javax.swing.JLabel();
        Minuteout = new javax.swing.JLabel();
        Timeout = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(133, 72, 54));
        jPanel1.setMinimumSize(new java.awt.Dimension(1072, 870));
        jPanel1.setPreferredSize(new java.awt.Dimension(1272, 845));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(960, 2000));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel3.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 310, 250, 40));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel3.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 160, 40));

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });
        jPanel3.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 120, 170, 40));

        jTextField4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField4KeyPressed(evt);
            }
        });
        jPanel3.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 410, 580, 40));

        jTextField6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField6ActionPerformed(evt);
            }
        });
        jTextField6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField6KeyPressed(evt);
            }
        });
        jPanel3.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 220, 250, 40));
        jPanel3.add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 250, 40));

        jLabel6.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel6.setText("First Name");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        jLabel7.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel7.setText("Middle Name");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 110, -1));

        jLabel8.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel8.setText("Phone Number");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 190, -1, -1));

        jLabel9.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel9.setText("City");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, -1, -1));

        jLabel10.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel10.setText("State / Province");
        jPanel3.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 280, -1, -1));

        jLabel11.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel11.setText("Postal / Zip Code");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, -1, -1));

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Done");
        jButton4.setBorder(null);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 510, 410, 40));

        jLabel3.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel3.setText("Guest Details");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 360, 30));
        jPanel3.add(jTextField10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 250, 40));

        jLabel16.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel16.setText("Address");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, -1, -1));

        jButton5.setBackground(new java.awt.Color(51, 153, 255));
        jButton5.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Cancel");
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 510, 460, 40));

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Check-out");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, -1, -1));

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Room");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel12.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Price");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, -1, -1));

        jLabel13.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Number Of Guest");
        jPanel4.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, -1, -1));

        jLabel14.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Check-Out Time");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 250, -1, -1));

        jLabel15.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Payment");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        pay.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        pay.setForeground(new java.awt.Color(255, 255, 255));
        pay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(pay, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 90, 30));

        rooom.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        rooom.setForeground(new java.awt.Color(255, 255, 255));
        rooom.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(rooom, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 410, 40));

        Guuest.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Guuest.setForeground(new java.awt.Color(255, 255, 255));
        Guuest.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Guuest, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 110, 40));

        pricee.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        pricee.setForeground(new java.awt.Color(255, 255, 255));
        pricee.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(pricee, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 100, 40));

        ci.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        ci.setForeground(new java.awt.Color(255, 255, 255));
        ci.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(ci, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, 110, 40));

        co.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        co.setForeground(new java.awt.Color(255, 255, 255));
        co.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(co, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 200, 100, 40));

        idk.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        idk.setForeground(new java.awt.Color(255, 255, 255));
        idk.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(idk, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 460, 20));

        idk1.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        idk1.setForeground(new java.awt.Color(255, 255, 255));
        idk1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(idk1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 380, 280, 20));

        jButton6.setBackground(new java.awt.Color(204, 204, 0));
        jButton6.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Copy");
        jButton6.setBorder(null);
        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 390, -1, -1));

        jLabel20.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Check-in");
        jPanel4.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        jLabel21.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Check-in Time");
        jPanel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, -1, -1));

        jLabel22.setBackground(new java.awt.Color(255, 255, 255));
        jLabel22.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText(":");
        jPanel4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 270, 30, 30));

        Hourin.setBackground(new java.awt.Color(255, 255, 255));
        Hourin.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Hourin.setForeground(new java.awt.Color(255, 255, 255));
        Hourin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Hourin, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 30, 30));

        Minutein.setBackground(new java.awt.Color(255, 255, 255));
        Minutein.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Minutein.setForeground(new java.awt.Color(255, 255, 255));
        Minutein.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Minutein, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 270, 30, 30));

        Timein.setBackground(new java.awt.Color(255, 255, 255));
        Timein.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Timein.setForeground(new java.awt.Color(255, 255, 255));
        Timein.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Timein, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 270, 30, 30));

        Hourout.setBackground(new java.awt.Color(255, 255, 255));
        Hourout.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Hourout.setForeground(new java.awt.Color(255, 255, 255));
        Hourout.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Hourout, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 270, 30, 30));

        Minuteout.setBackground(new java.awt.Color(255, 255, 255));
        Minuteout.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Minuteout.setForeground(new java.awt.Color(255, 255, 255));
        Minuteout.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Minuteout, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 270, 30, 30));

        Timeout.setBackground(new java.awt.Color(255, 255, 255));
        Timeout.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Timeout.setForeground(new java.awt.Color(255, 255, 255));
        Timeout.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel4.add(Timeout, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 270, 30, 30));

        jLabel29.setBackground(new java.awt.Color(255, 255, 255));
        jLabel29.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText(":");
        jPanel4.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, 30, 30));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 60, 460, 430));

        jLabel2.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Order Summary");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 20, 460, -1));

        jComboBox1.setBackground(new java.awt.Color(255, 255, 255));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "None", "II", "III", "IV", "J.D.", "Jr.", "M.Ed", "PE", "Ph.D.", "Sr." }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel3.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 120, 60, 40));

        jLabel18.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel18.setText("Suffix");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 90, -1, -1));

        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });
        jPanel3.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 120, 170, 40));

        jLabel19.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel19.setText("Last Name");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 90, 100, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 1210, 610));

        jPanel2.setBackground(new java.awt.Color(15, 17, 29));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 51, 0));
        jLabel1.setFont(new java.awt.Font("Georgia", 0, 55)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 204));
        jLabel1.setText("Romance Haven");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, -1));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Georgia", 0, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(204, 0, 0));
        jButton1.setText("Book Now!!");
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 50, 130, 40));

        jButton2.setFont(new java.awt.Font("Georgia", 0, 24)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 204));
        jButton2.setText("Home");
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 50, -1, -1));

        jButton3.setFont(new java.awt.Font("Georgia", 0, 24)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 204));
        jButton3.setText("About Us");
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 50, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1290, 130));

        jLabel17.setIcon(new javax.swing.ImageIcon("D:\\Components\\Booking Components\\bg.png")); // NOI18N
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 1290, 730));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1290, 850));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField6KeyPressed
        String num = jTextField6.getText();
        int length = num.length();

        char c = evt.getKeyChar();

        if (evt.getKeyChar() >= '0' && evt.getKeyChar() <= '9') {

            if (length < 11) {
                jTextField6.setEditable(true);
            } else {
                jTextField6.setEditable(false);
            }
        } else {
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
                jTextField6.setEditable(true);
            } else {
                jTextField6.setEditable(false);
            }
        }
    }//GEN-LAST:event_jTextField6KeyPressed

    private void jTextField4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyPressed
        String num = jTextField4.getText();
        int length = num.length();

        char c = evt.getKeyChar();

        if (evt.getKeyChar() >= '0' && evt.getKeyChar() <= '9') {

            if (length >= 4) {
                jTextField4.setEditable(false);
            } else {

            }
        } else {
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
                jTextField4.setEditable(true);
            } else {
                jTextField4.setEditable(false);
            }
        }
    }//GEN-LAST:event_jTextField4KeyPressed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        sure2 s2 = new sure2();
        String fn, mn, ln, sf, add, pn, c, sp, zc, query;

        try {
            Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/guest details", "root", "");
            Statement st = con.createStatement();

            ln = jTextField3.getText();
            mn = jTextField5.getText();
            fn = jTextField2.getText();
            add = jTextField10.getText();
            c = jTextField7.getText();
            sp = jTextField1.getText();
            UIManager.put("OptionPane.messageFont", new Font("Dialog", Font.BOLD, 20));
            UIManager.put("OptionPane.buttonFont", new Font("Dialog", Font.BOLD, 24));
            if ("".equals(fn)) {
                JOptionPane optionPane = new JOptionPane("First Name Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            } else if (!fn.matches("[a-zA-Z ]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200); 
                dialog.setVisible(true);
                jTextField2.setText("");
                return;
            }

            if ("".equals(mn)) {
                JOptionPane optionPane = new JOptionPane("Middle Name Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200); 
                dialog.setVisible(true);
                return;
            } else if (!mn.matches("[a-zA-Z ]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                jTextField5.setText("");
                return;
            }

            if ("".equals(ln)) {
                JOptionPane optionPane = new JOptionPane("Last Name Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            } else if (!ln.matches("[a-zA-Z ]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                jTextField3.setText("");
                return;
            }

            if ("".equals(add)) {
                JOptionPane optionPane = new JOptionPane("Address Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                return;
            } else if (!add.matches("[a-zA-Z0-9 #]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                jTextField10.setText("");
                return;
            }

            if ("".equals(c)) {
                JOptionPane optionPane = new JOptionPane("City Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200); 
                dialog.setVisible(true);
                return;
            } else if (!c.matches("[a-zA-Z ]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                jTextField7.setText("");
                return;
            }

            if ("".equals(sp)) {
                JOptionPane optionPane = new JOptionPane("State / Province Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200); 
                dialog.setVisible(true);
                return;
            } else if (!sp.matches("[a-zA-Z ]*")) {
                JOptionPane optionPane = new JOptionPane("No Special Characters Allowed", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                jTextField1.setText("");
                return;
            }

            if ("".equals(jTextField6.getText())) {
                JOptionPane optionPane = new JOptionPane("Phone Number Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }

            if ("".equals(jTextField4.getText())) {
                JOptionPane optionPane = new JOptionPane("Postal / Zip Code Is Required", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);  
                dialog.setVisible(true);
                return;

            } else {
                fn = jTextField2.getText();
                mn = jTextField5.getText();
                ln = jTextField3.getText();
                sf = jComboBox1.getSelectedItem().toString();
                add = jTextField10.getText();
                pn = jTextField6.getText();
                c = jTextField7.getText();
                sp = jTextField1.getText();
                zc = jTextField4.getText();
                query = "INSERT INTO user_details(FirstName,MiddleName,LastName,Suffix,Address,PhoneNumber,city,Province,ZipCode)"
                        + "VALUES('" + fn + "','" + mn + "','" + ln + "','" + sf + "','" + add + "','" + pn + "','" + c + "','" + sp + "','" + zc + "')";

                st.execute(query);
                s2.show();

            }

        } catch (Exception e) {
            System.out.println("error!" + e.getMessage());

        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Home h = new Home();
        h.show();
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        UIManager.put("OptionPane.messageFont", new Font("Dialog", Font.BOLD, 20));
        UIManager.put("OptionPane.buttonFont", new Font("Dialog", Font.BOLD, 24));
        JOptionPane optionPane = new JOptionPane("You are already on booking", JOptionPane.ERROR_MESSAGE);
        JDialog dialog = optionPane.createDialog("Error");
        dialog.setSize(400, 200);  // Set the size you want
        dialog.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Home h = new Home();
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        AboutUS au = new AboutUS();
        au.show();
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        String text = idk.getText();
        StringSelection cp = new StringSelection(text);
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        cb.setContents(cp, null);


    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed


    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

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
            java.util.logging.Logger.getLogger(Booking2.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Booking2.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Booking2.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Booking2.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Booking2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Guuest;
    private javax.swing.JLabel Hourin;
    private javax.swing.JLabel Hourout;
    private javax.swing.JLabel Minutein;
    private javax.swing.JLabel Minuteout;
    private javax.swing.JLabel Timein;
    private javax.swing.JLabel Timeout;
    private javax.swing.JLabel ci;
    private javax.swing.JLabel co;
    private javax.swing.JLabel idk;
    private javax.swing.JLabel idk1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JLabel pay;
    private javax.swing.JLabel pricee;
    private javax.swing.JLabel rooom;
    // End of variables declaration//GEN-END:variables
}
