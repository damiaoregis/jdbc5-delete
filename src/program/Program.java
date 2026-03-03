package program;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import db.DB;
import db.DbIntegrityException;

public class Program {
    
    public static void main(String[] args) {
        Connection conn = null;
        PreparedStatement st = null;
        String sql = "DELETE FROM department WHERE Id = ?";
        try {
          conn = DB.getConnection();
          st = conn.prepareStatement(sql);
          st.setDouble(1, 200.0);
          st.setInt(2, 2);

          int rowsAffected = st.executeUpdate();

          System.out.println("Done! Rows Affected: " + rowsAffected);
        } catch (SQLException e) {
            throw new DbIntegrityException(e.getMessage());
        } finally {
            DB.clouseStatement(st);
            DB.closeConnection();
        }
    }
}
