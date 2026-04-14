package nhom.dal.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import util.DBConnect;
import nhom.dal.RoomDal;
import model.Room;

public class RoomDalImpl implements RoomDal {
    
    @Override
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT maKhu, tenKhu, moTa FROM KhuVuc";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Room room = new Room(
                    rs.getString("maKhu"),
                    rs.getString("tenKhu"),
                    rs.getString("moTa"),
                    0,
                    "Đang hoạt động"
                );
                rooms.add(room);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phòng: " + e.getMessage());
            e.printStackTrace();
        }
        return rooms;
    }

    @Override
    public Room getRoomById(String maKhu) {
        String sql = "SELECT maKhu, tenKhu, moTa FROM KhuVuc WHERE maKhu = ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, maKhu);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Room(
                        rs.getString("maKhu"),
                        rs.getString("tenKhu"),
                        rs.getString("moTa"),
                        0,
                        "Đang hoạt động"
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy thông tin phòng: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean addRoom(Room room) {
        String sql = "INSERT INTO KhuVuc (maKhu, tenKhu, moTa) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, room.getMaKhu());
            stmt.setString(2, room.getTenKhu());
            stmt.setString(3, room.getMoTa());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm phòng: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateRoom(Room room) {
        String sql = "UPDATE KhuVuc SET tenKhu = ?, moTa = ? WHERE maKhu = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, room.getTenKhu());
            stmt.setString(2, room.getMoTa());
            stmt.setString(3, room.getMaKhu());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật phòng: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteRoom(String maKhu) {
        String sql = "DELETE FROM KhuVuc WHERE maKhu = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, maKhu);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa phòng: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Room> searchRooms(String keyword) {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT maKhu, tenKhu, moTa FROM KhuVuc " +
                    "WHERE maKhu LIKE ? OR tenKhu LIKE ? OR moTa LIKE ?";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + keyword + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            stmt.setString(3, searchPattern);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Room room = new Room(
                        rs.getString("maKhu"),
                        rs.getString("tenKhu"),
                        rs.getString("moTa"),
                        0,
                        "Đang hoạt động"
                    );
                    rooms.add(room);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm phòng: " + e.getMessage());
            e.printStackTrace();
        }
        return rooms;
    }
} 