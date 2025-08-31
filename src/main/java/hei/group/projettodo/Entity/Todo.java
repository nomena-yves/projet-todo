package hei.group.projettodo.Entity;

import hei.group.projettodo.DatabaseConnection.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Todo {
    public void getTodo(){
        String sql="Select * from utilisateurs";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("title"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
