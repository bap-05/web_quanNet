package nhom.gui.KHACHHANG_VIEW;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.DAOModel.KhachHangDAO;

public class ForgotPasswordDialog extends JDialog {
    private JTextField maKhachHangField;
    private JTextField emailField;
    private JButton verifyButton;
    private JButton resetButton;
    private JButton cancelButton;
    private boolean isVerified = false;

    public ForgotPasswordDialog(JFrame parent) {
        super(parent, "Quên mật khẩu", true);
        initComponents();
    }

    private void initComponents() {
        setSize(400, 250);
        setLocationRelativeTo(getParent());
        setResizable(false);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        // Title
        JLabel titleLabel = new JLabel("Khôi phục mật khẩu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(24, 82, 151));

        // Description
        JLabel descLabel = new JLabel("Nhập thông tin để khôi phục mật khẩu");
        descLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLabel.setForeground(Color.GRAY);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 0, 5, 0);

        // Mã khách hàng field
        JLabel maKhLabel = new JLabel("Mã khách hàng:");
        maKhachHangField = new JTextField(20);
        maKhachHangField.setPreferredSize(new Dimension(200, 30));

        // Email field
        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField(20);
        emailField.setPreferredSize(new Dimension(200, 30));
        emailField.setEnabled(false); // Disable email field initially

        // Add components to form panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(maKhLabel, gbc);

        gbc.gridy = 1;
        formPanel.add(maKhachHangField, gbc);

        gbc.gridy = 2;
        formPanel.add(emailLabel, gbc);

        gbc.gridy = 3;
        formPanel.add(emailField, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(Color.WHITE);

        verifyButton = new JButton("Xác thực");
        verifyButton.setBackground(new Color(24, 82, 151));
        verifyButton.setForeground(Color.WHITE);
        verifyButton.setPreferredSize(new Dimension(100, 35));
        verifyButton.setFocusPainted(false);
        verifyButton.setBorderPainted(false);
        verifyButton.addActionListener(e -> handleVerifyCustomer());

        resetButton = new JButton("Khôi phục");
        resetButton.setBackground(new Color(24, 82, 151));
        resetButton.setForeground(Color.WHITE);
        resetButton.setPreferredSize(new Dimension(100, 35));
        resetButton.setFocusPainted(false);
        resetButton.setBorderPainted(false);
        resetButton.setEnabled(false); // Disable reset button initially
        resetButton.addActionListener(e -> handleResetPassword());

        cancelButton = new JButton("Hủy");
        cancelButton.setBackground(new Color(180, 180, 180));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setPreferredSize(new Dimension(100, 35));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(verifyButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(cancelButton);

        // Add all components to main panel
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(descLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(formPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(buttonPanel);

        add(mainPanel);
    }

    private void handleVerifyCustomer() {
        String maKhachHang = maKhachHangField.getText().trim();
        
        if (maKhachHang.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập mã khách hàng!",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Kiểm tra mã khách hàng có tồn tại không
            Connection conn = JDBCUtil.getConnection();
            String sql = "SELECT email FROM KhachHang WHERE maKhachHang = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maKhachHang);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Nếu tìm thấy khách hàng
                isVerified = true;
                maKhachHangField.setEnabled(false);
                emailField.setEnabled(true);
                verifyButton.setEnabled(false);
                resetButton.setEnabled(true);
                JOptionPane.showMessageDialog(this,
                    "Xác thực thành công! Vui lòng nhập email để tiếp tục.",
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Không tìm thấy mã khách hàng!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            }
            
            JDBCUtil.closeConnection(conn);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Đã xảy ra lỗi trong quá trình xác thực!",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleResetPassword() {
        if (!isVerified) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng xác thực mã khách hàng trước!",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        String maKhachHang = maKhachHangField.getText().trim();
        String email = emailField.getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập email!",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Kiểm tra thông tin khách hàng
            KhachHangDAO khachHangDAO = new KhachHangDAO();
            if (khachHangDAO.checkKhachHangExist(maKhachHang, email)) {
                // Tạo mật khẩu mới
                String newPassword = generateRandomPassword();
                
                // Cập nhật mật khẩu mới
                Connection conn = JDBCUtil.getConnection();
                String sql = "UPDATE KhachHang SET matKhau = ? WHERE maKhachHang = ? AND email = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, newPassword);
                ps.setString(2, maKhachHang);
                ps.setString(3, email);
                
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Mật khẩu mới của bạn là: " + newPassword + "\nVui lòng đổi mật khẩu sau khi đăng nhập!",
                        "Thành công",
                        JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Không thể cập nhật mật khẩu!",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                }
                
                JDBCUtil.closeConnection(conn);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Email không chính xác!",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Đã xảy ra lỗi trong quá trình xử lý!",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private String generateRandomPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        StringBuilder sb = new StringBuilder();
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < 10; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }
} 