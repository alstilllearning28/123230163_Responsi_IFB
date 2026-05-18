package Model.User;

import Model.Connector;
import java.sql.*;

public class DAOUser implements InterfaceDAOUser {

    @Override
    public boolean checkLogin(String username, String password) {
        boolean isSuccess = false;
        try {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?;";
            
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, username);
            statement.setString(2, password);
            
            ResultSet resultSet = statement.executeQuery();
            
            if (resultSet.next()) {
                isSuccess = true;
            }
            
            statement.close();
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return isSuccess;
    }
}