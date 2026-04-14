package nhom.bll.impl;

import java.util.List;
import model.Computer;
import nhom.bll.ComputerBll;
import nhom.dal.ComputerDal;
import nhom.dal.impl.ComputerDalImpl;

public class ComputerBllImpl implements ComputerBll {
    private ComputerDal computerDal;
    
    public ComputerBllImpl() {
        this.computerDal = new ComputerDalImpl();
    }
    
    @Override
    public List<Computer> getAllComputers() {
        return computerDal.getAllComputers();
    }
    
    @Override
    public Computer getComputerById(String id) {
        return computerDal.getComputerById(id);
    }
    
    @Override
    public boolean updateComputerStatus(String id, String status) {
        return computerDal.updateComputerStatus(id, status);
    }
    
    @Override
    public boolean addComputer(Computer computer) {
        return computerDal.addComputer(computer);
    }
    
    @Override
    public boolean deleteComputer(String id) {
        return computerDal.deleteComputer(id);
    }

    @Override
    public boolean updateComputer(Computer computer) {
        System.out.println("ComputerBllImpl: Calling computerDal.updateComputer for computer: " + computer.getName());
        return computerDal.updateComputer(computer);
    }

    @Override
    public boolean startComputer(String id, String username) {
        return computerDal.startComputer(id, username);
    }

    @Override
    public boolean stopComputer(String id) {
        return computerDal.stopComputer(id);
    }

    @Override
    public int calculateUsedTime(String id) {
        // TODO: Implement logic to calculate used time
        return 0; // Placeholder
    }

    @Override
    public boolean updateUsedTime(String id, double hours) {
        return computerDal.updateUsedTime(id, hours);
    }
} 