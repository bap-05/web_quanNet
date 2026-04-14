package nhom.dal;

import java.util.List;
import model.Computer;

public interface ComputerDal {
    List<Computer> getAllComputers();
    Computer getComputerById(String id);
    boolean updateComputerStatus(String id, String status);
    boolean addComputer(Computer computer);
    boolean deleteComputer(String id);
    
    /**
     * Cập nhật thông tin của một máy tính trong cơ sở dữ liệu.
     * @param computer Đối tượng Computer chứa thông tin cập nhật.
     * @return true nếu cập nhật thành công, false nếu thất bại.
     */
    boolean updateComputer(Computer computer);
    
    /**
     * Start using a computer with a specific user
     * @param id Computer ID
     * @param userId User ID who starts using the computer
     * @return true if successful, false otherwise
     */
    boolean startComputer(String id, String userId);
    
    /**
     * Stop using a computer and generate invoice
     * @param id Computer ID
     * @return true if successful, false otherwise
     */
    boolean stopComputer(String id);

    /**
     * Update the used time for a computer
     * @param id Computer ID
     * @param hours Number of hours used
     * @return true if successful, false otherwise
     */
    boolean updateUsedTime(String id, double hours);
} 