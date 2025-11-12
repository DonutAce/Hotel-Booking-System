package group.pkg1;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Done_Booking extends javax.swing.JFrame {

    public Done_Booking() {
        setUndecorated(true);
        initComponents();
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(15);
        setBackground(new Color(0.0f, 0.0f, 0.0f, 0.0f));
        loadOrderDetails();
        loadUserDetails();
        showdate();
        pm();
        minin();
        minout();
        Timin();
        Timeout();
    }

    private void minin() {
        String selectedItem = cit3.getText();

        if (selectedItem.equals("0")) {
            cit3.setText("00");
        } else if (selectedItem.equals("1")) {
            cit3.setText("01");
        } else if (selectedItem.equals("2")) {
            cit3.setText("02");
        } else if (selectedItem.equals("3")) {
            cit3.setText("03");
        } else if (selectedItem.equals("4")) {
            cit3.setText("04");
        } else if (selectedItem.equals("5")) {
            cit3.setText("05");
        } else if (selectedItem.equals("6")) {
            cit3.setText("06");
        } else if (selectedItem.equals("6")) {
            cit3.setText("06");
        } else if (selectedItem.equals("7")) {
            cit3.setText("07");
        } else if (selectedItem.equals("8")) {
            cit3.setText("08");
        } else if (selectedItem.equals("8")) {
            cit3.setText("09");
        }
    }

    private void Timin() {
        String selectedItem = cit.getText();

        if (selectedItem.equals("1")) {
            cit.setText("01");
        } else if (selectedItem.equals("2")) {
            cit.setText("02");
        } else if (selectedItem.equals("3")) {
            cit.setText("03");
        } else if (selectedItem.equals("4")) {
            cit.setText("04");
        } else if (selectedItem.equals("5")) {
            cit.setText("05");
        } else if (selectedItem.equals("6")) {
            cit.setText("06");
        } else if (selectedItem.equals("6")) {
            cit.setText("06");
        } else if (selectedItem.equals("7")) {
            cit.setText("07");
        } else if (selectedItem.equals("8")) {
            cit.setText("08");
        } else if (selectedItem.equals("8")) {
            cit.setText("09");
        }
    }

    private void minout() {
        String selectedItem = cio2.getText();

        if (selectedItem.equals("0")) {
            cio2.setText("00");
        } else if (selectedItem.equals("1")) {
            cio2.setText("01");
        } else if (selectedItem.equals("2")) {
            cio2.setText("02");
        } else if (selectedItem.equals("3")) {
            cio2.setText("03");
        } else if (selectedItem.equals("4")) {
            cio2.setText("04");
        } else if (selectedItem.equals("5")) {
            cio2.setText("05");
        } else if (selectedItem.equals("6")) {
            cio2.setText("06");
        } else if (selectedItem.equals("6")) {
            cio2.setText("06");
        } else if (selectedItem.equals("7")) {
            cio2.setText("07");
        } else if (selectedItem.equals("8")) {
            cio2.setText("08");
        } else if (selectedItem.equals("8")) {
            cio2.setText("09");
        }
    }

    private void Timeout() {
        String selectedItem = cio1.getText();

        if (selectedItem.equals("1")) {
            cio1.setText("01");
        } else if (selectedItem.equals("2")) {
            cio1.setText("02");
        } else if (selectedItem.equals("3")) {
            cio1.setText("03");
        } else if (selectedItem.equals("4")) {
            cio1.setText("04");
        } else if (selectedItem.equals("5")) {
            cio1.setText("05");
        } else if (selectedItem.equals("6")) {
            cio1.setText("06");
        } else if (selectedItem.equals("6")) {
            cio1.setText("06");
        } else if (selectedItem.equals("7")) {
            cio1.setText("07");
        } else if (selectedItem.equals("8")) {
            cio1.setText("08");
        } else if (selectedItem.equals("8")) {
            cio1.setText("09");
        }
    }

    private void pm() {
        String selectedItem = pay.getText();

        if (selectedItem.equals("Check")) {
            idk.setText("Show the receipt to pay");
        } else if (selectedItem.equals("Gcash")) {
            idk.setText("Please make the payment first, and we will email you once it is confirmed.");
        } else if (selectedItem.equals("Paypal")) {
            idk.setText("Please make the payment first, and we will email you once it is confirmed.");
        } else if (selectedItem.equals("Paymaya")) {
            idk.setText("Please make the payment first, and we will email you once it is confirmed.");
        } else if (selectedItem.equals("BPI")) {
            idk.setText("Please make the payment first, and we will email you once it is confirmed.");
        } else if (selectedItem.equals("Crypto")) {
            idk.setText("Please make the payment first, and we will email you once it is confirmed.");
        } else {
            idk.setText("Unknown item");
        }
    }

    public void showdate() {
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("MM/dd/yyyy");
        String dat = s.format(d);
        date.setText(dat);
    }

    private void loadOrderDetails() {

        try {
            Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/room details", "root", "");
            Statement st = con.createStatement();

            String query = "SELECT Room, Guest, Price, Arrival, Departure, Payment, Message,Message,PWD_id,Senior_id,No_of_PWD,No_of_Senior,"
                    + "No_of_Kids,No_of_Adults,Hour_in,Minute_in,Time_in,Hour_out,Minute_out,Time_out FROM order_details ORDER BY id DESC LIMIT 1";
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                rm.setText(rs.getString("Room"));
                gg.setText(rs.getString("Guest"));
                pp.setText(rs.getString("Price"));
                ci.setText(rs.getString("Arrival"));
                cit.setText(rs.getString("Hour_in"));
                cit3.setText(rs.getString("Minute_in"));
                cit1.setText(rs.getString("Time_in"));
                ch.setText(rs.getString("Departure"));
                cio1.setText(rs.getString("Hour_out"));
                cio2.setText(rs.getString("Minute_out"));
                cio3.setText(rs.getString("Time_out"));
                pay.setText(rs.getString("Payment"));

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

    private void loadUserDetails() {
        try {
            Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/guest details", "root", "");
            Statement st = con.createStatement();

            String query2 = "SELECT FirstName, MiddleName, LastName, Suffix , Address, PhoneNumber, City, Province, ZipCode FROM user_details ORDER BY id DESC LIMIT 1";
            ResultSet rs2 = st.executeQuery(query2);

            if (rs2.next()) {
                fnn.setText(rs2.getString("FirstName"));
                mnn1.setText(rs2.getString("MiddleName"));
                lnn.setText(rs2.getString("LastName"));
                Sfx.setText(rs2.getString("Suffix"));
                addr.setText(rs2.getString("Address"));
                ph.setText(rs2.getString("PhoneNumber"));
                ct.setText(rs2.getString("City"));
                sp.setText(rs2.getString("Province"));
                pz.setText(rs2.getString("ZipCode"));
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "No data found in user_details", "Error", JOptionPane.ERROR_MESSAGE);
            }

            rs2.close();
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        pay = new javax.swing.JLabel();
        fnn = new javax.swing.JLabel();
        lnn = new javax.swing.JLabel();
        addr = new javax.swing.JLabel();
        ph = new javax.swing.JLabel();
        ct = new javax.swing.JLabel();
        sp = new javax.swing.JLabel();
        pz = new javax.swing.JLabel();
        rm = new javax.swing.JLabel();
        gg = new javax.swing.JLabel();
        pp = new javax.swing.JLabel();
        ci = new javax.swing.JLabel();
        ch = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        idk = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        cit = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        mnn1 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        Sfx = new javax.swing.JLabel();
        cit1 = new javax.swing.JLabel();
        cit2 = new javax.swing.JLabel();
        cit3 = new javax.swing.JLabel();
        cio1 = new javax.swing.JLabel();
        cio3 = new javax.swing.JLabel();
        cit6 = new javax.swing.JLabel();
        cio2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(1075, 873));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMinimumSize(new java.awt.Dimension(1090, 1139));
        jPanel1.setPreferredSize(new java.awt.Dimension(1090, 1322));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(204, 51, 0));
        jLabel1.setFont(new java.awt.Font("Georgia", 0, 55)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(133, 72, 54));
        jLabel1.setText("Romance Haven");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("This is your receipt");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-2, 10, 1280, -1));

        jLabel5.setBackground(new java.awt.Color(102, 102, 102));
        jLabel5.setForeground(new java.awt.Color(204, 204, 204));
        jLabel5.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1150, 1190, -1));

        jLabel19.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel19.setText("Postal / Zip Code");
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 650, -1, -1));

        jLabel21.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel21.setText("Suffix");
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, -1, -1));

        jLabel22.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel22.setText("Address");
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 450, -1, -1));

        jLabel23.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel23.setText("Phone Number");
        jPanel1.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 500, -1, -1));

        jLabel24.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel24.setText("City");
        jPanel1.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 550, -1, -1));

        jLabel25.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel25.setText("State / Province");
        jPanel1.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 600, -1, -1));

        jLabel26.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel26.setText("ROOM DETAILS");
        jPanel1.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 720, -1, -1));

        jLabel27.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel27.setText("Middle Name");
        jPanel1.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, -1, -1));

        jLabel28.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel28.setText("Room");
        jPanel1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 780, -1, -1));

        jLabel29.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel29.setText("# of Guest ");
        jPanel1.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 830, -1, -1));

        jLabel30.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel30.setText("Price");
        jPanel1.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 880, -1, -1));

        jLabel31.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel31.setText("Check-out Time");
        jPanel1.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 1080, -1, -1));

        jLabel32.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel32.setText("Check-out");
        jPanel1.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 1030, -1, -1));

        jLabel33.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel33.setText("Payment");
        jPanel1.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 1130, -1, -1));

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("Your receipt is automatically generated");
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 1210, 1270, 20));

        jLabel34.setText("This is your receipt");
        jPanel1.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        date.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        date.setForeground(new java.awt.Color(204, 204, 204));
        jPanel1.add(date, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 130, 30));

        pay.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(pay, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 1120, 260, 40));

        fnn.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(fnn, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 240, 260, 40));

        lnn.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(lnn, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 340, 260, 40));

        addr.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(addr, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 440, 260, 40));

        ph.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(ph, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 490, 260, 40));

        ct.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(ct, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 540, 260, 40));

        sp.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(sp, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 590, 260, 40));

        pz.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(pz, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 640, 260, 40));

        rm.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(rm, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 770, 260, 40));

        gg.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(gg, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 820, 260, 40));

        pp.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(pp, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 870, 260, 40));

        ci.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(ci, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 920, 260, 40));

        ch.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(ch, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 1020, 260, 40));

        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel35.setText("!!Please SCREENSHOT this receipt!!");
        jPanel1.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 1190, 1270, -1));

        jLabel36.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel36.setText("YOUR DETAILS");
        jPanel1.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, -1, -1));

        idk.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(idk, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 1260, 1270, 20));

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Go Back To Home");
        jButton1.setBorder(null);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 1300, -1, -1));

        jButton2.setBackground(new java.awt.Color(102, 102, 102));
        jButton2.setForeground(new java.awt.Color(204, 0, 0));
        jButton2.setText("SCREENSHOT");
        jButton2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 1170, 90, 10));

        jLabel4.setText("Click this to");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 1170, 70, 10));

        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel38.setText("This is proof of your transaction please show this to FRONT DESK");
        jPanel1.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 1230, 1270, -1));

        jLabel37.setBackground(new java.awt.Color(102, 102, 102));
        jLabel37.setForeground(new java.awt.Color(204, 204, 204));
        jLabel37.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 1190, -1));

        jLabel39.setBackground(new java.awt.Color(102, 102, 102));
        jLabel39.setForeground(new java.awt.Color(204, 204, 204));
        jLabel39.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, 1190, -1));

        jLabel40.setBackground(new java.awt.Color(102, 102, 102));
        jLabel40.setForeground(new java.awt.Color(204, 204, 204));
        jLabel40.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, 1190, -1));

        jLabel41.setBackground(new java.awt.Color(102, 102, 102));
        jLabel41.setForeground(new java.awt.Color(204, 204, 204));
        jLabel41.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 1190, -1));

        jLabel42.setBackground(new java.awt.Color(102, 102, 102));
        jLabel42.setForeground(new java.awt.Color(204, 204, 204));
        jLabel42.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 520, 1190, -1));

        jLabel43.setBackground(new java.awt.Color(102, 102, 102));
        jLabel43.setForeground(new java.awt.Color(204, 204, 204));
        jLabel43.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 570, 1190, -1));

        jLabel44.setBackground(new java.awt.Color(102, 102, 102));
        jLabel44.setForeground(new java.awt.Color(204, 204, 204));
        jLabel44.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 620, 1190, -1));

        jLabel45.setBackground(new java.awt.Color(102, 102, 102));
        jLabel45.setForeground(new java.awt.Color(204, 204, 204));
        jLabel45.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 670, 1190, -1));

        jLabel46.setBackground(new java.awt.Color(102, 102, 102));
        jLabel46.setForeground(new java.awt.Color(204, 204, 204));
        jLabel46.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 750, 1190, -1));

        jLabel47.setBackground(new java.awt.Color(102, 102, 102));
        jLabel47.setForeground(new java.awt.Color(204, 204, 204));
        jLabel47.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 800, 1190, -1));

        jLabel48.setBackground(new java.awt.Color(102, 102, 102));
        jLabel48.setForeground(new java.awt.Color(204, 204, 204));
        jLabel48.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 850, 1190, -1));

        jLabel49.setBackground(new java.awt.Color(102, 102, 102));
        jLabel49.setForeground(new java.awt.Color(204, 204, 204));
        jLabel49.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 900, 1190, -1));

        jLabel50.setBackground(new java.awt.Color(102, 102, 102));
        jLabel50.setForeground(new java.awt.Color(204, 204, 204));
        jLabel50.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 950, 1190, -1));

        jLabel6.setBackground(new java.awt.Color(102, 102, 102));
        jLabel6.setForeground(new java.awt.Color(204, 204, 204));
        jLabel6.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1000, 1190, -1));

        jLabel7.setBackground(new java.awt.Color(102, 102, 102));
        jLabel7.setForeground(new java.awt.Color(204, 204, 204));
        jLabel7.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1100, 1190, -1));

        jLabel51.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel51.setText("Check-in");
        jPanel1.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 930, -1, -1));

        cit.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cit, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 970, 50, 40));

        jLabel8.setBackground(new java.awt.Color(102, 102, 102));
        jLabel8.setForeground(new java.awt.Color(204, 204, 204));
        jLabel8.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1050, 1190, -1));

        jLabel9.setBackground(new java.awt.Color(102, 102, 102));
        jLabel9.setForeground(new java.awt.Color(204, 204, 204));
        jLabel9.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1050, 1190, -1));

        jLabel52.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel52.setText("Check-in Time");
        jPanel1.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 980, -1, -1));

        jLabel53.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel53.setText("First Name");
        jPanel1.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, -1, -1));

        mnn1.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(mnn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 290, 260, 40));

        jLabel54.setBackground(new java.awt.Color(102, 102, 102));
        jLabel54.setForeground(new java.awt.Color(204, 204, 204));
        jLabel54.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 420, 1190, -1));

        jLabel55.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jLabel55.setText("Last Name");
        jPanel1.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, -1, -1));

        jLabel56.setBackground(new java.awt.Color(102, 102, 102));
        jLabel56.setForeground(new java.awt.Color(204, 204, 204));
        jLabel56.setText("__________________________________________________________________________________________________________________________________________________________________________");
        jPanel1.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 1190, -1));

        Sfx.setFont(new java.awt.Font("Yu Gothic UI", 1, 14)); // NOI18N
        jPanel1.add(Sfx, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 390, 260, 40));

        cit1.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cit1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cit1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 970, 50, 40));

        cit2.setFont(new java.awt.Font("Yu Gothic UI", 1, 24)); // NOI18N
        cit2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        cit2.setText(":");
        jPanel1.add(cit2, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 970, 20, 40));

        cit3.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cit3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cit3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 970, 50, 40));

        cio1.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cio1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cio1, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 1070, 50, 40));

        cio3.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cio3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cio3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 1070, 50, 40));

        cit6.setFont(new java.awt.Font("Yu Gothic UI", 1, 24)); // NOI18N
        cit6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        cit6.setText(":");
        jPanel1.add(cit6, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 1070, 20, 40));

        cio2.setFont(new java.awt.Font("Yu Gothic UI", 1, 16)); // NOI18N
        cio2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(cio2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 1070, 50, 40));

        jScrollPane1.setViewportView(jPanel1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1290, 850));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Home h = new Home();
        int choice = JOptionPane.showConfirmDialog(null, "You already screenshot?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            h.show();
            this.dispose();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try {

            Component view = jScrollPane1.getViewport().getView();
            BufferedImage capture = new BufferedImage(view.getWidth(), view.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = capture.createGraphics();
            view.paint(g2d);
            g2d.dispose();

            File output = new File("Receipt.png");
            ImageIO.write(capture, "png", output);
            JOptionPane.showMessageDialog(this, "Screenshot saved : " + output.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(Done_Booking.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Done_Booking.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Done_Booking.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Done_Booking.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Done_Booking().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Sfx;
    private javax.swing.JLabel addr;
    private javax.swing.JLabel ch;
    private javax.swing.JLabel ci;
    private javax.swing.JLabel cio1;
    private javax.swing.JLabel cio2;
    private javax.swing.JLabel cio3;
    private javax.swing.JLabel cit;
    private javax.swing.JLabel cit1;
    private javax.swing.JLabel cit2;
    private javax.swing.JLabel cit3;
    private javax.swing.JLabel cit6;
    private javax.swing.JLabel ct;
    private javax.swing.JLabel date;
    private javax.swing.JLabel fnn;
    private javax.swing.JLabel gg;
    private javax.swing.JLabel idk;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lnn;
    private javax.swing.JLabel mnn1;
    private javax.swing.JLabel pay;
    private javax.swing.JLabel ph;
    private javax.swing.JLabel pp;
    private javax.swing.JLabel pz;
    private javax.swing.JLabel rm;
    private javax.swing.JLabel sp;
    // End of variables declaration//GEN-END:variables
}
