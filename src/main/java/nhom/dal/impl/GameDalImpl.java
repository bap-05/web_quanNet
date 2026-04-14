package nhom.dal.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Gamee;
import nhom.dal.GameDal;
import util.DBConnect;

public class GameDalImpl implements GameDal {
    @Override
    public List<Gamee> getAllGames() throws SQLException {
        List<Gamee> games = new ArrayList<>();
        String query = "SELECT g.maGame, g.tenGame, g.giaGame, g.maTheLoai, tl.TenTheLoai FROM Game g JOIN TheLoaiGame tl ON g.maTheLoai = tl.maTheLoai";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Gamee g = new Gamee();
                g.setMaGame(rs.getString("maGame"));
                g.setTenGame(rs.getString("tenGame"));
                g.setGiaGame(rs.getDouble("giaGame"));
                g.setMaTheLoai(rs.getString("maTheLoai"));
                g.setTenTheLoai(rs.getString("TenTheLoai"));
                games.add(g);
            }
        }
        return games;
    }

    @Override
    public boolean addGame(Gamee game) throws SQLException {
        String sql = "INSERT INTO Game (maGame, tenGame, maTheLoai, giaGame) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, game.getMaGame());
            ps.setString(2, game.getTenGame());
            ps.setString(3, game.getMaTheLoai());
            ps.setDouble(4, game.getGiaGame());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateGame(Gamee game) throws SQLException {
        String sql = "UPDATE Game SET tenGame = ?, maTheLoai = ?, giaGame = ? WHERE maGame = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, game.getTenGame());
            ps.setString(2, game.getMaTheLoai());
            ps.setDouble(3, game.getGiaGame());
            ps.setString(4, game.getMaGame());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteGame(String maGame) throws SQLException {
        String sql = "DELETE FROM Game WHERE maGame = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maGame);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Gamee getGameById(String maGame) throws SQLException {
        String sql = "SELECT g.maGame, g.tenGame, g.giaGame, g.maTheLoai, tl.TenTheLoai FROM Game g JOIN TheLoaiGame tl ON g.maTheLoai = tl.maTheLoai WHERE g.maGame = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maGame);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Gamee g = new Gamee();
                    g.setMaGame(rs.getString("maGame"));
                    g.setTenGame(rs.getString("tenGame"));
                    g.setGiaGame(rs.getDouble("giaGame"));
                    g.setMaTheLoai(rs.getString("maTheLoai"));
                    g.setTenTheLoai(rs.getString("TenTheLoai"));
                    return g;
                }
            }
        }
        return null;
    }
} 