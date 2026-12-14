package bg.uevarna.vpj.kr_sandss;


import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class UserRepository {

    private final Connection conn;

    public UserRepository(Connection db) {
        this.conn = db;
    }

    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id_user"),
                    rs.getString("name"),
                    rs.getString("last_name"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("position"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            System.out.println("Грешка при вход: " + e.getMessage());
        }
        return null;
    }
}
