package nhom.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import nhom.gui.KHACHHANG_VIEW.LoginFrame;
import nhom.gui.forms.LoginGui;
import nhom.gui.forms.LoginGui.LoginListener;
import nhom.bll.ComputerBll;
import nhom.bll.GameBll;
import nhom.bll.impl.ComputerBllImpl;
import nhom.bll.impl.GameBllImpl;

public class Launcher extends JFrame {
    private JButton btnAdmin;
    private JButton btnCustomer;
    private JButton btnWeb;
    
    public Launcher() {
        initComponents();
    }
    
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("NET GAMER - Launcher");
        setResizable(false);
        
        // Tạo panel chính với GridBagLayout
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(32, 33, 35));
        
        // Tạo constraints cho GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Tạo label tiêu đề
        JLabel titleLabel = new JLabel("NET GAMER", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        mainPanel.add(titleLabel, gbc);
        
        // Tạo các nút
        btnAdmin = createStyledButton("Quản lý (Admin/Nhân viên)");
        btnCustomer = createStyledButton("Khách hàng (Desktop)");
        btnWeb = createStyledButton("Website");
        
        // Thêm các nút vào panel
        mainPanel.add(btnAdmin, gbc);
        mainPanel.add(btnCustomer, gbc);
        mainPanel.add(btnWeb, gbc);
        
        // Thêm sự kiện cho các nút
        btnAdmin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAdminInterface();
            }
        });
        
        btnCustomer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openCustomerInterface();
            }
        });
        
        btnWeb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openWebInterface();
            }
        });
        
        // Cài đặt frame
        getContentPane().add(mainPanel);
        setPreferredSize(new Dimension(400, 300));
        pack();
        setLocationRelativeTo(null);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(new Color(59, 130, 246));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(300, 40));
        
        // Thêm hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(29, 78, 216));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(59, 130, 246));
            }
        });
        
        return button;
    }
    
    private void openAdminInterface() {
        JFrame frame = new JFrame("Đăng nhập quản lý");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        LoginGui loginGui = new LoginGui(new LoginListener() {
            @Override
            public void onLoginSuccess(String maNhanVien, String tenNhanVien, String loaiNhanVien) {
                frame.dispose(); // Đóng cửa sổ đăng nhập
                dispose(); // Đóng launcher
                
                // Mở giao diện admin
                java.awt.EventQueue.invokeLater(new Runnable() {
                    public void run() {
                        ComputerBll computerBll = new ComputerBllImpl();
                        GameBll gameBll = new GameBllImpl();
                        MainFrame mainFrame = new MainFrame(computerBll, gameBll, maNhanVien, tenNhanVien, loaiNhanVien);
                        mainFrame.setVisible(true);
                    }
                });
            }

            @Override
            public void onLoginFailed(String message) {
                JOptionPane.showMessageDialog(frame, message, "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
            }

            @Override
            public void onRegisterClicked() {
                // Không cần xử lý đăng ký ở đây
            }
        });
        
        frame.add(loginGui);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        this.setVisible(false);
    }
    
    private void openCustomerInterface() {
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setVisible(true);
        this.dispose();
    }
    
    private void openWebInterface() {
        try {
            // Kiểm tra xem Tomcat đã chạy chưa
            boolean isTomcatRunning = false;
            try {
                java.net.Socket socket = new java.net.Socket("localhost", 8080);
                socket.close();
                isTomcatRunning = true;
            } catch (Exception e) {
                // Tomcat chưa chạy
            }

            if (!isTomcatRunning) {
                // Hiển thị thông báo
                int choice = JOptionPane.showConfirmDialog(this,
                    "Web server chưa được khởi động. Bạn có muốn khởi động ngay?",
                    "Khởi động Web Server",
                    JOptionPane.YES_NO_OPTION);
                
                if (choice == JOptionPane.YES_OPTION) {
                    // Tìm đường dẫn đến Tomcat
                    String tomcatPath = System.getenv("CATALINA_HOME");
                    if (tomcatPath == null || tomcatPath.isEmpty()) {
                        JOptionPane.showMessageDialog(this,
                            "Không tìm thấy Tomcat. Vui lòng cài đặt Tomcat và thiết lập biến môi trường CATALINA_HOME.",
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Khởi động Tomcat
                    ProcessBuilder pb = new ProcessBuilder(
                        tomcatPath + "/bin/startup.bat"
                    );
                    pb.start();

                    // Chờ Tomcat khởi động
                    JOptionPane.showMessageDialog(this,
                        "Đang khởi động web server, vui lòng đợi trong giây lát...",
                        "Khởi động",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    // Chờ tối đa 30 giây
                    for (int i = 0; i < 30; i++) {
                        try {
                            java.net.Socket socket = new java.net.Socket("localhost", 8080);
                            socket.close();
                            break;
                        } catch (Exception e) {
                            Thread.sleep(1000);
                        }
                    }
                } else {
                    return;
                }
            }

            // Mở trình duyệt mặc định với URL của web app
            Desktop.getDesktop().browse(new java.net.URI("http://localhost:8080/BCCK_JAVANC_NETGAMER"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Không thể mở web app: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Launcher.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Launcher().setVisible(true);
            }
        });
    }
} 