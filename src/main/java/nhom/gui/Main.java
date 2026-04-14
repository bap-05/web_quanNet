package nhom.gui;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import nhom.bll.ComputerBll;
import nhom.bll.GameBll;
import nhom.bll.impl.ComputerBllImpl;
import nhom.bll.impl.GameBllImpl;
import nhom.dal.ComputerDal;
import nhom.dal.impl.ComputerDalImpl;
import nhom.gui.forms.LoginGui;

public class Main {
    public static void main(String[] args) {
        try {
            // Set Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Khởi tạo các đối tượng
            ComputerDal computerDal = new ComputerDalImpl();
            ComputerBll computerBll = new ComputerBllImpl();
            GameBll gameBll = new GameBllImpl();
            
            // Khởi tạo và hiển thị giao diện đăng nhập
            SwingUtilities.invokeLater(() -> {
                JFrame loginFrame = new JFrame("Đăng nhập");
                loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
                LoginGui loginGui = new LoginGui(new LoginGui.LoginListener() {
                    @Override
                    public void onLoginSuccess(String maNhanVien, String tenNhanVien, String loaiNhanVien) {
                        loginFrame.dispose(); // Đóng màn hình đăng nhập
                        
                        // Hiển thị giao diện chính với thông tin nhân viên
                        MainFrame mainFrame = new MainFrame(computerBll, gameBll, maNhanVien, tenNhanVien, loaiNhanVien);
                        mainFrame.setVisible(true);
                    }

                    @Override
                    public void onLoginFailed(String message) {
                        JOptionPane.showMessageDialog(loginFrame, message, "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
                    }

                    @Override
                    public void onRegisterClicked() {
                        // TODO: Xử lý đăng ký
                        JOptionPane.showMessageDialog(loginFrame, "Chức năng đăng ký đang phát triển", 
                            "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    }
                });

                loginFrame.add(loginGui);
                loginFrame.setSize(800, 500);
                loginFrame.setLocationRelativeTo(null); // Căn giữa màn hình
                loginFrame.setVisible(true);
            });
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Lỗi khởi động ứng dụng:\n" + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
} 