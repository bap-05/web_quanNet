package nhom.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import nhom.bll.ComputerBll;
import nhom.bll.GameBll;
import nhom.gui.forms.ChangePasswordGui;
import nhom.gui.forms.ComputerStatusGui;
import nhom.gui.forms.CustomerListGui;
import nhom.gui.forms.GameListGui;
import nhom.gui.forms.InvoiceExportGui;
import nhom.gui.forms.PersonalInfoGui;
import nhom.gui.forms.RoomComputersGui;
import nhom.gui.forms.RoomListGui;

public class MainFrame extends JFrame {
    private ComputerBll computerBll;
    private GameBll gameBll;
    private JPanel computerPanel;
    private Timer refreshTimer;
    private JPanel mainContentPanel;
    private String maNhanVien;
    private String tenNhanVien;
    private String loaiNhanVien;

    public MainFrame(ComputerBll computerBll, GameBll gameBll, String maNhanVien, String tenNhanVien, String loaiNhanVien) {
        this.computerBll = computerBll;
        this.gameBll = gameBll;
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.loaiNhanVien = loaiNhanVien;
        initComponents();
        setupRefreshTimer();
    }

    private void initComponents() {
        setTitle("Quản lý quán net - " + tenNhanVien);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        // Thiết lập full màn hình
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true); // Bỏ thanh tiêu đề
        
        // Lấy kích thước màn hình
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setPreferredSize(screenSize);
        
