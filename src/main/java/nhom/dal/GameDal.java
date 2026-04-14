package nhom.dal;

import java.sql.SQLException;
import java.util.List;
import model.Gamee;

public interface GameDal {
    List<Gamee> getAllGames() throws SQLException;
    boolean addGame(Gamee game) throws SQLException;
    boolean updateGame(Gamee game) throws SQLException;
    boolean deleteGame(String maGame) throws SQLException;
    Gamee getGameById(String maGame) throws SQLException;
} 