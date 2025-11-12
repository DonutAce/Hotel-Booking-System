package group.pkg1;

import com.raven.swing.TimePicker;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import sun.swing.SwingAccessor;

public class Booking1 extends javax.swing.JFrame {

    public Booking1() {
        setUndecorated(true);
        initComponents();
        setBackground(new Color(0.0f, 0.0f, 0.0f, 0.0f));
        jPanel3.setBackground(new Color(180, 143, 132, 230));
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(15);
        rmm();

        ((JSpinner) jSpinField2.getSpinner()).setEditor(new JSpinner.NumberEditor((JSpinner) jSpinField2.getSpinner(), "00"));
        ((JSpinner.DefaultEditor) ((JSpinner) jSpinField2.getSpinner()).getEditor()).getTextField().setEditable(false);
        ((JSpinner) jSpinField3.getSpinner()).setEditor(new JSpinner.NumberEditor((JSpinner) jSpinField3.getSpinner(), "00"));
        ((JSpinner.DefaultEditor) ((JSpinner) jSpinField3.getSpinner()).getEditor()).getTextField().setEditable(false);
        ((JSpinner) jSpinField4.getSpinner()).setEditor(new JSpinner.NumberEditor((JSpinner) jSpinField4.getSpinner(), "00"));
        ((JSpinner.DefaultEditor) ((JSpinner) jSpinField4.getSpinner()).getEditor()).getTextField().setEditable(false);
        ((JSpinner) jSpinField5.getSpinner()).setEditor(new JSpinner.NumberEditor((JSpinner) jSpinField5.getSpinner(), "00"));
        ((JSpinner.DefaultEditor) ((JSpinner) jSpinField5.getSpinner()).getEditor()).getTextField().setEditable(false);

        jSpinField2.setMinimum(00);
        jSpinField2.setMaximum(12);
        jSpinField4.setMinimum(00);
        jSpinField4.setMaximum(12);
        jSpinField3.setMinimum(00);
        jSpinField3.setMaximum(59);
        jSpinField5.setMinimum(00);
        jSpinField5.setMaximum(59);
        jSpinField1.setMinimum(1);
        jSpinField1.setMaximum(9);
        jSpinField6.setMinimum(1);
        jSpinField6.setMaximum(9);
        jSpinField7.setMinimum(1);
        jSpinField7.setMaximum(9);

    }

    public void limitg() {
        // Get values from the spinners
        int val1 = (int) jSpinField1.getValue();
        int val6 = (int) jSpinField6.getValue();
        int val7 = (int) jSpinField7.getValue();
        int val8 = (int) jSpinField8.getValue();

        // Calculate the total
        int total = val1 + val6 + val7 + val8;

        // Show error message if total is 10 or more
        if (total >= 10) {
            JOptionPane.showMessageDialog(null, "Total cannot be 10 or more!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void rmm() {
        String selectedItem = jComboBox1.getSelectedItem().toString();
        int price = 0;

        if (selectedItem.equals("Single Modern Room")) {
            price = 8000;
        } else if (selectedItem.equals("Twin Modern Room")) {
            price = 11799;
        } else if (selectedItem.equals("Triple Modern Room")) {
            price = 9000;
        } else if (selectedItem.equals("Quad Modern Room")) {
            price = 10000;
        } else if (selectedItem.equals("Deluxe Twin Room")) {
            price = 20000;
        } else if (selectedItem.equals("Deluxe King Room")) {
            price = 14899;
        } else if (selectedItem.equals("Deluxe Queen Room")) {
            price = 13999;
        } else if (selectedItem.equals("Deluxe Suite Room")) {
            price = 17399;
        } else {
            jTextField5.setText("Unknown item");
            return;
        }

        Date d1 = jDateChooser2.getDate();
        Date d2 = jDateChooser1.getDate();

        if (d1 != null && d2 != null) {
            Calendar cal1 = Calendar.getInstance();
            Calendar cal2 = Calendar.getInstance();
            cal1.setTime(d1);
            cal2.setTime(d2);

            int d = 0;
            while (cal1.before(cal2)) {
                cal1.add(Calendar.DAY_OF_MONTH, 1);
                d++;
            }
            if (d > 0) {
                int totalPrice = d * price;

                boolean PWD = jCheckBox3.isSelected();
                boolean Senior = jCheckBox4.isSelected();

                if (PWD || Senior) {
                    totalPrice = (int) (totalPrice * 0.8); // 20% discount
                }
                jTextField5.setText(String.valueOf(totalPrice));

            } else {
                jTextField5.setText("Invalid dates!");
            }
        } else {
            jTextField5.setText("");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton4 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jLabel16 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jSpinField2 = new com.toedter.components.JSpinField();
        jSpinField3 = new com.toedter.components.JSpinField();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel22 = new javax.swing.JLabel();
        jSpinField4 = new com.toedter.components.JSpinField();
        jSpinField5 = new com.toedter.components.JSpinField();
        jLabel23 = new javax.swing.JLabel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox4 = new javax.swing.JCheckBox();
        jSpinField1 = new com.toedter.components.JSpinField();
        jSpinField6 = new com.toedter.components.JSpinField();
        jSpinField7 = new com.toedter.components.JSpinField();
        jTextField6 = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jCheckBox2 = new javax.swing.JCheckBox();
        jSpinField8 = new com.toedter.components.JSpinField();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(133, 72, 54));
        jPanel1.setMinimumSize(new java.awt.Dimension(1272, 1080));
        jPanel1.setPreferredSize(new java.awt.Dimension(1272, 845));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(180, 143, 132));
        jPanel3.setPreferredSize(new java.awt.Dimension(960, 2000));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        jLabel2.setText("Room Details");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 360, 30));

