/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Model.Mahasiswa;

import Model.Connector;
import Model.Mahasiswa.ModelMahasiswa;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOMahasiswa {

    public DAOMahasiswa() {
    }

    public class DAO implements InterfaceDAOMahasiswa {

    @Override
    public void insert(ModelMahasiswa mahasiswa) {
         try {
            String query = "INSERT INTO mahasiswa (nama, nim, angkatan) VALUES (?, ?, ?);";
          
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, mahasiswa.getNama());
            statement.setString(2, mahasiswa.getNim());
            statement.setString(3, mahasiswa.getAngkatan());
            
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Input Failed: " + e.getLocalizedMessage());
        } 
     }

    @Override
    public void update(ModelMahasiswa mahasiswa) {
         try{
            String query = "UPDATE mahasiswa SET nama=?, nim=?, angkatan=? WHERE id=?;";
     
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, mahasiswa.getNama());
            statement.setString(2, mahasiswa.getNim());
            statement.setString(3, mahasiswa.getAngkatan());
            statement.setInt(4, mahasiswa.getId());
            
            statement.executeUpdate();
            
            statement.close();
         }catch (SQLException e) {
            System.out.println("update Failed! (" + e.getMessage() + ")");
        }
    }
    

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM mahasiswa WHERE id=?;";
            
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
    public List<ModelMahasiswa> getAll() {
        List<ModelMahasiswa> listMahasiswa = null;
       try {
            listMahasiswa = new ArrayList<>();
            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM mahasiswa;"; 
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {
                ModelMahasiswa knd = new ModelMahasiswa();
                knd.setId(resultSet.getInt("id")); 
                knd.setNama(resultSet.getString("nama")); 
                knd.setNim(resultSet.getString("nim")); 
                knd.setAngkatan(resultSet.getString("angkatan")); 
                
                listMahasiswa.add(knd);
            }
            statement.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
        return listMahasiswa;
    }

    @Override
    public List<ModelMahasiswa> search(String keyword) {
        List<ModelMahasiswa> listMahasiswa = null;
        try {
            listMahasiswa = new ArrayList<>();
            String query = "SELECT * FROM mahasiswa WHERE nama LIKE ? OR nim LIKE ? OR angkatan LIKE? ;";
            
            PreparedStatement statement = Connector.Connect().prepareStatement(query);
            statement.setString(1, "%" + keyword + "%");
            statement.setString(2, "%" + keyword + "%");
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                ModelMahasiswa knd = new ModelMahasiswa();
              knd.setId(resultSet.getInt("id")); 
                knd.setNama(resultSet.getString("nama")); 
                knd.setNim(resultSet.getString("nim")); 
                knd.setAngkatan(resultSet.getString("angkatan")); 
                listMahasiswa.add(knd);
            }
            statement.close();
        } catch (SQLException e) {
            System.out.println("Search Failed: " + e.getLocalizedMessage());
        }
        return listMahasiswa;
    }
  }
}