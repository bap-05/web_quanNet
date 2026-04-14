package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Game;
import util.DBConnect;

public class GameDAO {

    public static List<Game> getAllGames() {
        List<Game> list = new ArrayList<>();
        
        try (Connection conn = DBConnect.getConnection()) {
            System.out.println("Creating callable statement for sp_GetAllGames");
            try (CallableStatement stmt = conn.prepareCall("{call sp_GetAllGames}")) {
                System.out.println("Executing sp_GetAllGames query");
                ResultSet rs = stmt.executeQuery();
                
                while (rs.next()) {
                    Game game = new Game(
                        rs.getString("maGame"),
                        rs.getString("tenGame"),
                        rs.getDouble("giaGame"),
                        rs.getString("tenTheLoai"),
                        rs.getString("moTa")
                    );
                    game.setHinhAnh(rs.getString("hinhAnh"));
                    list.add(game);
                }
                System.out.println("Successfully retrieved " + list.size() + " games from database");
            }
        } catch (SQLException e) {
            System.err.println("Database error in getAllGames: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error fetching games from database: " + e.getMessage(), e);
        }
        
        return list;
    }
}