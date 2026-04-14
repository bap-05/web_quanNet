package nhom.bll.impl;

import java.util.List;
import nhom.bll.RoomBll;
import nhom.dal.RoomDal;
import nhom.dal.impl.RoomDalImpl;
import model.Room;

public class RoomBllImpl implements RoomBll {
    private RoomDal roomDal;
    
    public RoomBllImpl() {
        this.roomDal = new RoomDalImpl();
    }
    
    @Override
    public List<Room> getAllRooms() {
        return roomDal.getAllRooms();
    }
    
    @Override
    public Room getRoomById(String maKhu) {
        return roomDal.getRoomById(maKhu);
    }
    
    @Override
    public boolean addRoom(Room room) {
        return roomDal.addRoom(room);
    }
    
    @Override
    public boolean updateRoom(Room room) {
        return roomDal.updateRoom(room);
    }
    
    @Override
    public boolean deleteRoom(String maKhu) {
        return roomDal.deleteRoom(maKhu);
    }
    
    @Override
    public List<Room> searchRooms(String keyword) {
        return roomDal.searchRooms(keyword);
    }
} 