package nhom.gui.forms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import nhom.bll.NhanVienBll; // Import lớp BLL

public class AddEmployeeAccountGui extends JPanel {
    // Constants
    private static final String[] GIOI_TINH = {"Nam", "Nữ", "Khác"};
    // private static final String[] PHONG_BAN = {"Quản lý", "Kỹ thuật", "Kế toán", "Nhân sự", "Bảo vệ"}; // Xóa mảng định nghĩa cứng
    // private static final String[] LOAI_NHAN_VIEN = {"Nhân viên phục vụ", "Kỹ thuật viên", "Quản lý", "Nhân viên thu ngân"}; // Xóa mảng định nghĩa cứng
    
    // Fields
    private JTextField maNhanVienField;
    private JTextField tenNhanVienField;
    private JTextField ngaySinhField;
    private JComboBox<String> gioiTinhCombo;
    private JTextField cmndField;
    private JTextField ngayCapField;
    private JTextField noiCapField;
    private JTextField sdtField;
    private JTextField emailField;
    private JTextField diaChiField;
    private JComboBox<String> phongBanCombo; // ComboBox cho Phòng ban
    private JPasswordField matKhauField;
    private JPasswordField confirmMatKhauField;
    private JTextField ngayBatDauField;
    private JTextField luongCoBanField;
    private JComboBox<String> maLoaiNhanVienCombo;
    
    private JButton addButton;
    private JButton clearButton;
    
