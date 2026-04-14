package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.prefs.Preferences;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import nhom.bll.NhanVienBll;

public class LoginGui extends JPanel {
    private static final Color MAIN_BLUE = new Color(0, 188, 212);
    private JTextField emailField;
    private JPasswordField passwordField;
    private JCheckBox rememberCheckBox;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private LoginListener loginListener;

    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(200, 200, 200); // Light border

    private static final Preferences PREFS = Preferences.userRoot().node("netmanager_login");

    public interface LoginListener {
        void onLoginSuccess(String maNhanVien, String tenNhanVien, String loaiNhanVien);
        void onLoginFailed(String message);
        void onRegisterClicked();
    }

    public LoginGui(LoginListener listener) {
        this.loginListener = listener;
        initComponents();
        // Tự động điền thông tin nếu đã lưu
        String savedMaNV = PREFS.get("maNhanVien", "");
        String savedMK = PREFS.get("matKhau", "");
        if (!savedMaNV.isEmpty() && !savedMK.isEmpty()) {
            emailField.setText(savedMaNV);
            passwordField.setText(savedMK);
            rememberCheckBox.setSelected(true);
        }
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Tạo main panel với CardLayout
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);

        // Thêm các panel vào CardLayout (chỉ giữ lại LOGIN và FORGOT_PASSWORD)
        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createForgotPasswordPanel(), "FORGOT_PASSWORD");

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createLoginPanel() {
        JPanel loginPanel = new JPanel(new GridLayout(1, 2));
        loginPanel.setBackground(Color.WHITE);

        // Panel bên trái chứa logo
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(Color.WHITE);
        
        // Tạo logo panel
        JPanel logoPanel = new JPanel(new GridBagLayout());
        logoPanel.setBackground(Color.WHITE);
        
        // Logo text
        JLabel logoLabel = new JLabel("●●●");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 48));
        logoLabel.setForeground(MAIN_BLUE);
        
        // Logo text
        JLabel titleLabel = new JLabel("QUẢN LÝ QUÁN NET");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(MAIN_BLUE);
        
        JLabel subtitleLabel = new JLabel("Hệ thống quản lý quán net");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.GRAY);

        GridBagConstraints logoGbc = new GridBagConstraints();
        logoGbc.gridx = 0;
        logoGbc.gridy = 0;
        logoGbc.insets = new Insets(0, 0, 10, 0);
        logoPanel.add(logoLabel, logoGbc);

        logoGbc.gridy = 1;
        logoGbc.insets = new Insets(0, 0, 10, 0);
        logoPanel.add(titleLabel, logoGbc);

        logoGbc.gridy = 2;
        logoPanel.add(subtitleLabel, logoGbc);

        leftPanel.add(logoPanel);

        // Panel bên phải chứa form đăng nhập
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(MAIN_BLUE);

        // Tạo panel chứa form đăng nhập
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(MAIN_BLUE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Style cho labels
        JLabel emailLabel = new JLabel("Mã nhân viên");
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passwordLabel = new JLabel("Mật khẩu");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        // Thêm các trường nhập liệu với style mới
        emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(300, 40));
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        emailField.setToolTipText("Nhập mã nhân viên");

        passwordField = new JPasswordField(20);
        passwordField.setPreferredSize(new Dimension(300, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        passwordField.setToolTipText("Nhập mật khẩu");

        // Style cho Remember me và Forgot password
        JPanel rememberForgotPanel = new JPanel(new BorderLayout(10, 0));
        rememberForgotPanel.setBackground(MAIN_BLUE);
        
        rememberCheckBox = new JCheckBox("Ghi nhớ đăng nhập");
        rememberCheckBox.setForeground(Color.WHITE);
        rememberCheckBox.setBackground(MAIN_BLUE);
        rememberCheckBox.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JButton forgotPasswordButton = new JButton("Quên mật khẩu?");
        forgotPasswordButton.setForeground(Color.WHITE);
        forgotPasswordButton.setBorderPainted(false);
        forgotPasswordButton.setContentAreaFilled(false);
        forgotPasswordButton.setFont(new Font("Arial", Font.PLAIN, 12));
        forgotPasswordButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        rememberForgotPanel.add(rememberCheckBox, BorderLayout.WEST);
        rememberForgotPanel.add(forgotPasswordButton, BorderLayout.EAST);

        // Style cho nút đăng nhập (chỉ giữ lại nút đăng nhập)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(MAIN_BLUE);

        JButton signInButton = new JButton("ĐĂNG NHẬP");
        signInButton.setPreferredSize(new Dimension(300, 45));
        signInButton.setBackground(Color.WHITE);
        signInButton.setForeground(MAIN_BLUE);
        signInButton.setFocusPainted(false);
        signInButton.setBorderPainted(false);
        signInButton.setFont(new Font("Arial", Font.BOLD, 14));
        signInButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        buttonPanel.add(signInButton);

        // Thêm components vào form
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        formPanel.add(emailLabel, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        formPanel.add(emailField, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 5, 0);
        formPanel.add(passwordLabel, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        formPanel.add(passwordField, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(rememberForgotPanel, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 0, 0);
        formPanel.add(buttonPanel, gbc);

        rightPanel.add(formPanel);

        // Thêm hai panel chính vào frame
        loginPanel.add(leftPanel);
        loginPanel.add(rightPanel);

        // Thêm action listeners (chỉ giữ lại đăng nhập và quên mật khẩu)
        signInButton.addActionListener(e -> performLogin());
        forgotPasswordButton.addActionListener(e -> cardLayout.show(mainPanel, "FORGOT_PASSWORD"));

        // Thêm key listener cho phím Enter
        KeyAdapter enterKeyListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        };
        emailField.addKeyListener(enterKeyListener);
        passwordField.addKeyListener(enterKeyListener);

        // Set kích thước tối thiểu cho panel
        loginPanel.setPreferredSize(new Dimension(1920, 1080));

        return loginPanel;
    }

    private JPanel createForgotPasswordPanel() {
        JPanel forgotPanel = new JPanel(new GridLayout(1, 2));
        forgotPanel.setBackground(Color.WHITE);

        // Panel bên trái giống như đăng nhập
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(Color.WHITE);
        
        JPanel logoPanel = new JPanel(new GridBagLayout());
        logoPanel.setBackground(Color.WHITE);
        
        JLabel logoLabel = new JLabel("●●●");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 48));
        logoLabel.setForeground(MAIN_BLUE);
        
        JLabel titleLabel = new JLabel("QUẢN LÝ QUÁN NET");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(MAIN_BLUE);
        
        JLabel subtitleLabel = new JLabel("Hệ thống quản lý quán net");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.GRAY);

        GridBagConstraints logoGbc = new GridBagConstraints();
        logoGbc.gridx = 0;
        logoGbc.gridy = 0;
        logoGbc.insets = new Insets(0, 0, 10, 0);
        logoPanel.add(logoLabel, logoGbc);

        logoGbc.gridy = 1;
        logoGbc.insets = new Insets(0, 0, 10, 0);
        logoPanel.add(titleLabel, logoGbc);

        logoGbc.gridy = 2;
        logoPanel.add(subtitleLabel, logoGbc);

        leftPanel.add(logoPanel);

        // Panel bên phải chứa form quên mật khẩu
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(MAIN_BLUE);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(MAIN_BLUE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Tiêu đề
        JLabel title = new JLabel("Quên mật khẩu");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridy = 0;
        formPanel.add(title, gbc);

        // Label hướng dẫn
        JLabel instruction = new JLabel("Nhập email của bạn để lấy lại mật khẩu");
        instruction.setForeground(Color.WHITE);
        instruction.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        formPanel.add(instruction, gbc);

        // Trường nhập email
        JTextField emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(300, 40));
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(emailField, gbc);

        // Nút gửi và quay lại
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(MAIN_BLUE);

        JButton sendButton = new JButton("GỬI");
        sendButton.setPreferredSize(new Dimension(140, 45));
        sendButton.setBackground(new Color(66, 133, 244));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorderPainted(false);
        sendButton.setFont(new Font("Arial", Font.BOLD, 14));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton backButton = new JButton("QUAY LẠI");
        backButton.setPreferredSize(new Dimension(140, 45));
        backButton.setBackground(new Color(66, 133, 244));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        buttonPanel.add(sendButton);
        buttonPanel.add(backButton);

        gbc.gridy = 3;
        gbc.insets = new Insets(20, 0, 5, 0);
        formPanel.add(buttonPanel, gbc);

        rightPanel.add(formPanel);

        // Thêm hai panel chính vào frame
        forgotPanel.add(leftPanel);
        forgotPanel.add(rightPanel);

        // Thêm action listeners
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));
        sendButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            if (email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập email của bạn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // TODO: Xử lý gửi email lấy lại mật khẩu
            JOptionPane.showMessageDialog(this, "Đã gửi email hướng dẫn lấy lại mật khẩu!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            cardLayout.show(mainPanel, "LOGIN");
        });

        // Set kích thước tối thiểu cho panel
        forgotPanel.setPreferredSize(new Dimension(1920, 1080));

        return forgotPanel;
    }

    private void performLogin() {
        String maNhanVien = emailField.getText().trim();
        String matKhau = new String(passwordField.getPassword());

        if (maNhanVien.isEmpty() || matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            NhanVienBll nhanVienBll = new NhanVienBll();
            
            if (nhanVienBll.checkLogin(maNhanVien, matKhau)) {
                saveLoginInfo(maNhanVien, matKhau);
                String tenNhanVien = nhanVienBll.getTenNhanVien(maNhanVien);
                String loaiNhanVien = nhanVienBll.getLoaiNhanVien(maNhanVien);
                
                if (tenNhanVien != null && loaiNhanVien != null) {
                    if (loginListener != null) {
                        loginListener.onLoginSuccess(maNhanVien, tenNhanVien, loaiNhanVien);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Không thể lấy thông tin nhân viên!\nVui lòng liên hệ quản trị viên.", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    if (loginListener != null) {
                        loginListener.onLoginFailed("Không thể lấy thông tin nhân viên");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Mã nhân viên hoặc mật khẩu không đúng!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
                if (loginListener != null) {
                    loginListener.onLoginFailed("Đăng nhập thất bại");
                }
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi đăng nhập: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi kết nối database!\nVui lòng kiểm tra lại kết nối.", 
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            if (loginListener != null) {
                loginListener.onLoginFailed("Lỗi kết nối database");
            }
        }
    }

    private void saveLoginInfo(String maNhanVien, String matKhau) {
        if (rememberCheckBox.isSelected()) {
            PREFS.put("maNhanVien", maNhanVien);
            PREFS.put("matKhau", matKhau);
        } else {
            PREFS.remove("maNhanVien");
            PREFS.remove("matKhau");
        }
    }
}           