        // Đảm bảo frame luôn full màn hình
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                setSize(screenSize.width, screenSize.height);
            }
        });

        setBackground(Color.WHITE);

        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Header panel với nút đóng
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Logo và welcome text
        JPanel welcomePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        welcomePanel.setBackground(Color.WHITE);
        JLabel logoLabel = new JLabel("G");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(Color.CYAN);
        logoLabel.setBorder(BorderFactory.createLineBorder(Color.CYAN, 2));
        logoLabel.setPreferredSize(new Dimension(40, 40));
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel welcomeLabel = new JLabel("Xin chào: " + tenNhanVien + " (" + loaiNhanVien + ")");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomePanel.add(logoLabel);
        welcomePanel.add(Box.createHorizontalStrut(10));
        welcomePanel.add(welcomeLabel);

        // Tiêu đề
        JLabel titleLabel = new JLabel("Quản lý quán nét");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Nút đóng ứng dụng
        JPanel closePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        closePanel.setBackground(Color.WHITE);
        JButton closeButton = new JButton("×");
        closeButton.setFont(new Font("Arial", Font.BOLD, 20));
        closeButton.setForeground(Color.RED);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> handleClose());
        closePanel.add(closeButton);

        headerPanel.add(welcomePanel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(closePanel, BorderLayout.EAST);

        // Menu bên trái
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        leftPanel.setPreferredSize(new Dimension(300, getHeight()));

        // Các menu item
        String[] menuItems = {
            "Xem thông tin cá nhân",
            "Đổi mật khẩu",
            "Hiển thị danh sách phòng",
            "Cập nhật trạng thái máy tính",
            "Hiển thị thông tin máy ở phòng",
            "Danh sách khách hàng",
            "Danh sách game",
            "Xuất hóa đơn",
            "Thêm tài khoản nhân viên",
            "Đăng xuất"
        };

        for (String item : menuItems) {
            JButton menuButton = new JButton(item);
            menuButton.setMaximumSize(new Dimension(280, 45));
            menuButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            menuButton.setBorderPainted(false);
            menuButton.setFocusPainted(false);
            menuButton.setFont(new Font("Arial", Font.PLAIN, 14));
            menuButton.setHorizontalAlignment(SwingConstants.LEFT);
            menuButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            menuButton.setMargin(new Insets(5, 15, 5, 15));

            if (item.equals("Đăng xuất")) {
                menuButton.setBackground(new Color(255, 235, 235));
                menuButton.setForeground(new Color(255, 68, 68));
            } else {
                menuButton.setBackground(Color.WHITE);
                menuButton.setForeground(Color.BLACK);
            }

            // Hiệu ứng hover
            menuButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if ( !item.equals("Đăng xuất")) {
                        menuButton.setBackground(new Color(240, 240, 240));
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (!item.equals("Xem thông tin cá nhân") && !item.equals("Đăng xuất")) {
                        menuButton.setBackground(Color.WHITE);
                    }
                }
            });

            menuButton.addActionListener(e -> handleMenuClick(item));
            
            // Thêm border radius cho button
            menuButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(3, 3, 3, 3),
                BorderFactory.createLineBorder(menuButton.getBackground(), 1, true)
            ));

            leftPanel.add(menuButton);
            leftPanel.add(Box.createVerticalStrut(5));
        }

        // Panel nội dung chính
        mainContentPanel = new JPanel(new BorderLayout());
        mainContentPanel.setBackground(Color.WHITE);
        
        // Panel chứa máy tính (mặc định)
        computerPanel = new JPanel(new GridLayout(0, 7, 20, 20));
        computerPanel.setBackground(Color.WHITE);
        computerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JScrollPane scrollPane = new JScrollPane(computerPanel);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.setBorder(null);
        
        mainContentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(mainContentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
        // refreshComputerPanel();
    }

    private void handleMenuClick(String menuItem) {
        mainContentPanel.removeAll();
        
        switch (menuItem) {
            case "Xem thông tin cá nhân":
                mainContentPanel.add(new PersonalInfoGui(maNhanVien));
                break;
            case "Đổi mật khẩu":
                mainContentPanel.add(new ChangePasswordGui(maNhanVien));
                break;
            case "Hiển thị danh sách phòng":
                mainContentPanel.add(new RoomListGui());
                break;
            case "Cập nhật trạng thái máy tính":
                mainContentPanel.add(new ComputerStatusGui(maNhanVien));
                break;
            case "Hiển thị thông tin máy ở phòng":
                mainContentPanel.add(new RoomComputersGui(computerBll));
                break;
            case "Danh sách khách hàng":
                mainContentPanel.add(new CustomerListGui());
                break;
            case "Danh sách game":
                mainContentPanel.add(new GameListGui(gameBll));
                break;
            case "Xuất hóa đơn":
                mainContentPanel.add(new InvoiceExportGui());
                break;
            case "Thêm tài khoản nhân viên":
                mainContentPanel.add(new nhom.gui.forms.AddEmployeeAccountGui());
                break;
            case "Đăng xuất":
                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc chắn muốn đăng xuất?",
                    "Xác nhận đăng xuất",
                    JOptionPane.YES_NO_OPTION
                );
                if (confirm == JOptionPane.YES_OPTION) {
                    this.dispose(); // Đóng MainFrame hiện tại
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        javax.swing.JFrame loginFrame = new javax.swing.JFrame("Đăng nhập");
                        loginFrame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
                        loginFrame.setSize(800, 500);
                        loginFrame.setLocationRelativeTo(null);
                        loginFrame.add(new nhom.gui.forms.LoginGui(new nhom.gui.forms.LoginGui.LoginListener() {
                            @Override
                            public void onLoginSuccess(String maNhanVien, String tenNhanVien, String loaiNhanVien) {
                                loginFrame.dispose();
                                ComputerBll computerBll = new nhom.bll.impl.ComputerBllImpl();
                                GameBll gameBll = new nhom.bll.impl.GameBllImpl();
                                MainFrame mainFrame = new MainFrame(computerBll, gameBll, maNhanVien, tenNhanVien, loaiNhanVien);
                                mainFrame.setVisible(true);
                            }
                            @Override
                            public void onLoginFailed(String message) {
                                JOptionPane.showMessageDialog(loginFrame, message, "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
                            }
                            @Override
                            public void onRegisterClicked() {
                                JOptionPane.showMessageDialog(loginFrame, "Chức năng đăng ký đang phát triển", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                            }
                        }));
                        loginFrame.setVisible(true);
                    });
                }
                break;
        }
        
        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private void setupRefreshTimer() {
        refreshTimer = new Timer(5000, e -> refreshComputerPanel());
        refreshTimer.start();
    }

    private void handleClose() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn thoát ứng dụng?",
            "Xác nhận thoát",
            JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void refreshComputerPanel() {
        // Implementation of refreshComputerPanel method
    }
} 