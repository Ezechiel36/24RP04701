// SECTION A,Question 2

import java.awt.*;
import java.awt.event.*;

public class Navigation extends Frame {

    private Panel center; // main panel for dynamic content

    public Navigation() {
        setLayout(new BorderLayout()); // ensure BorderLayout works

        // ===== MENU BAR =====
        MenuBar menuBar = new MenuBar();

        Menu page = new Menu("Pages");
        page.setFont(new Font("Arial", Font.BOLD, 12));

        Menu edit = new Menu("Edit");
        edit.setFont(new Font("Arial", Font.BOLD, 12));

        Menu help = new Menu("Help");
        help.setFont(new Font("Arial", Font.BOLD, 12));

        MenuItem start = new MenuItem("Login");
        MenuItem about = new MenuItem("Student");

        page.add(start);
        page.add(about);

        menuBar.add(page);
        menuBar.add(edit);
        menuBar.add(help);
        setMenuBar(menuBar);

        // ===== PANELS =====
        Panel north = new Panel();
        center = new Panel();
        Panel east = new Panel();
        Panel west = new Panel();
        Panel south = new Panel();

        // ===== NORTH PANEL =====
        north.setBackground(Color.blue);
        Label now = new Label("SIMPLE JAVA AWT LAYOUT", Label.CENTER);
        now.setForeground(Color.white);
        now.setFont(new Font("Arial", Font.BOLD, 12));
        north.setLayout(new BorderLayout());
        north.add(now, BorderLayout.CENTER);
        north.setPreferredSize(new Dimension(400, 30));

        // ===== EAST/WEST/SOUTH PANELS =====
        east.setBackground(Color.cyan);
        west.setBackground(Color.cyan);
        east.setPreferredSize(new Dimension(50, 400));
        west.setPreferredSize(new Dimension(50, 400));



        // ===== ADD PANELS TO FRAME =====
        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(east, BorderLayout.EAST);
        add(west, BorderLayout.WEST);


        // ===== LOAD DEFAULT LOGIN PAGE =====
        showLoginPage();

        // ===== MENU ACTIONS =====
        start.addActionListener(e -> showLoginPage());
        about.addActionListener(e -> showStudentPage());

        // ===== WINDOW CLOSE =====
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        // ===== FRAME SETTINGS =====
        setTitle("Student Navigation - 24RP04701");
        setSize(500, 400);
        setVisible(true);
    }

    // ===== LOGIN PAGE =====
    private void showLoginPage() {
        center.removeAll();
        center.setLayout(null);
        center.setBackground(Color.white);

        Label time = new Label("LOGIN PAGE");
        Label lbUser = new Label("Username");
        Label lbPass = new Label("Password");
        TextField txtUser = new TextField();
        TextField txtPass = new TextField();
        Button btnLogin = new Button("Login");
        btnLogin.setBackground(Color.CYAN);

        // Positions
        time.setBounds(150, 50, 200, 20);
        lbUser.setBounds(100, 100, 80, 20);
        lbPass.setBounds(100, 130, 80, 20);
        txtUser.setBounds(190, 100, 120, 25);
        txtPass.setBounds(190, 130, 120, 25);
        btnLogin.setBounds(200, 180, 70, 25);

        // Add components
        center.add(time);
        center.add(lbUser);
        center.add(lbPass);
        center.add(txtUser);
        center.add(txtPass);
        center.add(btnLogin);

        center.validate();
        center.repaint();
    }

    // ===== STUDENT PAGE =====
    private void showStudentPage() {
        center.removeAll();
        center.setLayout(new GridLayout(2, 1, 0, 5)); // 2 rows, vertical spacing
        center.setBackground(Color.white);

        Label lblTitle = new Label("STUDENT INFORMATION", Label.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 12));
        lblTitle.setForeground(Color.black);

        Label lblInfo = new Label("Full Name: UKWISHAKA EZECHIEL | Reg No: 2025-ICT-045", Label.CENTER);
        lblInfo.setFont(new Font("Arial", Font.BOLD, 12));
        lblInfo.setForeground(Color.BLUE);

        center.add(lblTitle);
        center.add(lblInfo);

        center.validate();
        center.repaint();
    }

    // ===== MAIN METHOD =====
    public static void main(String[] args) {
        new Navigation();
    }
}
