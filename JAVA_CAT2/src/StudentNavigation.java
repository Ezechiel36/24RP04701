// SECTION B,Question 5

import java.awt.*;
import java.awt.event.*;

public class StudentNavigation extends Frame {

    private Panel center; // main panel for dynamic content
    private Panel south;  // added south panel

    // Hardcoded credentials
    private final String USERNAME = "admin";
    private final String PASSWORD = "1234";

    public StudentNavigation() {
        setLayout(new BorderLayout()); // ensure BorderLayout works

        // ===== PANELS =====
        Panel north = new Panel();
        center = new Panel();
        south = new Panel(); // new south panel
        Panel east = new Panel();
        Panel west = new Panel();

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
        south.setBackground(Color.lightGray); // set background color for south panel

        east.setPreferredSize(new Dimension(50, 400));
        west.setPreferredSize(new Dimension(50, 400));
        south.setPreferredSize(new Dimension(400, 30)); // height for south panel

        // ===== ADD PANELS TO FRAME =====
        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(east, BorderLayout.EAST);
        add(west, BorderLayout.WEST);
        add(south, BorderLayout.SOUTH);

        // ===== LOAD DEFAULT LOGIN PAGE =====
        showLoginPage();

        // ===== WINDOW CLOSE =====
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        // ===== FRAME SETTINGS =====
        setTitle("Student Navigation - 24RP04701"); // concatenated project name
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
        txtPass.setEchoChar('*'); // hide password input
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

        // ===== LOGIN ACTION =====
        btnLogin.addActionListener(e -> {
            String enteredUser = txtUser.getText();
            String enteredPass = txtPass.getText();

            if (enteredUser.equals(USERNAME) && enteredPass.equals(PASSWORD)) {
                // Correct credentials: welcome message
                showStudentPage();
                showMessage("Welcome " + enteredUser + "!");
            } else {
                // Wrong credentials: warn user
                showMessage("Incorrect username or password! Please try again.");
            }
        });

        center.validate();
        center.repaint();
    }

    // ===== STUDENT PAGE =====
    private void showStudentPage() {
        center.removeAll();
        center.setLayout(new GridLayout(2, 1, 0, 5)); // 2 rows, vertical spacing
        center.setBackground(Color.white);



        center.validate();
        center.repaint();
    }

    // ===== HELPER METHOD =====
    private void showMessage(String message) {
        Dialog dialog = new Dialog(this, "Message", true);
        dialog.setLayout(new FlowLayout());
        Label lbl = new Label(message);
        Button ok = new Button("OK");
        ok.addActionListener(e -> dialog.dispose());
        dialog.add(lbl);
        dialog.add(ok);
        dialog.setSize(300, 100);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ===== MAIN METHOD =====
    public static void main(String[] args) {
        new StudentNavigation();
    }
}