        jTextField5.setEditable(false);
        jTextField5.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jTextField5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 80, 170, 40));

        jTextField9.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jTextField9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTextField9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField9ActionPerformed(evt);
            }
        });
        jTextField9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField9KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField9KeyTyped(evt);
            }
        });
        jPanel3.add(jTextField9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 120, 40));

        jComboBox2.setEditable(true);
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Check", "Gcash", "Paypal", "Paymaya", "BPI", "Crypto" }));
        jComboBox2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jComboBox2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel3.add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 440, -1, -1));

        jLabel12.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel12.setText("Choose a room");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, -1, -1));

        jLabel13.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel13.setText("Total Price");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 60, 150, -1));

        jLabel14.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel14.setText("Check-out Time");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 340, 180, -1));

        jLabel17.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel17.setText("Check-out Date");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 260, 150, -1));

        jLabel18.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel18.setText("Payment");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, -1, -1));

        jLabel3.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel3.setText("Message (OPTIONAL)");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 490, -1, -1));

        jComboBox1.setFont(new java.awt.Font("Georgia", 0, 24)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Single Modern Room", "Twin Modern Room", "Triple Modern Room", "Quad Modern Room", "Deluxe Twin Room", "Deluxe King Room", "Deluxe Queen Room", "Deluxe Suite Room" }));
        jComboBox1.setLightWeightPopupEnabled(false);
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel3.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, 520, 40));

        jButton4.setBackground(new java.awt.Color(0, 0, 0));
        jButton4.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Proceed");
        jButton4.setBorder(null);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 620, 520, -1));

        jLabel15.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel15.setText("Senior Citizen ID No.");
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 210, -1, -1));

        jTextField11.setEditable(false);
        jTextField11.setBackground(new java.awt.Color(180, 143, 132));
        jTextField11.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField11.setBorder(null);
        jPanel3.add(jTextField11, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 250, 20));

        jLabel4.setBackground(new java.awt.Color(180, 143, 132));
        jLabel4.setText("1 to 9 Guest only");
        jLabel4.setOpaque(true);
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 220, 120, -1));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jTextArea1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setViewportView(jTextArea1);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 510, 480, 150));

        jDateChooser1.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                jDateChooser1PropertyChange(evt);
            }
        });
        jPanel3.add(jDateChooser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 290, 330, 40));
        jPanel3.add(jDateChooser2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, 370, 40));

        jLabel16.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel16.setText("Check-in Date");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 180, -1));

        jLabel19.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel19.setText("Minute");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 370, 50, -1));

        jSpinField2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jSpinField2MouseReleased(evt);
            }
        });
        jPanel3.add(jSpinField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 360, 40, 30));
        jPanel3.add(jSpinField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 40, 30));

        jLabel20.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel20.setText("Check-in Time");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 180, -1));

        jLabel21.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel21.setText("Hour");
        jPanel3.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, 40, -1));

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AM", "PM" }));
        jPanel3.add(jComboBox3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 360, -1, 30));

        jLabel22.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel22.setText("Minute");
        jPanel3.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 370, 50, -1));
        jPanel3.add(jSpinField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 360, 40, 30));
        jPanel3.add(jSpinField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 360, 40, 30));

        jLabel23.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel23.setText("Hour");
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 370, 40, -1));

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AM", "PM" }));
        jPanel3.add(jComboBox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 360, -1, 30));

        jLabel24.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel24.setText("Number of Guests");
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 240, -1));

        jCheckBox1.setBackground(new java.awt.Color(180, 143, 132));
        jCheckBox1.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jCheckBox1.setText("Kids");
        jCheckBox1.setBorder(null);
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 210, -1, -1));

        jCheckBox3.setBackground(new java.awt.Color(180, 143, 132));
        jCheckBox3.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jCheckBox3.setText("P.W.D");
        jCheckBox3.setBorder(null);
        jCheckBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox3ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox3, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 170, -1, -1));

        jCheckBox4.setBackground(new java.awt.Color(180, 143, 132));
        jCheckBox4.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jCheckBox4.setText("Senior Citizen");
        jCheckBox4.setBorder(null);
        jCheckBox4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox4ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox4, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 190, -1, -1));

        jSpinField1.setEnabled(false);
        jSpinField1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jSpinField1MouseReleased(evt);
            }
        });
        jSpinField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jSpinField1KeyReleased(evt);
            }
        });
        jPanel3.add(jSpinField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 205, -1, -1));

        jSpinField6.setEnabled(false);
        jSpinField6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jSpinField6MouseReleased(evt);
            }
        });
        jPanel3.add(jSpinField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 165, -1, -1));

        jSpinField7.setEnabled(false);
        jSpinField7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jSpinField7MouseReleased(evt);
            }
        });
        jPanel3.add(jSpinField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 185, -1, -1));

        jTextField6.setEditable(false);
        jTextField6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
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
        jPanel3.add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 230, 200, 20));

        jLabel25.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel25.setText("How many are with you?");
        jPanel3.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 150, 170, -1));

        jTextField7.setEditable(false);
        jTextField7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTextField7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField7ActionPerformed(evt);
            }
        });
        jTextField7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField7KeyPressed(evt);
            }
        });
        jPanel3.add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 180, 200, 20));

        jLabel26.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel26.setText("PWD ID No.");
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 160, 90, -1));

        jCheckBox2.setBackground(new java.awt.Color(180, 143, 132));
        jCheckBox2.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jCheckBox2.setText("Adults");
        jCheckBox2.setBorder(null);
        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });
        jPanel3.add(jCheckBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 230, -1, -1));

        jSpinField8.setEnabled(false);
        jSpinField8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jSpinField8MouseReleased(evt);
            }
        });
        jSpinField8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jSpinField8KeyReleased(evt);
            }
        });
        jPanel3.add(jSpinField8, new org.netbeans.lib.awtextra.AbsoluteConstraints(675, 227, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, 1190, 680));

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
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 50, 130, 40));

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
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 50, -1, -1));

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
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 50, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1290, 130));

        jLabel5.setIcon(new javax.swing.ImageIcon("D:\\Components\\Booking Components\\bg.png")); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1, 116, 1290, 740));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1290, 850));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField9KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField9KeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_jTextField9KeyTyped

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        sure s = new sure();
        String room, price, AD, dd, guest, payment, message, pd, sen, Pwmem, Semem, Kimem, Admem, HI, MI, TI, HO, MO, TO, query;

        try {
            Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/room details", "root", "");
            Statement st = con.createStatement();

            int val1 = (int) jSpinField1.getValue();
            int val6 = (int) jSpinField6.getValue();
            int val7 = (int) jSpinField7.getValue();
            int val8 = (int) jSpinField8.getValue();
            int total = val1 + val6 + val7 + val8;
            UIManager.put("OptionPane.messageFont", new Font("Dialog", Font.BOLD, 16));
            UIManager.put("OptionPane.buttonFont", new Font("Dialog", Font.BOLD, 20));
           
            if (total >= 10) {
                JOptionPane optionPane = new JOptionPane("The total number of members exceeds 9.", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }


            if (jCheckBox3.isSelected() && val6 == 0) {
                JOptionPane optionPane = new JOptionPane("Please put a valid time", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }
            if (jCheckBox4.isSelected() && val7 == 0) {
                JOptionPane optionPane = new JOptionPane("Please Count the member of Senior Citizen", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }
            if (jCheckBox1.isSelected() && val7 == 0) {
                JOptionPane optionPane = new JOptionPane("Please Count the member of Kids", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }
            if (jCheckBox2.isSelected() && val7 == 0) {
                JOptionPane optionPane = new JOptionPane("Please Count the member of Adults", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }


            if (jCheckBox3.isSelected() && jTextField7.getText().trim().isEmpty()) {
                JOptionPane optionPane = new JOptionPane("Please enter the P.W.D ID", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }
            if (jCheckBox4.isSelected() && jTextField6.getText().trim().isEmpty()) {
                JOptionPane optionPane = new JOptionPane("Please enter the Senior Citizen ID", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                return;
            }

            if ("".equals(jTextField5.getText())) {
                JOptionPane optionPane = new JOptionPane("Please put a valid time", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                
            } else if ("".equals(jTextField9.getText())) {
                JOptionPane optionPane = new JOptionPane("Please put the number of guests", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                
            } else if (jDateChooser1.getDate() == null) {
                JOptionPane optionPane = new JOptionPane("Please put the Check-Out date", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                
            } else if (jDateChooser2.getDate() == null) {
                JOptionPane optionPane = new JOptionPane("Please put the Check-In date", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                
            } else if (String.valueOf(jSpinField2.getValue()).equals("0") || String.valueOf(jSpinField2.getValue()).equals("00")) {
                JOptionPane optionPane = new JOptionPane("Please select a valid Time for Check-In.", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);
                
            } else if (String.valueOf(jSpinField4.getValue()).equals("0") || String.valueOf(jSpinField4.getValue()).equals("00")) {
                JOptionPane optionPane = new JOptionPane("Please select a valid Time for Check-Out.", JOptionPane.ERROR_MESSAGE);
                JDialog dialog = optionPane.createDialog("Error");
                dialog.setSize(400, 200);
                dialog.setVisible(true);

            } else {
                
                room = jComboBox1.getSelectedItem().toString();
                price = jTextField5.getText();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                AD = sdf.format(jDateChooser2.getDate());
                dd = sdf.format(jDateChooser1.getDate());
                guest = jTextField9.getText();
                payment = jComboBox2.getSelectedItem().toString();
                message = jTextArea1.getText();
                pd = jTextField7.getText();
                sen = jTextField6.getText();
                Pwmem = String.valueOf(jSpinField6.getValue());
                Semem = String.valueOf(jSpinField7.getValue());
                Kimem = String.valueOf(jSpinField1.getValue());
                Admem = String.valueOf(jSpinField8.getValue());
                HI = String.valueOf(jSpinField2.getValue());
                MI = String.valueOf(jSpinField3.getValue());
                TI = jComboBox3.getSelectedItem().toString();
                HO = String.valueOf(jSpinField4.getValue());
                MO = String.valueOf(jSpinField5.getValue());
                TO = jComboBox4.getSelectedItem().toString();


                query = "INSERT INTO order_details(Room,Guest,Price,Arrival,Departure,Payment,Message,PWD_id,Senior_id,No_of_PWD,No_of_Senior,"
                        + "No_of_Kids,No_of_Adults,Hour_in,Minute_in,Time_in,Hour_out,Minute_out,Time_out)"
                        + " VALUES('" + room + "','" + guest + "','" + price + "','" + AD + "','" + dd + "','" + payment + "','" + message
                        + "','" + pd + "','" + sen + "','" + Pwmem + "','" + Semem + "','" + Kimem + "','" + Admem + "','"
                        + HI + "','" + MI + "','" + TI + "','" + HO + "','" + MO + "','" + TO + "')";

                st.execute(query);

                s.setVisible(true);

            }

        } catch (Exception e) {
            System.out.println("error! " + e.getMessage());
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField9KeyPressed
        String num = jTextField9.getText();
        int length = num.length();

        char c = evt.getKeyChar();

        if (evt.getKeyChar() > +'0' && evt.getKeyChar() <= '9') {

            if (length < 1) {
                jTextField9.setEditable(true);
            } else {
                jTextField9.setEditable(false);
            }
        } else {
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
                jTextField9.setEditable(true);
            } else {
                jTextField9.setEditable(false);
            }
        }
    }//GEN-LAST:event_jTextField9KeyPressed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        rmm();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Booking1 b = new Booking1();
        b.show();
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Home h = new Home();
        h.show();
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        AboutUS au = new AboutUS();
        au.show();
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jDateChooser1PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_jDateChooser1PropertyChange
        rmm();
    }//GEN-LAST:event_jDateChooser1PropertyChange

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        if (jCheckBox1.isSelected()) {
            // Enable the JSpinner when the checkbox is selected
            jSpinField1.setEnabled(true);
        } else {
            // Disable the JSpinner when the checkbox is not selected
            jSpinField1.setEnabled(false);
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jCheckBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox3ActionPerformed
        rmm();
        if (jCheckBox3.isSelected()) {
            // Enable the JSpinner when the checkbox is selected
            jSpinField6.setEnabled(true);
            jTextField7.setEditable(true);
        } else {
            // Disable the JSpinner when the checkbox is not selected
            jSpinField6.setEnabled(false);
            jTextField7.setEditable(false);
            jTextField7.setText("");
        }
    }//GEN-LAST:event_jCheckBox3ActionPerformed

    private void jCheckBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox4ActionPerformed
        rmm();
        if (jCheckBox4.isSelected()) {
            // Enable the JSpinner when the checkbox is selected
            jSpinField7.setEnabled(true);
            jTextField6.setEditable(true);
        } else {
            // Disable the JSpinner when the checkbox is not selected
            jSpinField7.setEnabled(false);
            jTextField6.setEditable(false);
            jTextField6.setText("");
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox4ActionPerformed

    private void jSpinField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jSpinField1KeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jSpinField1KeyReleased

    private void jSpinField1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jSpinField1MouseReleased
        limitg();
        Object value = jSpinField1.getValue();

        if (value instanceof Integer) {
            int currentValue = (int) value;

            if (currentValue < 1) {
                jSpinField1.setValue(1);
            } else if (currentValue > 9) {
                jSpinField1.setValue(9);
            }
        }
    }//GEN-LAST:event_jSpinField1MouseReleased

    private void jSpinField7MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jSpinField7MouseReleased
        limitg();
        Object value = jSpinField7.getValue();

        if (value instanceof Integer) {
            int currentValue = (int) value;

            if (currentValue < 1) {
                jSpinField7.setValue(1);
            } else if (currentValue > 9) {
                jSpinField7.setValue(9);
            }
        }
    }//GEN-LAST:event_jSpinField7MouseReleased

    private void jSpinField6MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jSpinField6MouseReleased
        limitg();
        Object value = jSpinField6.getValue();

        if (value instanceof Integer) {
            int currentValue = (int) value;

            if (currentValue < 1) {
                jSpinField6.setValue(1);
            } else if (currentValue > 9) {
                jSpinField6.setValue(9);
            }
        }
    }//GEN-LAST:event_jSpinField6MouseReleased

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jTextField9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField9ActionPerformed

    private void jTextField7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField7KeyPressed
        String num = jTextField7.getText();
        int length = num.length();

        char c = evt.getKeyChar();

        if (evt.getKeyChar() >= '0' && evt.getKeyChar() <= '9') {

            if (length >= 12) {
                jTextField7.setEditable(false);
            } else {

            }
        } else {
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
                jTextField7.setEditable(true);
            } else {
                jTextField7.setEditable(false);
            }
        }
    }//GEN-LAST:event_jTextField7KeyPressed

    private void jTextField6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField6KeyPressed
        String num = jTextField6.getText();
        int length = num.length();

        char c = evt.getKeyChar();

        if (evt.getKeyChar() >= '0' && evt.getKeyChar() <= '9') {

            if (length >= 12) {
                jTextField6.setEditable(false);
            } else {

            }
        } else {
            if (evt.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode() == KeyEvent.VK_DELETE) {
                jTextField6.setEditable(true);
            } else {
                jTextField6.setEditable(false);
            }
        }
    }//GEN-LAST:event_jTextField6KeyPressed

    private void jSpinField2MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jSpinField2MouseReleased
        int value = (int) jSpinField2.getValue();
        if (value < 1)
            jSpinField2.setValue(1);
        else if (value > 12)
            jSpinField2.setValue(12);
    }//GEN-LAST:event_jSpinField2MouseReleased

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
        if (jCheckBox2.isSelected()) {
            // Enable the JSpinner when the checkbox is selected
            jSpinField8.setEnabled(true);
        } else {
            // Disable the JSpinner when the checkbox is not selected
            jSpinField8.setEnabled(false);
        }
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void jSpinField8MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jSpinField8MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jSpinField8MouseReleased

    private void jSpinField8KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jSpinField8KeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jSpinField8KeyReleased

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
            java.util.logging.Logger.getLogger(Booking1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Booking1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Booking1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Booking1.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Booking1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JCheckBox jCheckBox4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private com.toedter.components.JSpinField jSpinField1;
    private com.toedter.components.JSpinField jSpinField2;
    private com.toedter.components.JSpinField jSpinField3;
    private com.toedter.components.JSpinField jSpinField4;
    private com.toedter.components.JSpinField jSpinField5;
    private com.toedter.components.JSpinField jSpinField6;
    private com.toedter.components.JSpinField jSpinField7;
    private com.toedter.components.JSpinField jSpinField8;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
