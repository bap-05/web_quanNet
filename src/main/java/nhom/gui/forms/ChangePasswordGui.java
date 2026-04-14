package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import nhom.dal.NhanVienDal;
import nhom.dal.impl.NhanVienDalImpl;

public class ChangePasswordGui extends JPanel {
    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(200, 200, 200); // Light border
    private Color placeholderColor = new Color(150, 150, 150); // Gray for placeholder
    
    private String maNhanVien;
    private NhanVienDal nhanVienDal;
    private JPasswordField currentPassword;
    private JPasswordField newPassword;
    private JPasswordField confirmPassword;
    
    public ChangePasswordGui(String maNhanVien) {
        this.maNhanVien = maNhanVien;
        this.nhanVienDal = new NhanVienDalImpl();
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel("Đổi mật khẩu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(textColor);
        titlePanel.add(titleLabel);
        
        // Form đổi mật khẩu
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(bgColor);
        formPanel.setBorder(new EmptyBorder(20, 0, 20, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Mật khẩu hiện tại
        JLabel currentPassLabel = createLabel("Mật khẩu hiện tại");
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(currentPassLabel, gbc);
        
        currentPassword = createPasswordField("Nhập mật khẩu hiện tại");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        formPanel.add(currentPassword, gbc);
        
        // Mật khẩu mới
        JLabel newPassLabel = createLabel("Mật khẩu mới");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        formPanel.add(newPassLabel, gbc);
        
        newPassword = createPasswordField("Nhập mật khẩu mới");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        formPanel.add(newPassword, gbc);
        
        // Xác nhận mật khẩu
        JLabel confirmPassLabel = createLabel("Xác nhận mật khẩu");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        formPanel.add(confirmPassLabel, gbc);
        
        confirmPassword = createPasswordField("Nhập lại mật khẩu mới");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 1.0;
        formPanel.add(confirmPassword, gbc);
        
        // Nút đổi mật khẩu
        JButton submitButton = createButton("Đổi mật khẩu");
        submitButton.addActionListener(e -> handleChangePassword());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(bgColor);
        buttonPanel.add(submitButton);
        
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 1.0;
        formPanel.add(buttonPanel, gbc);
        
        // Layout
        add(titlePanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(textColor);
        return label;
    }
    
    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(borderColor, 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        field.setPreferredSize(new Dimension(300, 40));
        field.setEchoChar((char) 0); // Hiển thị placeholder
        
        // Placeholder text
        field.setText(placeholder);
        field.setForeground(placeholderColor);
        
        // Focus listener để xử lý placeholder
        field.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setEchoChar('•');
                    field.setForeground(textColor);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setEchoChar((char) 0);
                    field.setText(placeholder);
                    field.setForeground(placeholderColor);
                }
            }
        });
        
        return field;
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(primaryColor);
        button.setBorder(null);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }
    
    private void handleChangePassword() {
        String currentPass = String.valueOf(currentPassword.getPassword());
        String newPass = String.valueOf(newPassword.getPassword());
        String confirmPass = String.valueOf(confirmPassword.getPassword());
        
        // Kiểm tra các trường nhập liệu
        if (currentPass.equals("Nhập mật khẩu hiện tại") || currentPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu hiện tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (newPass.equals("Nhập mật khẩu mới") || newPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu mới!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (confirmPass.equals("Nhập lại mật khẩu mới") || confirmPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng xác nhận mật khẩu mới!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra mật khẩu mới và xác nhận mật khẩu có khớp nhau không
        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu mới và xác nhận mật khẩu không khớp!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Kiểm tra mật khẩu hiện tại
        if (!nhanVienDal.checkLogin(maNhanVien, currentPass)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu hiện tại không đúng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Cập nhật mật khẩu mới
        if (nhanVienDal.updatePassword(maNhanVien, newPass)) {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            // Xóa các trường nhập liệu
            currentPassword.setText("Nhập mật khẩu hiện tại");
            currentPassword.setEchoChar((char) 0);
            currentPassword.setForeground(placeholderColor);
            
            newPassword.setText("Nhập mật khẩu mới");
            newPassword.setEchoChar((char) 0);
            newPassword.setForeground(placeholderColor);
            
            confirmPassword.setText("Nhập lại mật khẩu mới");
            confirmPassword.setEchoChar((char) 0);
            confirmPassword.setForeground(placeholderColor);
        } else {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
} 