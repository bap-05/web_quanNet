package nhom.gui.KHACHHANG_VIEW;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.prefs.Preferences;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import nhom.BUSINESSLOGIC.KHACHHANG.Login_Controller;










public class LoginFrame extends JFrame {
    public JTextField MaTaiKhoanField;
    public JPasswordField passwordField;
    public JCheckBox rememberMeCheckbox;
    public JButton loginButton;
    public JButton forgotPasswordButton;

    private static final Preferences prefs = Preferences.userNodeForPackage(LoginFrame.class);

    public LoginFrame() {
        initComponents();
        loadSavedCredentials(); // Load thông tin đăng nhập đã lưu
        // Khởi tạo controller xử lý đăng nhập
        new Login_Controller(MaTaiKhoanField, passwordField, rememberMeCheckbox, loginButton, forgotPasswordButton, this);
        
        // Thêm xử lý cho nút quên mật khẩu
        forgotPasswordButton.addActionListener(e -> {
            ForgotPasswordDialog dialog = new ForgotPasswordDialog(this);
            dialog.setVisible(true);
        });
        
        this.setVisible(true);
    }

    private void initComponents() {
        setTitle("Quản lý quán net");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);
        setUndecorated(true);

        // Panel chính
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(null);  // Sử dụng null layout để có thể đặt vị trí chính xác
        mainContainer.setBackground(new Color(240, 240, 240));
        mainContainer.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 3, true));
        
        // Panel điều khiển cửa sổ
        JPanel windowControlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 1, 0));
        windowControlPanel.setOpaque(false);
        windowControlPanel.setBounds(mainContainer.getWidth() - 138, 0, 138, 30);  // Điều chỉnh kích thước
        
        // Nút thu nhỏ
        JButton minimizeButton = createWindowButton("─", new Color(255, 255, 255));
        minimizeButton.setPreferredSize(new Dimension(45, 30));
        minimizeButton.setToolTipText("Thu nhỏ");
        minimizeButton.addActionListener(e -> setState(JFrame.ICONIFIED));
        
        // Nút phóng to
        JButton maximizeButton = createWindowButton("□", new Color(255, 255, 255));
        maximizeButton.setPreferredSize(new Dimension(45, 30));
        maximizeButton.setToolTipText("Phóng to");
        maximizeButton.addActionListener(e -> {
            if (getExtendedState() != JFrame.MAXIMIZED_BOTH) {
                setExtendedState(JFrame.MAXIMIZED_BOTH);
            } else {
                setExtendedState(JFrame.NORMAL);
            }
        });

        // Nút thoát
        JButton closeButton = createWindowButton("×", new Color(255, 255, 255));
        closeButton.setPreferredSize(new Dimension(45, 30));
        closeButton.setFont(new Font("Arial", Font.BOLD, 16));
        closeButton.setToolTipText("Thoát");
        closeButton.addActionListener(e -> System.exit(0));
        
        windowControlPanel.add(minimizeButton);
        windowControlPanel.add(maximizeButton);
        windowControlPanel.add(closeButton);

        // Panel nội dung chính
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        contentPanel.setBounds(0, 35, 900, 465);

        // Thêm các panel vào container
        mainContainer.add(windowControlPanel);
        mainContainer.add(contentPanel);

        // Cập nhật vị trí của windowControlPanel khi cửa sổ thay đổi kích thước
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                windowControlPanel.setBounds(mainContainer.getWidth() - 138, 0, 138, 30);
            }
        });

        JPanel innerPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fillRoundRect(10, 10, getWidth()-20, getHeight()-20, 30, 30);
                
                int width = getWidth();
                int height = getHeight() - 5;
                int whiteRightX = (int) (width * 0.55);
                int blueLeftX = (int) (width * 0.4);
                
                // Phần trắng (hình thang)
                g2d.setColor(Color.WHITE);
                int[] xWhite = {0, whiteRightX, blueLeftX, 0};
                int[] yWhite = {0, 0, height, height};
                g2d.fillPolygon(xWhite, yWhite, 4);
                
                // Phần xanh (hình thang)
                g2d.setColor(new Color(24, 82, 151));
                int[] xBlue = {whiteRightX, width, width, blueLeftX};
                int[] yBlue = {0, 0, height, height};
                g2d.fillPolygon(xBlue, yBlue, 4);
            }
        };
        innerPanel.setPreferredSize(new Dimension(850, 450));
        innerPanel.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 220), 3, true));
        
        // Panel bên trái chứa logo và tiêu đề
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBounds(0, 0, 425, 450);
        leftPanel.setOpaque(false);

        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoPanel.setOpaque(false);
        
        JLabel logoImage = new JLabel();
        try {
            // Load logo từ resources
            java.net.URL imageURL = getClass().getResource("/LOGO.png"); // Corrected path
            if (imageURL != null) {
                ImageIcon logoIcon = new ImageIcon(imageURL);
                if (logoIcon.getIconWidth() > 0 && logoIcon.getIconHeight() > 0) {
                    Image originalImage = logoIcon.getImage();
                    int originalWidth = logoIcon.getIconWidth();
                    int originalHeight = logoIcon.getIconHeight();
                    int newHeight = 100;
                    int newWidth = (originalWidth * newHeight) / originalHeight;
                    Image scaledImage = originalImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
                    logoIcon = new ImageIcon(scaledImage);
                    logoImage.setIcon(logoIcon);
                    logoImage.setPreferredSize(new Dimension(newWidth, newHeight));
                    logoImage.setMaximumSize(new Dimension(newWidth, newHeight));
                } else {
                    throw new Exception("Invalid image dimensions");
                }
            } else {
                throw new Exception("Image resource not found");
            }
        } catch (Exception e) {
            // Hiển thị text thay thế nếu có lỗi
            logoImage.setText("QUÁN NET 269");
            logoImage.setFont(new Font("Arial", Font.BOLD, 24));
            logoImage.setForeground(new Color(24, 82, 151));
            System.err.println("Error loading logo: " + e.getMessage());
        }
        logoImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel titleLabel = new JLabel("QUẢN LÝ QUÁN NET");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(24, 82, 151));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Hệ thống quản lý quán net hiện đại");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(100, 100, 100));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        logoPanel.add(logoImage);
        logoPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        logoPanel.add(titleLabel);
        logoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        logoPanel.add(subtitleLabel);
        
        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logoPanel);
        leftPanel.add(Box.createVerticalGlue());

        // ===== PHẦN BÊN PHẢI =====
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBounds(425, 0, 425, 450);
        rightPanel.setOpaque(false);
        
        // Form panel (đặt ở giữa phần bên phải)
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));
        
        JLabel MaTkLabel = new JLabel("Mã tài khoản");
        MaTkLabel.setForeground(Color.WHITE);
        MaTkLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        MaTaiKhoanField = new JTextField();
        MaTaiKhoanField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        MaTaiKhoanField.setBackground(Color.WHITE);
        MaTaiKhoanField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        MaTaiKhoanField.setText("");
        MaTaiKhoanField.setForeground(Color.BLACK);
        MaTaiKhoanField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel passwordLabel = new JLabel("Mật khẩu");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setBackground(Color.WHITE);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        passwordField.setText("");
        passwordField.setForeground(Color.BLACK);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.X_AXIS));
        optionsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        optionsPanel.setOpaque(false);
        optionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        rememberMeCheckbox = new JCheckBox("Ghi nhớ đăng nhập");
        rememberMeCheckbox.setForeground(Color.WHITE);
        rememberMeCheckbox.setOpaque(false);
        
        forgotPasswordButton = new JButton("Quên mật khẩu?");
        forgotPasswordButton.setForeground(Color.WHITE);
        forgotPasswordButton.setBorderPainted(false);
        forgotPasswordButton.setContentAreaFilled(false);
        forgotPasswordButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        optionsPanel.add(rememberMeCheckbox);
        optionsPanel.add(Box.createHorizontalGlue());
        optionsPanel.add(forgotPasswordButton);
        
        loginButton = new JButton("ĐĂNG NHẬP");
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        loginButton.setBackground(new Color(66, 133, 244)); // Màu xanh dương như trong ảnh
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        formPanel.add(MaTkLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(MaTaiKhoanField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(passwordLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(passwordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(optionsPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(loginButton);
        
        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(formPanel);
        rightPanel.add(Box.createVerticalGlue());
        
        innerPanel.add(leftPanel);
        innerPanel.add(rightPanel);

        contentPanel.add(innerPanel);
        
        add(mainContainer);

        // Thêm mouse listener để cho phép kéo thả cửa sổ
        MouseAdapter mouseAdapter = new MouseAdapter() {
            private Point initialClick;

            @Override
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
                getComponentAt(initialClick);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                // Lấy vị trí hiện tại của chuột
                int thisX = getLocation().x;
                int thisY = getLocation().y;

                // Xác định khoảng di chuyển
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;

                // Di chuyển cửa sổ
                setLocation(thisX + xMoved, thisY + yMoved);
            }
        };

        // Thêm mouse listener vào mainContainer
        mainContainer.addMouseListener(mouseAdapter);
        mainContainer.addMouseMotionListener(mouseAdapter);
    }

    // Hàm tạo nút điều khiển cửa sổ
    private JButton createWindowButton(String text, Color defaultColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color baseColor = new Color(24, 82, 151);  // Màu xanh dương của app
                
                if (text.equals("×")) {  // Nút thoát
                    if (getModel().isPressed()) {
                        g2d.setColor(new Color(180, 0, 0));  // Đỏ đậm khi nhấn
                    } else if (getModel().isRollover()) {
                        g2d.setColor(new Color(220, 0, 0));  // Đỏ sáng khi hover
                    } else {
                        g2d.setColor(new Color(200, 0, 0));  // Đỏ bình thường
                    }
                } else {  // Các nút khác
                    if (getModel().isPressed()) {
                        g2d.setColor(baseColor.darker());  // Xanh đậm khi nhấn
                    } else if (getModel().isRollover()) {
                        g2d.setColor(baseColor.brighter());  // Xanh sáng khi hover
                    } else {
                        g2d.setColor(baseColor);  // Xanh bình thường
                    }
                }
                
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Vẽ text
                g2d.setColor(defaultColor);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(text)) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(text, x, y);
            }
        };
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

// Tải thông tin đăng nhập đã lưu từ Preferences
    private void loadSavedCredentials() {
        String savedMaKhachHang = prefs.get("maKhachHang", "");
        String savedMatKhau = prefs.get("matKhau", "");
        System.out.println("Tải thông tin - maKhachHang: [" + savedMaKhachHang + "], matKhau: [" + savedMatKhau + "]");
        if (!savedMaKhachHang.isEmpty() && !savedMatKhau.isEmpty()) {
            MaTaiKhoanField.setText(savedMaKhachHang);
            passwordField.setText(savedMatKhau);
            rememberMeCheckbox.setSelected(true);
        } else {
            rememberMeCheckbox.setSelected(false);
        }
    }

    // Lưu hoặc xóa thông tin đăng nhập
    public void saveCredentials(String maKhachHang, String matKhau, boolean remember) {
        try {
            if (remember) {
                prefs.put("maKhachHang", maKhachHang);
                prefs.put("matKhau", matKhau);
                System.out.println("Lưu thông tin - maKhachHang: [" + maKhachHang + "], matKhau: [" + matKhau + "]");
            } else {
                prefs.remove("maKhachHang");
                prefs.remove("matKhau");
                System.out.println("Xóa thông tin đăng nhập đã lưu");
            }
            prefs.flush(); // Đảm bảo dữ liệu được lưu vào hệ thống
        } catch (Exception e) {
            System.out.println("Lỗi khi lưu Preferences: " + e.getMessage());
            e.printStackTrace();
        }
    }
}