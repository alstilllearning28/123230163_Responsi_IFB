package Controller;

import Model.User.DAOUser;          
import Model.User.InterfaceDAOUser; 
import View.Login.LoginView;
import View.Menu.MenuView;
import javax.swing.JOptionPane;

public class ControllerLogin {
    LoginView view;
    InterfaceDAOUser implementUser; 
    public ControllerLogin(LoginView view, DAOUser daoUser) {
        this.view = view;
        this.implementUser = new DAOUser(); 
        
        this.view.btnLogin.addActionListener(e -> {
            String user = view.getUsername();
            String pass = view.getPassword();
            
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Harap isi semua field!");
            } else {
                if (implementUser.checkLogin(user, pass)) {
                    new MenuView(user).setVisible(true);
                    view.dispose();
                } else {
                    JOptionPane.showMessageDialog(view, "Username atau Password salah!"); 
                }
            }
        });
    }
}