/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Model.Dosen;

import Model.Connector;
import Model.Dosen.ModelDosen;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAODosen {

    public DAODosen() {
    }

    public class DAO implements InterfaceDAODosen {

    @Override
    public void insert(ModelDosen dosen) {
         try {
            String query = "INSERT INTO dosen (nama, nidn) VALUES (?, ?);";
          
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, dosen.getNama());
            statement.setString(2, dosen.getNidn());
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Input Failed: " + e.getLocalizedMessage());
        } 
     }

    @Override
    public void update(ModelDosen dosen) {
         try{
            String query = "UPDATE dosen SET nama=?, nidn=? WHERE id=?;";
     
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, dosen.getNama());
            statement.setString(2, dosen.getNidn());
            statement.setInt(4, dosen.getId());
            
            statement.executeUpdate();
            
            statement.close();
         }catch (SQLException e) {
            System.out.println("update Failed! (" + e.getMessage() + ")");
        }
    }
    

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM dosen WHERE id=?;";
            
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setInt(1, id);
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Delete Failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelDosen> getAll() {
        List<ModelDosen> listDosen = null;
       try {
            listDosen = new ArrayList<>();
            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM dosen;"; 
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {
                ModelDosen knd = new ModelDosen();
                knd.setId(resultSet.getInt("id")); 
                knd.setNama(resultSet.getString("nama")); 
                knd.setNidn(resultSet.getString("nim"));  
                
                listDosen.add(knd);
            }
            statement.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return listDosen;
    }

    @Override
    public List<ModelDosen> search(String keyword) {
        List<ModelDosen> listDosen = null;
        try {
            listDosen = new ArrayList<>();
            String query = "SELECT * FROM dosen WHERE nama LIKE ? OR nidn LIKE ;";
            
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, "%" + keyword + "%");
            statement.setString(2, "%" + keyword + "%");
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                ModelDosen knd = new ModelDosen();
              knd.setId(resultSet.getInt("id")); 
                knd.setNama(resultSet.getString("nama")); 
                knd.setNidn(resultSet.getString("nidn")); 
         
                listDosen.add(knd);
            }
            statement.close();
        } catch (SQLException e) {
            System.out.println("Search Failed: " + e.getLocalizedMessage());
        }
        return listDosen;
    }
  }
}