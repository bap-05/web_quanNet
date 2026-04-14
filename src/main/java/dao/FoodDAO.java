package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Food;
import util.DBConnect;

public class FoodDAO {

    public static List<Food> getAllFoods() {
        List<Food> list = new ArrayList<>();
        
        try (Connection conn = DBConnect.getConnection();
             CallableStatement stmt = conn.prepareCall("{call sp_GetAllFoods}")) {
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Food food = new Food(
                    rs.getString("maDoAn"),
                    rs.getString("tenDoAn"),
                    rs.getDouble("giaDoAn"),
                    rs.getString("tenLoaiDoAn"),
                    rs.getString("moTa")
                );
                food.setHinhAnh(rs.getString("hinhAnh"));
                list.add(food);
            }
            
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách đồ ăn: " + e.getMessage());
            e.printStackTrace();
        }
        
        return list;
    }
}