package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import nhom.dal.NhanVienDal;
import nhom.dal.impl.NhanVienDalImpl;
import model.NhanVien;

public class PersonalInfoGui extends JPanel {
    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color secondaryBgColor = new Color(240, 240, 240); // Light gray
    private Color borderColor = new Color(200, 200, 200); // Light border
    private String maNhanVien;
    private NhanVienDal nhanVienDal;
    private JLabel avatarLabel;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private static final int AVATAR_WIDTH = 118;  // Kích thước ảnh 3x4
    private static final int AVATAR_HEIGHT = 157; // Kích thước ảnh 3x4
    private JLabel nameLabel;
    private JLabel positionLabel;
    private JPanel personalInfoPanel;
    private JPanel contactInfoPanel;
    private JPanel workInfoPanel;

    public PersonalInfoGui(String maNhanVien) {
        this.maNhanVien = maNhanVien;
        this.nhanVienDal = new NhanVienDalImpl();
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        
        // Main Content Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Profile Section
        JPanel profileSection = createProfileSection();
        
        // Info Panel
        JPanel infoPanel = createInfoPanel();
        
        // Layout
        mainPanel.add(profileSection, BorderLayout.NORTH);
        mainPanel.add(infoPanel, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createProfileSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        panel.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        // Avatar Panel
        JPanel avatarPanel = new JPanel(new BorderLayout());
        avatarPanel.setBackground(bgColor);
        avatarPanel.setPreferredSize(new Dimension(AVATAR_WIDTH, AVATAR_HEIGHT));
        
        avatarLabel = new JLabel();
        avatarLabel.setHorizontalAlignment(SwingConstants.CENTER);
        avatarLabel.setVerticalAlignment(SwingConstants.CENTER);
        avatarLabel.setBackground(secondaryBgColor);
        avatarLabel.setForeground(textColor);
        avatarLabel.setOpaque(true);
        avatarLabel.setBorder(new LineBorder(borderColor, 1));
        avatarLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Load avatar from database
        loadAvatar();
        
        JButton addPhotoBtn = new JButton("Thêm ảnh");
        addPhotoBtn.setForeground(Color.WHITE);
        addPhotoBtn.setBackground(primaryColor);
        addPhotoBtn.setBorder(null);
        addPhotoBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addPhotoBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addPhotoBtn.setPreferredSize(new Dimension(100, 30));
        
        // Thêm sự kiện cho nút Thêm ảnh
        addPhotoBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif"));
                
                int result = fileChooser.showOpenDialog(PersonalInfoGui.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    try {
                        // Đọc file ảnh
                        BufferedImage originalImage = ImageIO.read(selectedFile);
                        if (originalImage == null) {
                            throw new IOException("Không thể đọc file ảnh");
                        }
                        
                        // Resize ảnh về kích thước chuẩn
                        BufferedImage resizedImage = new BufferedImage(AVATAR_WIDTH, AVATAR_HEIGHT, BufferedImage.TYPE_INT_RGB);
                        resizedImage.createGraphics().drawImage(
                            originalImage.getScaledInstance(AVATAR_WIDTH, AVATAR_HEIGHT, Image.SCALE_SMOOTH),
                            0, 0, null
                        );
                        
                        // Chuyển ảnh thành byte array
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        String format = selectedFile.getName().toLowerCase().endsWith(".png") ? "png" : "jpg";
                        if (!ImageIO.write(resizedImage, format, baos)) {
                            throw new IOException("Không thể chuyển đổi ảnh");
                        }
                        byte[] imageBytes = baos.toByteArray();
                        
                        // Lưu ảnh vào database
                        if (nhanVienDal.updateAvatar(maNhanVien, imageBytes)) {
                            // Hiển thị ảnh mới
                            ImageIcon icon = new ImageIcon(resizedImage);
                            avatarLabel.setIcon(icon);
                            avatarLabel.setText("");
                            
                            JOptionPane.showMessageDialog(PersonalInfoGui.this, 
                                "Cập nhật ảnh đại diện thành công!",
                                "Thông báo",
                                JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(PersonalInfoGui.this, 
                                "Không thể cập nhật ảnh đại diện!",
                                "Lỗi",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(PersonalInfoGui.this, 
                            "Lỗi khi xử lý ảnh: " + ex.getMessage(),
                            "Lỗi",
                            JOptionPane.ERROR_MESSAGE);
                        ex.printStackTrace();
                    }
                }
            }
        });
        
        avatarPanel.add(avatarLabel, BorderLayout.CENTER);
        avatarPanel.add(addPhotoBtn, BorderLayout.SOUTH);
        
        // Info Panel
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 20, 5, 20);
        
        // Lấy thông tin nhân viên từ database
        NhanVien nhanVien = nhanVienDal.getNhanVienByMa(maNhanVien);
        
        // Tên người dùng
        nameLabel = new JLabel(nhanVien != null ? nhanVien.getTenNhanVien() : "Không có dữ liệu");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        nameLabel.setForeground(textColor);
        gbc.gridx = 0;
        gbc.gridy = 0;
        infoPanel.add(nameLabel, gbc);
        
        // Chức vụ
        positionLabel = new JLabel(nhanVien != null ? nhanVien.getChucVu() : "Không có dữ liệu");
        positionLabel.setForeground(primaryColor);
        positionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 1;
        infoPanel.add(positionLabel, gbc);
        
        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        buttonsPanel.setBackground(bgColor);
        
        JButton editProfileBtn = createActionButton(" Chỉnh sửa thông tin", primaryColor);
        JButton changePassBtn = createActionButton(" Đổi mật khẩu", primaryColor);
        
        // Thêm sự kiện cho nút Chỉnh sửa thông tin
        editProfileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EditProfileDialog dialog = new EditProfileDialog(maNhanVien);
                dialog.setVisible(true);
                
                // Refresh thông tin sau khi chỉnh sửa
                refreshData();
            }
        });
        
        // Thêm sự kiện cho nút Đổi mật khẩu
        changePassBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ChangePasswordGui changePassPanel = new ChangePasswordGui(maNhanVien);
                JDialog dialog = new JDialog();
                dialog.setTitle("Đổi mật khẩu");
                dialog.setModal(true);
                dialog.setContentPane(changePassPanel);
                dialog.pack();
                dialog.setLocationRelativeTo(PersonalInfoGui.this);
                dialog.setVisible(true);
            }
        });
        
        buttonsPanel.add(editProfileBtn);
        buttonsPanel.add(changePassBtn);
        
        gbc.gridy = 2;
        infoPanel.add(buttonsPanel, gbc);
        
        panel.add(avatarPanel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void refreshData() {
        // Lấy thông tin mới từ database
        NhanVien nhanVien = nhanVienDal.getNhanVienByMa(maNhanVien);
        if (nhanVien != null) {
            // Cập nhật thông tin cơ bản
            nameLabel.setText(nhanVien.getTenNhanVien());
            positionLabel.setText(nhanVien.getChucVu());
            
            // Cập nhật thông tin chi tiết
            updateInfoFields(nhanVien);
        }
    }
    
    private void loadAvatar() {
        try {
            byte[] imageBytes = nhanVienDal.getAvatar(maNhanVien);
            if (imageBytes != null && imageBytes.length > 0) {
                // Chuyển byte array thành ảnh
                ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
                BufferedImage image = ImageIO.read(bais);
                
                if (image != null) {
                    // Resize ảnh về kích thước chuẩn
                    BufferedImage resizedImage = new BufferedImage(AVATAR_WIDTH, AVATAR_HEIGHT, BufferedImage.TYPE_INT_RGB);
                    resizedImage.createGraphics().drawImage(
                        image.getScaledInstance(AVATAR_WIDTH, AVATAR_HEIGHT, Image.SCALE_SMOOTH),
                        0, 0, null
                    );
                    
                    // Hiển thị ảnh
                    ImageIcon icon = new ImageIcon(resizedImage);
                    avatarLabel.setIcon(icon);
                    avatarLabel.setText("");
                } else {
                    throw new IOException("Không thể đọc dữ liệu ảnh");
                }
            } else {
                avatarLabel.setIcon(null);
                avatarLabel.setText("Ảnh đại diện");
            }
        } catch (IOException e) {
            avatarLabel.setIcon(null);
            avatarLabel.setText("Lỗi tải ảnh");
            System.err.println("Lỗi khi tải ảnh đại diện: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        
        // Lấy thông tin nhân viên từ database
        NhanVien nhanVien = nhanVienDal.getNhanVienByMa(maNhanVien);
        
        // Thông tin cá nhân
        personalInfoPanel = createSectionPanel("Thông tin cá nhân");
        addInfoField(personalInfoPanel, "Mã nhân viên:", nhanVien != null ? nhanVien.getMaNhanVien() : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "Họ và tên:", nhanVien != null ? nhanVien.getTenNhanVien() : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "Ngày sinh:", nhanVien != null ? dateFormat.format(nhanVien.getNgaySinh()) : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "Giới tính:", nhanVien != null ? nhanVien.getGioiTinh() : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "CMND/CCCD:", nhanVien != null ? nhanVien.getCmnd() : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "Ngày cấp:", nhanVien != null ? dateFormat.format(nhanVien.getNgayCap()) : "Không có dữ liệu");
        addInfoField(personalInfoPanel, "Nơi cấp:", nhanVien != null ? nhanVien.getNoiCap() : "Không có dữ liệu");
        
        // Thông tin liên hệ
        contactInfoPanel = createSectionPanel("Thông tin liên hệ");
        addInfoField(contactInfoPanel, "Email:", nhanVien != null ? nhanVien.getEmail() : "Không có dữ liệu");
        addInfoField(contactInfoPanel, "Số điện thoại:", nhanVien != null ? nhanVien.getSoDienThoai() : "Không có dữ liệu");
        addInfoField(contactInfoPanel, "Địa chỉ:", nhanVien != null ? nhanVien.getDiaChi() : "Không có dữ liệu");
        
        // Thông tin công việc
        workInfoPanel = createSectionPanel("Thông tin công việc");
        addInfoField(workInfoPanel, "Phòng ban:", nhanVien != null ? nhanVien.getPhongBan() : "Không có dữ liệu");
        addInfoField(workInfoPanel, "Chức vụ:", nhanVien != null ? nhanVien.getChucVu() : "Không có dữ liệu");
        addInfoField(workInfoPanel, "Ngày vào làm:", nhanVien != null ? dateFormat.format(nhanVien.getNgayVaoLam()) : "Không có dữ liệu");
        addInfoField(workInfoPanel, "Trạng thái:", nhanVien != null ? nhanVien.getTrangThai() : "Không có dữ liệu");
        
        // Layout
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(bgColor);
        
        contentPanel.add(personalInfoPanel);
        contentPanel.add(contactInfoPanel);
        contentPanel.add(workInfoPanel);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new EmptyBorder(10, 0, 10, 0),
            BorderFactory.createTitledBorder(
                new LineBorder(borderColor, 1),
                title,
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                textColor
            )
        ));
        
        return panel;
    }
    
    private void addInfoField(JPanel panel, String label, String value) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        fieldPanel.setBackground(bgColor);
        
        JLabel labelComponent = new JLabel(label);
        labelComponent.setFont(new Font("Arial", Font.BOLD, 14));
        labelComponent.setPreferredSize(new Dimension(150, 20));
        
        JTextField valueField = new JTextField(value);
        valueField.setFont(new Font("Arial", Font.PLAIN, 14));
        valueField.setEditable(false);
        valueField.setBorder(new LineBorder(borderColor, 1));
        valueField.setPreferredSize(new Dimension(300, 25));
        
        fieldPanel.add(labelComponent);
        fieldPanel.add(valueField);
        
        panel.add(fieldPanel);
    }
    
    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setBorder(null);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 36));
        return button;
    }
    
    private void updateInfoFields(NhanVien nhanVien) {
        // Cập nhật thông tin cá nhân
        updateFieldInPanel(personalInfoPanel, "Họ và tên:", nhanVien.getTenNhanVien());
        updateFieldInPanel(personalInfoPanel, "Ngày sinh:", dateFormat.format(nhanVien.getNgaySinh()));
        updateFieldInPanel(personalInfoPanel, "Giới tính:", nhanVien.getGioiTinh());
        updateFieldInPanel(personalInfoPanel, "CMND/CCCD:", nhanVien.getCmnd());
        updateFieldInPanel(personalInfoPanel, "Ngày cấp:", dateFormat.format(nhanVien.getNgayCap()));
        updateFieldInPanel(personalInfoPanel, "Nơi cấp:", nhanVien.getNoiCap());
        
        // Cập nhật thông tin liên hệ
        updateFieldInPanel(contactInfoPanel, "Email:", nhanVien.getEmail());
        updateFieldInPanel(contactInfoPanel, "Số điện thoại:", nhanVien.getSoDienThoai());
        updateFieldInPanel(contactInfoPanel, "Địa chỉ:", nhanVien.getDiaChi());
        
        // Cập nhật thông tin công việc
        updateFieldInPanel(workInfoPanel, "Chức vụ:", nhanVien.getChucVu());
    }
    
    private void updateFieldInPanel(JPanel panel, String labelText, String value) {
        for (java.awt.Component comp : panel.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel fieldPanel = (JPanel) comp;
                for (java.awt.Component labelComp : fieldPanel.getComponents()) {
                    if (labelComp instanceof JLabel) {
                        JLabel label = (JLabel) labelComp;
                        if (label.getText().equals(labelText)) {
                            ((JTextField)fieldPanel.getComponent(1)).setText(value);
                            break;
                        }
                    }
                }
            }
        }
    }
} 