    // Font
    private static final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 14); // Kích thước font cho nhãn
    private static final Font FIELD_FONT = new Font("Arial", Font.PLAIN, 14); // Kích thước font cho trường nhập liệu/ComboBox
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 14); // Kích thước font cho nút
    
    private NhanVienBll nhanVienBll; // Thêm field BLL
    
    public AddEmployeeAccountGui() {
        nhanVienBll = new NhanVienBll(); // Khởi tạo BLL
        initComponents();
        loadLoaiNhanVienData(); // Tải dữ liệu loại nhân viên
        loadPhongBanData(); // Tải dữ liệu phòng ban
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Thêm Tài Khoản Nhân Viên");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        
        // Thông tin cá nhân
        addFormSection(formPanel, gbc, "Thông tin cá nhân", row++);
        
        // Mã nhân viên
        addFormField(formPanel, gbc, "Mã NV:", maNhanVienField = new JTextField(30), row++);
        maNhanVienField.setFont(FIELD_FONT);
        
        // Tên nhân viên
        addFormField(formPanel, gbc, "Tên nhân viên:", tenNhanVienField = new JTextField(30), row++);
        tenNhanVienField.setFont(FIELD_FONT);
        
        // Ngày sinh
        addFormField(formPanel, gbc, "Ngày sinh (yyyy-MM-dd):", ngaySinhField = new JTextField(30), row++);
        ngaySinhField.setFont(FIELD_FONT);
        
        // Giới tính
        addFormField(formPanel, gbc, "Giới tính:", gioiTinhCombo = new JComboBox<>(GIOI_TINH), row++);
        gioiTinhCombo.setPreferredSize(new Dimension(200, 25));
        gioiTinhCombo.setFont(FIELD_FONT);
        
        // CMND
        addFormField(formPanel, gbc, "CMND:", cmndField = new JTextField(30), row++);
        cmndField.setFont(FIELD_FONT);
        
        // Ngày cấp CMND
        addFormField(formPanel, gbc, "Ngày cấp (yyyy-MM-dd):", ngayCapField = new JTextField(30), row++);
        ngayCapField.setFont(FIELD_FONT);
        
        // Nơi cấp CMND
        addFormField(formPanel, gbc, "Nơi cấp:", noiCapField = new JTextField(30), row++);
        noiCapField.setFont(FIELD_FONT);
        
        // Thông tin liên hệ
        addFormSection(formPanel, gbc, "Thông tin liên hệ", row++);
        
        // Số điện thoại
        addFormField(formPanel, gbc, "Số điện thoại:", sdtField = new JTextField(30), row++);
        sdtField.setFont(FIELD_FONT);
        
        // Email
        addFormField(formPanel, gbc, "Email:", emailField = new JTextField(30), row++);
        emailField.setFont(FIELD_FONT);
        
        // Địa chỉ
        addFormField(formPanel, gbc, "Địa chỉ:", diaChiField = new JTextField(30), row++);
        diaChiField.setFont(FIELD_FONT);
        
        // Thông tin tài khoản
        addFormSection(formPanel, gbc, "Thông tin tài khoản", row++);
        
        // Phòng ban (sẽ được tải từ DB)
        phongBanCombo = new JComboBox<>(); // Khởi tạo rỗng
        phongBanCombo.setPreferredSize(new Dimension(200, 25));
        phongBanCombo.setFont(FIELD_FONT);
        addFormField(formPanel, gbc, "Phòng ban:", phongBanCombo, row++);
        
        // Mật khẩu
        addFormField(formPanel, gbc, "Mật khẩu:", matKhauField = new JPasswordField(30), row++);
        matKhauField.setFont(FIELD_FONT);
        
        // Xác nhận mật khẩu
        addFormField(formPanel, gbc, "Xác nhận mật khẩu:", confirmMatKhauField = new JPasswordField(30), row++);
        confirmMatKhauField.setFont(FIELD_FONT);
        
        // Ngày bắt đầu
        addFormField(formPanel, gbc, "Ngày bắt đầu (yyyy-MM-dd):", ngayBatDauField = new JTextField(30), row++);
        ngayBatDauField.setFont(FIELD_FONT);
        
        // Lương cơ bản
        addFormField(formPanel, gbc, "Lương cơ bản:", luongCoBanField = new JTextField(30), row++);
        luongCoBanField.setFont(FIELD_FONT);
        
        // Loại nhân viên (sẽ được tải từ DB)
        maLoaiNhanVienCombo = new JComboBox<>(); // Khởi tạo rỗng
        maLoaiNhanVienCombo.setPreferredSize(new Dimension(200, 25));
        maLoaiNhanVienCombo.setFont(FIELD_FONT);
        addFormField(formPanel, gbc, "Loại nhân viên:", maLoaiNhanVienCombo, row++);
        
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        addButton = new JButton("Thêm Tài Khoản");
        addButton.setPreferredSize(new Dimension(150, 35));
        addButton.setFont(BUTTON_FONT);
        addButton.addActionListener(e -> addEmployeeAccount());
        
        clearButton = new JButton("Xóa Trắng");
        clearButton.setPreferredSize(new Dimension(150, 35));
        clearButton.setFont(BUTTON_FONT);
        clearButton.addActionListener(e -> clearFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadLoaiNhanVienData() {
        try {
            List<String> loaiNhanVienList = nhanVienBll.getAllLoaiNhanVien(); // Gọi BLL để lấy dữ liệu thông qua instance
            if (loaiNhanVienList != null) {
                maLoaiNhanVienCombo.setModel(new DefaultComboBoxModel<>(loaiNhanVienList.toArray(new String[0])));
            }
        } catch (Exception e) {
            // Xử lý lỗi khi tải dữ liệu
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách loại nhân viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadPhongBanData() {
        try {
            List<String> phongBanList = nhanVienBll.getAllPhongBan(); // Gọi BLL để lấy dữ liệu
            if (phongBanList != null) {
                phongBanCombo.setModel(new DefaultComboBoxModel<>(phongBanList.toArray(new String[0])));
            }
        } catch (Exception e) {
            // Xử lý lỗi khi tải dữ liệu
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải danh sách phòng ban: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addFormSection(JPanel panel, GridBagConstraints gbc, String title, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 18)); // Tăng font cho tiêu đề section
        label.setForeground(new Color(0, 102, 204));
        panel.add(label, gbc);
    }
    
    private void addFormField(JPanel panel, GridBagConstraints gbc, String labelText, JComponent field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 5, 5, 5);
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        panel.add(label, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(field, gbc);
        gbc.weightx = 0.0;
    }
    
    private void clearFields() {
        maNhanVienField.setText("");
        tenNhanVienField.setText("");
        ngaySinhField.setText("");
        gioiTinhCombo.setSelectedIndex(0);
        cmndField.setText("");
        ngayCapField.setText("");
        noiCapField.setText("");
        sdtField.setText("");
        emailField.setText("");
        diaChiField.setText("");
        if (phongBanCombo.getItemCount() > 0) { // Kiểm tra trước khi đặt index
            phongBanCombo.setSelectedIndex(0);
        }
        matKhauField.setText("");
        confirmMatKhauField.setText("");
        ngayBatDauField.setText("");
        luongCoBanField.setText("");
        if (maLoaiNhanVienCombo.getItemCount() > 0) {
            maLoaiNhanVienCombo.setSelectedIndex(0);
        }
    }
    
    private void addEmployeeAccount() {
        // Validate input
        if (!validateInput()) {
            return;
        }
        
        // Collect data
        String maNhanVien = maNhanVienField.getText().trim();
        String tenNhanVien = tenNhanVienField.getText().trim();
        String ngaySinhStr = ngaySinhField.getText().trim();
        String gioiTinh = (String) gioiTinhCombo.getSelectedItem();
        String cmnd = cmndField.getText().trim();
        String ngayCapStr = ngayCapField.getText().trim();
        String noiCap = noiCapField.getText().trim();
        String sdt = sdtField.getText().trim();
        String email = emailField.getText().trim();
        String diaChi = diaChiField.getText().trim();
        String phongBan = (String) phongBanCombo.getSelectedItem(); // Lấy tên phòng ban được chọn
        String matKhau = new String(matKhauField.getPassword());
        String confirmMatKhau = new String(confirmMatKhauField.getPassword());
        String ngayBatDauStr = ngayBatDauField.getText().trim();
        String luongCoBanStr = luongCoBanField.getText().trim();
        String loaiNhanVien = (String) maLoaiNhanVienCombo.getSelectedItem(); // Lấy tên loại nhân viên được chọn
        
        // Validate password match
        if (!matKhau.equals(confirmMatKhau)) {
            JOptionPane.showMessageDialog(this,
                "Mật khẩu xác nhận không khớp.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Parse dates
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date ngaySinh = null;
        Date ngayCap = null;
        Date ngayBatDau = null;
        
        try {
            ngaySinh = dateFormat.parse(ngaySinhStr);
            ngayCap = dateFormat.parse(ngayCapStr);
            ngayBatDau = dateFormat.parse(ngayBatDauStr);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this,
                "Định dạng ngày tháng không hợp lệ (yyyy-MM-dd).",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Parse salary
        double luongCoBan;
        try {
            luongCoBan = Double.parseDouble(luongCoBanStr);
            if (luongCoBan <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Lương cơ bản phải là số dương.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // TODO: Add employee to database
        // For now, just show the collected data
        StringBuilder message = new StringBuilder();
        message.append("Thông tin nhân viên:\n\n");
        message.append("Mã NV: ").append(maNhanVien).append("\n");
        message.append("Tên: ").append(tenNhanVien).append("\n");
        message.append("Ngày sinh: ").append(ngaySinhStr).append("\n");
        message.append("Giới tính: ").append(gioiTinh).append("\n");
        message.append("CMND: ").append(cmnd).append("\n");
        message.append("Ngày cấp: ").append(ngayCapStr).append("\n");
        message.append("Nơi cấp: ").append(noiCap).append("\n");
        message.append("SĐT: ").append(sdt).append("\n");
        message.append("Email: ").append(email).append("\n");
        message.append("Địa chỉ: ").append(diaChi).append("\n");
        message.append("Phòng ban: ").append(phongBan).append("\n"); // Sử dụng tên phòng ban
        message.append("Ngày bắt đầu: ").append(ngayBatDauStr).append("\n");
        message.append("Lương cơ bản: ").append(String.format("%,.0f VNĐ", luongCoBan)).append("\n");
        message.append("Loại nhân viên: ").append(loaiNhanVien);
        
        JOptionPane.showMessageDialog(this,
            message.toString(),
            "Thông tin nhân viên",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private boolean validateInput() {
        // Check empty fields
        if (maNhanVienField.getText().trim().isEmpty() ||
            tenNhanVienField.getText().trim().isEmpty() ||
            ngaySinhField.getText().trim().isEmpty() ||
            cmndField.getText().trim().isEmpty() ||
            ngayCapField.getText().trim().isEmpty() ||
            noiCapField.getText().trim().isEmpty() ||
            sdtField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() ||
            diaChiField.getText().trim().isEmpty() ||
            new String(matKhauField.getPassword()).isEmpty() ||
            new String(confirmMatKhauField.getPassword()).isEmpty() ||
            ngayBatDauField.getText().trim().isEmpty() ||
            luongCoBanField.getText().trim().isEmpty() ||
            maLoaiNhanVienCombo.getSelectedItem() == null ||
            phongBanCombo.getSelectedItem() == null) { // Kiểm tra phòng ban đã chọn chưa
            
            JOptionPane.showMessageDialog(this,
                "Vui lòng điền đầy đủ thông tin và chọn loại nhân viên/phòng ban.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate email
        if (!emailField.getText().trim().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this,
                "Email không hợp lệ.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate phone number
        if (!sdtField.getText().trim().matches("^\\d{10}$")) {
            JOptionPane.showMessageDialog(this,
                "Số điện thoại phải có 10 chữ số.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validate CMND
        if (!cmndField.getText().trim().matches("^\\d{9}$|^\\d{12}$")) {
            JOptionPane.showMessageDialog(this,
                "CMND phải có 9 hoặc 12 chữ số.",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // TODO: Add validation for MaNV if needed
        
        return true;
    }
} 