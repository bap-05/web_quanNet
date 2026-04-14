package nhom.bll;

import java.util.List;

import model.Room;

public interface RoomBll {
    List<Room> getAllRooms();
    Room getRoomById(String maKhu);
    boolean addRoom(Room room);
    boolean updateRoom(Room room);
    boolean deleteRoom(String maKhu);
    List<Room> searchRooms(String keyword);
} 