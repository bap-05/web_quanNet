package nhom.bll.impl;

import java.sql.SQLException;
import java.util.List;

import nhom.bll.GameBll;
import nhom.dal.GameDal;
import nhom.dal.impl.GameDalImpl;
import model.Gamee;

public class GameBllImpl implements GameBll {
    private GameDal gameDal;

    public GameBllImpl() {
        gameDal = new GameDalImpl();
    }

    @Override
    public List<Gamee> getAllGames() throws SQLException {
        return gameDal.getAllGames();
    }

    @Override
    public boolean addGame(Gamee game) throws SQLException {
        if (game.getTenGame() == null || game.getTenGame().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên game không được để trống");
        }
        if (game.getMaTheLoai() == null || game.getMaTheLoai().trim().isEmpty()) {
            throw new IllegalArgumentException("Thể loại game không được để trống");
        }
        if (game.getGiaGame() <= 0) {
            throw new IllegalArgumentException("Giá game phải lớn hơn 0");
        }
        return gameDal.addGame(game);
    }

    @Override
    public boolean updateGame(Gamee game) throws SQLException {
        if (game.getTenGame() == null || game.getTenGame().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên game không được để trống");
        }
        if (game.getMaTheLoai() == null || game.getMaTheLoai().trim().isEmpty()) {
            throw new IllegalArgumentException("Thể loại game không được để trống");
        }
        if (game.getGiaGame() <= 0) {
            throw new IllegalArgumentException("Giá game phải lớn hơn 0");
        }
        return gameDal.updateGame(game);
    }

    @Override
    public boolean deleteGame(String maGame) throws SQLException {
        if (maGame == null || maGame.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã game không được để trống");
        }
        return gameDal.deleteGame(maGame);
    }

    @Override
    public Gamee getGameById(String maGame) throws SQLException {
        if (maGame == null || maGame.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã game không được để trống");
        }
        return gameDal.getGameById(maGame);
    }

    @Override
    public List<Gamee> searchGames(String searchTerm) throws SQLException {
        // Implementation of searchGames method
        return null; // Placeholder return, actual implementation needed
    }
} 