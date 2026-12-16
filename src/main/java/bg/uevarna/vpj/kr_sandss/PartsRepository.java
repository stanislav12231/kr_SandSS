/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bg.uevarna.vpj.kr_sandss;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author stani
 */
public class PartsRepository {
    
    private final Connection conn;
    
    public PartsRepository(Connection conn)
    {
        this.conn=conn;
    }
    
    public List<Parts> getAllParts()
    {
        List<Parts> list= new ArrayList<>();
        String sql = "select ID_part, quantity, price, name, category from parts";
        
      
        
        try(PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery())
        {
            while (rs.next())
            {
                list.add(new Parts(
                rs.getInt("ID_part"),
                rs.getInt("quantity"),
                rs.getDouble("price"),
                rs.getString("name"),
                rs.getString("category")
                ));
            }
        }
        catch(SQLException ex)
        {
            System.err.println("Грешка при зареждане на частите: " + ex.getMessage());
            
        }
        return list;
    }
    public List<Parts> getLowStockParts()
    {
        List<Parts> list = new ArrayList<>();
        String sql ="select * from parts where quantity<5";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery())
        {
            while(rs.next())
            {
                Parts p = new Parts
                       (
                               rs.getInt("ID_part"),
                rs.getInt("quantity"),
                rs.getDouble("price"),
                rs.getString("name"),
                rs.getString("category")
                        );
                list.add(p);
            }
        }
        catch(SQLException e)
        {
            System.out.println("greshka pri tyrsene na namalqvashta chast: " + e.getMessage());
        }
        return list;
    
    }
    
    
    public List<Parts> searchParts(String keyword) {
        List<Parts> list = new ArrayList<>();
        String sql = "SELECT ID_part, quantity, price, name, category FROM parts WHERE name LIKE ? OR category LIKE ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Parts(
                        rs.getInt("ID_part"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("name"),
                        rs.getString("category")
                    ));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Грешка при търсене: " + ex.getMessage());
        }
        return list;
    }
    
    public boolean addPart(String name, String category, int quantity, double price) {
        String sql = "INSERT INTO parts (name, category, quantity, price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setInt(3, quantity);
            pstmt.setDouble(4, price);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Грешка при добавяне: " + ex.getMessage());
            return false;
        }
    }
    
    public boolean updatePart(int idPart, String name, String category, int quantity, double price) {
        String sql = "UPDATE parts SET name = ?, category = ?, quantity = ?, price = ? WHERE ID_part = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, category);
            pstmt.setInt(3, quantity);
            pstmt.setDouble(4, price);
            pstmt.setInt(5, idPart);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Грешка при редакция: " + ex.getMessage());
            return false;
        }
    }
    
    public boolean deletePart(int idPart) {
        String sql = "DELETE FROM parts WHERE ID_part = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idPart);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Грешка при изтриване: " + ex.getMessage());
            return false;
        }
    }
}
