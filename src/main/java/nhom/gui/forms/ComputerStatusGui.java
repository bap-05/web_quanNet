package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

import util.DBConnect;
import model.MayTinh;
import model.Computer;
import model.Customer;
import nhom.bll.ComputerBll;
import nhom.bll.impl.ComputerBllImpl;

public class ComputerStatusGui extends JPanel {
    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(150, 150, 150); // Light border
    
    private JComboBox<String> roomCombo;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel idValue;
    private JComboBox<String> statusCombo;
    private JLabel userValue;
    private String maNhanVien;
    private ComputerBll computerBll;
    
    public ComputerStatusGui(String maNhanVien) {
        this.maNhanVien = maNhanVien;
        this.computerBll = new ComputerBllImpl();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel("Cập nhật trạng thái máy tính");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(textColor);
        titlePanel.add(titleLabel);
        
        // Panel chính
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainPanel.setBackground(bgColor);
        
        // Panel trái - Danh sách máy tính
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(bgColor);
        leftPanel.setBorder(new EmptyBorder(0, 0, 0, 10));
        
        // Thanh công cụ
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolPanel.setBackground(bgColor);
        
        roomCombo = new JComboBox<>();
        roomCombo.addItem("Tất cả phòng");
        roomCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        roomCombo.setPreferredSize(new Dimension(150, 35));
        roomCombo.addActionListener(e -> filterByRoom());
        
        JButton refreshButton = createButton("Làm mới");
        refreshButton.addActionListener(e -> reloadAll());
        
        toolPanel.add(new JLabel("Phòng:"));
        toolPanel.add(roomCombo);
        toolPanel.add(refreshButton);
        
        // Bảng danh sách máy tính
        String[] columnNames = {"Mã máy", "Tên máy", "Tên khu", "Trạng thái", "Người dùng", "Thời gian sử dụng", "Thành tiền"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        // Thêm sự kiện click vào bảng
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    String maMay = (String) table.getValueAt(row, 0);
                    try {
                        MayTinh mayTinh = getMayTinhByMa(maMay);
                        if (mayTinh != null) {
                            idValue.setText(mayTinh.getMaMay());
                            statusCombo.setSelectedItem(mayTinh.getTrangThai());
                            userValue.setText(mayTinh.getTenNguoiDung() != null ? mayTinh.getTenNguoiDung() : "");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(ComputerStatusGui.this, 
                            "Lỗi khi lấy thông tin máy: " + ex.getMessage(), 
                            "Lỗi", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        leftPanel.add(toolPanel, BorderLayout.NORTH);
        leftPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel phải - Cập nhật trạng thái
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(bgColor);
        rightPanel.setBorder(new EmptyBorder(0, 10, 0, 0));
        
        // Form cập nhật
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(bgColor);
        formPanel.setBorder(BorderFactory.createTitledBorder(
            new LineBorder(borderColor, 1),
            "Cập nhật trạng thái",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            textColor
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Mã máy
        JLabel idLabel = new JLabel("Mã máy:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(idLabel, gbc);
        
        idValue = new JLabel("");
        idValue.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        formPanel.add(idValue, gbc);
        
        // Trạng thái
        JLabel statusLabel = new JLabel("Trạng thái:");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(statusLabel, gbc);
        
        statusCombo = new JComboBox<>(new String[]{"Còn trống", "Đang thuê", "Đã đặt trước", "Đang hư"});
        statusCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        statusCombo.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        formPanel.add(statusCombo, gbc);
        
        // Người dùng
        JLabel userLabel = new JLabel("Người dùng:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(userLabel, gbc);
        
        userValue = new JLabel("");
        userValue.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        formPanel.add(userValue, gbc);
        
        // Nút cập nhật
        JButton updateButton = createButton("Cập nhật");
        updateButton.addActionListener(e -> handleUpdate());
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(bgColor);
        buttonPanel.add(updateButton);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        rightPanel.add(formPanel, BorderLayout.NORTH);
        
        // Layout
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        
        add(titlePanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        
        // Timer để cập nhật thời gian sử dụng mỗi phút
        javax.swing.Timer timer = new javax.swing.Timer(60000, e -> updateUsageTime());
        timer.start();
    }
    
    private void loadData() {
        try {
            // Load danh sách phòng
            List<String> danhSachPhong = getDanhSachPhong();
            roomCombo.removeAllItems();
            roomCombo.addItem("Tất cả phòng");
            for (String phong : danhSachPhong) {
                roomCombo.addItem(phong);
            }
            
            // Load danh sách máy tính
            String selectedPhong = (String) roomCombo.getSelectedItem();
            List<MayTinh> danhSachMayTinh = getDanhSachMayTinh(selectedPhong);
            
            // Cập nhật bảng
            tableModel.setRowCount(0);
            for (MayTinh mayTinh : danhSachMayTinh) {
                double usedHours = mayTinh.calculateCurrentUsageTime();
                double cost = mayTinh.calculateCurrentCost();
                Object[] row = {
                    mayTinh.getMaMay(),
                    mayTinh.getTenMay(),
                    mayTinh.getTenKhu(),
                    mayTinh.getTrangThai(),
                    mayTinh.getTenNguoiDung() != null ? mayTinh.getTenNguoiDung() : "",
                    String.format("%.2f giờ", usedHours),
                    String.format("%,.0f đ", cost)
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi tải dữ liệu: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleUpdate() {
        String maMay = idValue.getText();
        if (maMay.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn máy tính cần cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String trangThai = (String) statusCombo.getSelectedItem();
        
        boolean success;
        if (trangThai.equals("Đang thuê")) {
            // Show dialog to select customer
            String maKhachHang = showCustomerSelectionDialog();
            if (maKhachHang != null) {
                success = computerBll.startComputer(maMay, maKhachHang);
            } else {
                return; // User cancelled
            }
        } else if (trangThai.equals("Còn trống")) {
            success = computerBll.stopComputer(maMay);
        } else {
            success = computerBll.updateComputerStatus(maMay, trangThai);
        }
        if (success) {
            JOptionPane.showMessageDialog(this, "Cập nhật trạng thái thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            loadData(); // Tải lại dữ liệu sau khi cập nhật
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật trạng thái thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String showCustomerSelectionDialog() {
        try {
            // Get list of customers
            List<Customer> customers = getCustomerList();
            if (customers.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có khách hàng nào trong hệ thống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            // Create panel with customer selection and hours input
            JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
            
            // Customer selection
            JComboBox<String> customerCombo = new JComboBox<>();
            for (Customer customer : customers) {
                customerCombo.addItem(customer.getMaKhachHang() + " - " + customer.getTenKhachHang());
            }
            
            // Hours input
            JTextField hoursField = new JTextField("1.0");
            
            panel.add(new JLabel("Chọn khách hàng:"));
            panel.add(customerCombo);
            panel.add(new JLabel("Số giờ chơi:"));
            panel.add(hoursField);

            // Show dialog
            int result = JOptionPane.showConfirmDialog(this,
                panel,
                "Thông tin thuê máy",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    double hours = Double.parseDouble(hoursField.getText());
                    if (hours <= 0) {
                        JOptionPane.showMessageDialog(this, "Số giờ chơi phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                        return null;
                    }
                    
                    String selected = (String) customerCombo.getSelectedItem();
                    String customerId = selected.split(" - ")[0];
                    
                    // Update the used time
                    computerBll.updateUsedTime(idValue.getText(), hours);
                    
                    return customerId;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Số giờ chơi không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi khi lấy danh sách khách hàng: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    private List<Customer> getCustomerList() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT kh.maKhachHang, kh.tenKhachHang, kh.sdt, kh.email, kh.matKhau, " +
                    "kh.soGioChoi, kh.soDu, kh.maLoaiKhachHang, lkh.tenLoaiKhachHang " +
                    "FROM KhachHang kh " +
                    "LEFT JOIN LoaiKhachHang lkh ON kh.maLoaiKhachHang = lkh.maLoaiKhachHang " +
                    "ORDER BY kh.maKhachHang";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setMaKhachHang(rs.getString("maKhachHang"));
                customer.setTenKhachHang(rs.getString("tenKhachHang"));
                customer.setSdt(rs.getString("sdt"));
                customer.setEmail(rs.getString("email"));
                customer.setMatKhau(rs.getString("matKhau"));
                customer.setSoGioChoi(rs.getDouble("soGioChoi"));
                customer.setSoDu(rs.getDouble("soDu"));
                customer.setMaLoaiKhachHang(rs.getString("maLoaiKhachHang"));
                customer.setTenLoaiKhachHang(rs.getString("tenLoaiKhachHang"));
                customers.add(customer);
            }
        }
        return customers;
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(primaryColor);
        button.setBorder(null);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }
    
    private List<String> getDanhSachPhong() throws SQLException {
        List<String> danhSachPhong = new ArrayList<>();
        String sql = "SELECT DISTINCT tenKhu FROM KhuVuc";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                danhSachPhong.add(rs.getString("tenKhu"));
            }
        }
        return danhSachPhong;
    }

    private List<MayTinh> getDanhSachMayTinh(String phong) throws SQLException {
        List<MayTinh> danhSachMayTinh = new ArrayList<>();
        String sql = "SELECT m.*, k.tenKhu FROM MayTinh m " +
                    "JOIN KhuVuc k ON m.maKhu = k.maKhu " +
                    (phong != null && !phong.equals("Tất cả phòng") ? 
                    "WHERE k.tenKhu = ?" : "");
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            if (phong != null && !phong.equals("Tất cả phòng")) {
                stmt.setString(1, phong);
            }
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    MayTinh mayTinh = new MayTinh();
                    mayTinh.setMaMay(rs.getString("maMay"));
                    mayTinh.setTenMay(rs.getString("maMay")); // Sử dụng mã máy làm tên máy
                    mayTinh.setTenKhu(rs.getString("tenKhu")); // Lấy tên khu từ kết quả truy vấn
                    mayTinh.setTrangThai(rs.getString("trangThai"));
                    mayTinh.setTenNguoiDung(null); // Có thể thêm thông tin người dùng nếu cần
                    danhSachMayTinh.add(mayTinh);
                }
            }
        }
        return danhSachMayTinh;
    }

    private MayTinh getMayTinhByMa(String maMay) throws SQLException {
        String sql = "SELECT m.*, k.tenKhu FROM MayTinh m " +
                    "JOIN KhuVuc k ON m.maKhu = k.maKhu " +
                    "WHERE m.maMay = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, maMay);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    MayTinh mayTinh = new MayTinh();
                    mayTinh.setMaMay(rs.getString("maMay"));
                    mayTinh.setTenMay(rs.getString("maMay"));
                    mayTinh.setTenKhu(rs.getString("tenKhu"));
                    mayTinh.setTrangThai(rs.getString("trangThai"));
                    mayTinh.setTenNguoiDung(rs.getString("maKhachHang")); // Sử dụng mã khách hàng
                    return mayTinh;
                }
            }
        }
        return null;
    }

    private boolean updateTrangThaiMayTinh(String maMay, String trangThai) throws SQLException {
        String sql = "UPDATE MayTinh SET trangThai = ? WHERE maMay = ?";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, trangThai);
            stmt.setString(2, maMay);
            
            return stmt.executeUpdate() > 0;
        }
    }

    // Hàm lọc theo phòng
    private void filterByRoom() {
        try {
            String selectedPhong = (String) roomCombo.getSelectedItem();
            List<MayTinh> danhSachMayTinh = getDanhSachMayTinh(selectedPhong);
            tableModel.setRowCount(0);
            for (MayTinh mayTinh : danhSachMayTinh) {
                double usedHours = mayTinh.calculateCurrentUsageTime();
                double cost = mayTinh.calculateCurrentCost();
                Object[] row = {
                    mayTinh.getMaMay(),
                    mayTinh.getTenMay(),
                    mayTinh.getTenKhu(),
                    mayTinh.getTrangThai(),
                    mayTinh.getTenNguoiDung() != null ? mayTinh.getTenNguoiDung() : "",
                    String.format("%.2f giờ", usedHours),
                    String.format("%,.0f đ", cost)
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi lọc dữ liệu: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Hàm làm mới toàn bộ (reload lại danh sách phòng và máy tính)
    private void reloadAll() {
        loadData();
    }

    private void updateUsageTime() {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String maMay = (String) tableModel.getValueAt(i, 0);
            try {
                Computer computer = computerBll.getComputerById(maMay);
                if (computer != null && "Đang thuê".equals(computer.getStatus())) {
                    double usedHours = computer.calculateCurrentUsageTime();
                    double cost = computer.calculateCurrentCost();
                    tableModel.setValueAt(String.format("%.2f giờ", usedHours), i, 5);
                    tableModel.setValueAt(String.format("%,.0f đ", cost), i, 6);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
} 