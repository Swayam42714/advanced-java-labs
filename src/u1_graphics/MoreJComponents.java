package u1_graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MoreJComponents {
    public static void Run() {
        JFrame frame = new JFrame("Login Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 200);
        frame.setLayout(new FlowLayout());

        // Username field
        JTextField usernameField = new JTextField("Username", 10);

        // Password field with placeholder
        JPasswordField passwordField = new JPasswordField(14);
        passwordField.setEchoChar((char) 0); // show normal text initially
        passwordField.setText("password");

        // When user clicks password field, remove placeholder
        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (String.valueOf(passwordField.getPassword()).equals("password")) {
                    passwordField.setText("");
                    passwordField.setEchoChar('*'); // restore masking
                }
            }
        });

        JLabel outputLabel = new JLabel("Output will appear here");

        JButton loginButton = new JButton("Login");

        // ACCOUNT YOU WANT TO CHECK
        final String correctUsername = "admin";
        final String correctPassword = "1234";

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = usernameField.getText();
                String pass = String.valueOf(passwordField.getPassword());

                if (user.equals(correctUsername) && pass.equals(correctPassword)) {
                    outputLabel.setText("Logged in: " + user + " / " + pass);
                } else {
                    outputLabel.setText("Incorrect username or password");
                }
            }
        });

        frame.add(new JLabel("Username:"));
        frame.add(usernameField);

        frame.add(new JLabel("Password:"));
        frame.add(passwordField);

        frame.add(loginButton);
        frame.add(outputLabel);

        frame.setVisible(true);
    }
}
