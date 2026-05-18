package View.Login;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    JLabel lbTitle = new JLabel("Login Page", SwingConstants.CENTER);
    JLabel lbUser = new JLabel("Username:");
    JLabel lbPass = new JLabel("Password:");
    public JTextField txtUser = new JTextField();
    public JPasswordField txtPass = new JPasswordField();
    public JButton btnLogin = new JButton("Login");

    public LoginView() {
        setTitle(""); 
        setSize(300, 250);
        setLayout(new GridLayout(6, 1, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        add(lbTitle);
        add(lbUser);
        add(txtUser);
        add(lbPass);
        add(txtPass);
        add(btnLogin);
        
        setLocationRelativeTo(null);
    }
    
    public String getUsername() { return txtUser.getText(); }
    public String getPassword() { return new String(txtPass.getPassword()); }
}