package Main;

import Controller.ControllerLogin;
import View.Login.LoginView;
import Model.User.DAOUser;

public class Main {
    
    public static void main(String[] args) {
        LoginView loginView = new LoginView();
        DAOUser daoUser = new DAOUser(); 

        new ControllerLogin(loginView, daoUser);
      
        loginView.setVisible(true); 
    }
}

