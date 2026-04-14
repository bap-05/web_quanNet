package nhom.bll;

import java.util.List;
import model.Computer;

public interface ComputerBll {
    List<Computer> getAllComputers();
    Computer getComputerById(String id);
    boolean updateComputerStatus(String id, String status);
    boolean addComputer(Computer computer);
    boolean deleteComputer(String id);
    boolean startComputer(String id, String username);
    boolean stopComputer(String id);
    int calculateUsedTime(String id);
    
    /**
     * Cập nhật thông tin của một máy tính trong cơ sở dữ liệu.
     * @param computer Đối tượng Computer chứa thông tin cập nhật.
     * @return true nếu cập nhật thành công, false nếu thất bại.
     */
    boolean updateComputer(Computer computer);

    /**
     * Update the used time for a computer
     * @param id Computer ID
     * @param hours Number of hours used
     * @return true if successful, false otherwise
     */
    boolean updateUsedTime(String id, double hours);
} 