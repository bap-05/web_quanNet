package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import util.DBConnect;

public class CustomerListGui extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JButton addButton, editButton, deleteButton, searchButton;
    
    private String formatMoney(double amount) {
        return String.format("%,.0f VNĐ", amount);
    }
    
    private String formatPlayTime(double hours) {
        return String.format("%.1f giờ", hours);
    }
    
    private double parsePlayTime(String formattedTime) {
        try {
            return Double.parseDouble(formattedTime.replace(" giờ", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    private double parseMoney(String formattedMoney) {
        try {
            return Double.parseDouble(formattedMoney.replace(" VNĐ", "").replace(",", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    public CustomerListGui() {
        initComponents();
        addEventListeners();
        loadDataFromDatabase();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));
        
        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(new Color(245, 245, 245));
        JLabel titleLabel = new JLabel("Danh sách khách hàng");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(33, 33, 33));
        titlePanel.add(titleLabel);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        
        // Thanh tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(245, 245, 245));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        searchField = new JTextField(25);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        searchButton = createStyledButton("Tìm kiếm", new Color(0, 120, 212));
        JButton refreshButton = createStyledButton("Làm mới", new Color(76, 175, 80));
        
        JLabel searchLabel = new JLabel("Tìm kiếm:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        
        // Bảng khách hàng
        String[] columnNames = {"Mã KH", "Họ tên", "Số điện thoại", "Email", "Số giờ chơi", "Số dư", "Loại khách hàng"};
        Object[][] data = {
            {"KH0001", "Phạm Văn C", "0123456789", "phamc@example.com", 0.0, 100000.0, "Khách thường"},
            {"KH0002", "Lê Thị D", "0987654321", "led@example.com", 0.0, 200000.0, "Khách thường"}
        };
        
        model = new DefaultTableModel(data, columnNames);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(35);
        table.setShowGrid(false);
        table.setIntercellSpacing(new java.awt.Dimension(0, 0));
        
        // Tùy chỉnh header của bảng
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(240, 240, 240));
        header.setForeground(new Color(33, 33, 33));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(200, 200, 200)));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        scrollPane.setBackground(Color.WHITE);
        
        // Panel chức năng
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionPanel.setBackground(new Color(245, 245, 245));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        addButton = createStyledButton("Thêm", new Color(76, 175, 80));
        editButton = createStyledButton("Sửa", new Color(255, 152, 0));
        deleteButton = createStyledButton("Xóa", new Color(244, 67, 54));
        
        actionPanel.add(addButton);
        actionPanel.add(editButton);
        actionPanel.add(deleteButton);
        
        // Add components to main panel
        add(titlePanel, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);
        
        // Add refresh button action
        refreshButton.addActionListener(e -> loadDataFromDatabase());
    }
    
    private void addEventListeners() {
        searchButton.addActionListener(e -> {
            String searchText = searchField.getText().trim();
            if (!searchText.isEmpty()) {
                searchCustomers(searchText);
            }
        });
        
        addButton.addActionListener(e -> showAddCustomerDialog());
        
        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                showEditCustomerDialog(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng chọn một khách hàng để sửa",
                    "Thông báo",
                    JOptionPane.WARNING_MESSAGE);
            }
        });
        
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                deleteCustomer(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Vui lòng chọn một khách hàng để xóa",
                    "Thông báo",
                    JOptionPane.WARNING_MESSAGE);
            }
        });
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void loadDataFromDatabase() {
        try {
            // Clear existing data
            model.setRowCount(0);
            
            // SQL query to get customer data
            String sql = "SELECT kh.maKhachHang, kh.tenKhachHang, kh.sdt, kh.email, " +
                        "kh.soGioChoi, kh.soDu, lkh.tenLoaiKhachHang " +
                        "FROM KhachHang kh " +
                        "LEFT JOIN LoaiKhachHang lkh ON kh.maLoaiKhachHang = lkh.maLoaiKhachHang " +
                        "ORDER BY kh.maKhachHang";
            
            try (Connection conn = DBConnect.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("maKhachHang"));
                    row.add(rs.getString("tenKhachHang"));
                    row.add(rs.getString("sdt"));
                    row.add(rs.getString("email"));
                    row.add(formatPlayTime(rs.getDouble("soGioChoi")));
                    row.add(formatMoney(rs.getDouble("soDu")));
                    row.add(rs.getString("tenLoaiKhachHang"));
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi khi tải dữ liệu từ database: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshTableData() {
        // Store the selected row
        int selectedRow = table.getSelectedRow();
        
        // Reload data from database
        loadDataFromDatabase();
        
        // Restore selection if possible
        if (selectedRow >= 0 && selectedRow < table.getRowCount()) {
            table.setRowSelectionInterval(selectedRow, selectedRow);
        }
    }
    
    private boolean customerExists(String maKH) {
        try (Connection conn = DBConnect.getConnection()) {
            String sql = "SELECT COUNT(*) FROM KhachHang WHERE maKhachHang = ?";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, maKH);
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private boolean isCustomerUsingComputer(String maKH) {
        try (Connection conn = DBConnect.getConnection()) {
            String sql = "SELECT COUNT(*) FROM LichSuSuDung " +
                        "WHERE maKhachHang = ? AND thoiGianRa IS NULL";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, maKH);
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private boolean phoneExists(String sdt, String excludeMaKH) {
        try (Connection conn = DBConnect.getConnection()) {
            String sql = "SELECT COUNT(*) FROM KhachHang WHERE sdt = ? AND maKhachHang != ?";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, sdt);
                stmt.setString(2, excludeMaKH != null ? excludeMaKH : "");
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private boolean emailExists(String email, String excludeMaKH) {
        try (Connection conn = DBConnect.getConnection()) {
            String sql = "SELECT COUNT(*) FROM KhachHang WHERE email = ? AND maKhachHang != ?";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, email);
                stmt.setString(2, excludeMaKH != null ? excludeMaKH : "");
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    private void saveCustomerToDatabase(String maKH, String tenKH, String sdt, String email, double soGioChoi, double soDu, String loaiKH) {
        try (Connection conn = DBConnect.getConnection()) {
            // Check if customer already exists
            if (customerExists(maKH)) {
                JOptionPane.showMessageDialog(this,
                    "Mã khách hàng đã tồn tại",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if phone number already exists
            if (phoneExists(sdt, null)) {
                JOptionPane.showMessageDialog(this,
                    "Số điện thoại đã được sử dụng",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if email already exists
            if (emailExists(email, null)) {
                JOptionPane.showMessageDialog(this,
                    "Email đã được sử dụng",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get maLoaiKhachHang based on tenLoaiKhachHang
            String maLoaiKH = "LK0001"; // Default to Khách thường
            if (loaiKH.equals("Thành viên")) {
                maLoaiKH = "LK0002";
            }
            
            String sql = "INSERT INTO KhachHang (maKhachHang, tenKhachHang, sdt, email, matKhau, soGioChoi, soDu, maLoaiKhachHang) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, maKH);
                stmt.setString(2, tenKH);
                stmt.setString(3, sdt);
                stmt.setString(4, email);
                stmt.setString(5, "123456"); // Default password
                stmt.setDouble(6, soGioChoi);
                stmt.setDouble(7, soDu);
                stmt.setString(8, maLoaiKH);
                
                stmt.executeUpdate();
                
                // Refresh table data
                refreshTableData();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi khi thêm khách hàng: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateCustomerInDatabase(String maKH, String tenKH, String sdt, String email, double soGioChoi, double soDu, String loaiKH) {
        Connection conn = null;
        try {
            conn = DBConnect.getConnection();
            
            // Check if customer exists
            String checkSql = "SELECT COUNT(*) FROM KhachHang WHERE maKhachHang = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, maKH);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    JOptionPane.showMessageDialog(this,
                        "Không tìm thấy khách hàng",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Check if phone number already exists
            String phoneSql = "SELECT COUNT(*) FROM KhachHang WHERE sdt = ? AND maKhachHang != ?";
            try (PreparedStatement phoneStmt = conn.prepareStatement(phoneSql)) {
                phoneStmt.setString(1, sdt);
                phoneStmt.setString(2, maKH);
                ResultSet rs = phoneStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Số điện thoại đã được sử dụng",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Check if email already exists
            String emailSql = "SELECT COUNT(*) FROM KhachHang WHERE email = ? AND maKhachHang != ?";
            try (PreparedStatement emailStmt = conn.prepareStatement(emailSql)) {
                emailStmt.setString(1, email);
                emailStmt.setString(2, maKH);
                ResultSet rs = emailStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Email đã được sử dụng",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Get maLoaiKhachHang based on tenLoaiKhachHang
            String maLoaiKH = "LK0001"; // Default to Khách thường
            if (loaiKH.equals("Thành viên")) {
                maLoaiKH = "LK0002";
            }
            
            // Update customer information
            String updateSql = "UPDATE KhachHang SET tenKhachHang = ?, sdt = ?, email = ?, " +
                             "soGioChoi = ?, soDu = ?, maLoaiKhachHang = ? " +
                             "WHERE maKhachHang = ?";
            
            try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                updateStmt.setString(1, tenKH);
                updateStmt.setString(2, sdt);
                updateStmt.setString(3, email);
                updateStmt.setDouble(4, soGioChoi);
                updateStmt.setDouble(5, soDu);
                updateStmt.setString(6, maLoaiKH);
                updateStmt.setString(7, maKH);
                
                int rowsAffected = updateStmt.executeUpdate();
                if (rowsAffected > 0) {
                    // Refresh table data only if update was successful
                    refreshTableData();
                    JOptionPane.showMessageDialog(this,
                        "Cập nhật thông tin khách hàng thành công",
                        "Thông báo",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi khi cập nhật khách hàng: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private void deleteCustomerFromDatabase(String maKH) {
        try (Connection conn = DBConnect.getConnection()) {
            // Check if customer exists
            if (!customerExists(maKH)) {
                JOptionPane.showMessageDialog(this,
                    "Không tìm thấy khách hàng",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String sql = "DELETE FROM KhachHang WHERE maKhachHang = ?";
            
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, maKH);
                stmt.executeUpdate();
                
                // Refresh table data
                refreshTableData();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi khi xóa khách hàng: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String generateCustomerId() {
        try (Connection conn = DBConnect.getConnection()) {
            String sql = "SELECT MAX(CAST(SUBSTRING(maKhachHang, 3, 4) AS INT)) AS maxId FROM KhachHang WHERE maKhachHang LIKE 'KH%'";
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int maxId = rs.getInt("maxId");
                    return String.format("KH%04d", maxId + 1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "KH0001"; // Default if no existing customers or error
    }
    
    private boolean validateInput(String tenKH, String sdt, String email, String soGioChoi, String soDu) {
        if (tenKH.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập họ tên khách hàng",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!sdt.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this,
                "Số điện thoại phải có 10 chữ số",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this,
                "Email không hợp lệ",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double gioChoi = Double.parseDouble(soGioChoi);
            if (gioChoi < 0) {
                JOptionPane.showMessageDialog(this,
                    "Số giờ chơi không được âm",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Số giờ chơi không hợp lệ",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double du = Double.parseDouble(soDu);
            if (du < 0) {
                JOptionPane.showMessageDialog(this,
                    "Số dư không được âm",
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Số dư không hợp lệ",
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void showAddCustomerDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Thêm khách hàng mới", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 16);
        
        JLabel maLabel = new JLabel("Mã KH:");
        maLabel.setFont(labelFont);
        JTextField maField = new JTextField(generateCustomerId());
        maField.setFont(fieldFont);
        maField.setEditable(false);
        
        JLabel tenLabel = new JLabel("Họ tên:");
        tenLabel.setFont(labelFont);
        JTextField tenField = new JTextField();
        tenField.setFont(fieldFont);
        
        JLabel sdtLabel = new JLabel("Số điện thoại:");
        sdtLabel.setFont(labelFont);
        JTextField sdtField = new JTextField();
        sdtField.setFont(fieldFont);
        
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        JTextField emailField = new JTextField();
        emailField.setFont(fieldFont);
        
        JLabel soGioChoiLabel = new JLabel("Số giờ chơi:");
        soGioChoiLabel.setFont(labelFont);
        JTextField soGioChoiField = new JTextField("0.0");
        soGioChoiField.setFont(fieldFont);
        
        JLabel soDuLabel = new JLabel("Số dư:");
        soDuLabel.setFont(labelFont);
        JTextField soDuField = new JTextField("0.0");
        soDuField.setFont(fieldFont);
        
        JLabel loaiKHLabel = new JLabel("Loại khách hàng:");
        loaiKHLabel.setFont(labelFont);
        JComboBox<String> loaiKHCombo = new JComboBox<>(new String[]{"Khách thường", "Thành viên"});
        loaiKHCombo.setFont(fieldFont);
        
        inputPanel.add(maLabel);
        inputPanel.add(maField);
        inputPanel.add(tenLabel);
        inputPanel.add(tenField);
        inputPanel.add(sdtLabel);
        inputPanel.add(sdtField);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);
        inputPanel.add(soGioChoiLabel);
        inputPanel.add(soGioChoiField);
        inputPanel.add(soDuLabel);
        inputPanel.add(soDuField);
        inputPanel.add(loaiKHLabel);
        inputPanel.add(loaiKHCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Lưu");
        JButton cancelButton = new JButton("Hủy");
        saveButton.setFont(labelFont);
        cancelButton.setFont(labelFont);
        
        saveButton.addActionListener(e -> {
            try {
                String maKH = maField.getText();
                String tenKH = tenField.getText();
                String sdt = sdtField.getText();
                String email = emailField.getText();
                String soGioChoi = soGioChoiField.getText();
                String soDu = soDuField.getText();
                
                if (!validateInput(tenKH, sdt, email, soGioChoi, soDu)) {
                    return;
                }
                
                double gioChoi = Double.parseDouble(soGioChoi);
                double du = Double.parseDouble(soDu);
                String loaiKH = loaiKHCombo.getSelectedItem().toString();
                
                // Save to database and refresh table
                saveCustomerToDatabase(maKH, tenKH, sdt, email, gioChoi, du, loaiKH);
                
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, 
                    "Vui lòng nhập số hợp lệ cho số giờ chơi và số dư", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(inputPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void showEditCustomerDialog(int row) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Sửa thông tin khách hàng", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 16);
        
        JLabel maLabel = new JLabel("Mã KH:");
        maLabel.setFont(labelFont);
        JTextField maField = new JTextField(model.getValueAt(row, 0).toString());
        maField.setFont(fieldFont);
        maField.setEditable(false);
        
        JLabel tenLabel = new JLabel("Họ tên:");
        tenLabel.setFont(labelFont);
        JTextField tenField = new JTextField(model.getValueAt(row, 1).toString());
        tenField.setFont(fieldFont);
        
        JLabel sdtLabel = new JLabel("Số điện thoại:");
        sdtLabel.setFont(labelFont);
        JTextField sdtField = new JTextField(model.getValueAt(row, 2).toString());
        sdtField.setFont(fieldFont);
        
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        JTextField emailField = new JTextField(model.getValueAt(row, 3).toString());
        emailField.setFont(fieldFont);
        
        JLabel soGioChoiLabel = new JLabel("Số giờ chơi:");
        soGioChoiLabel.setFont(labelFont);
        JTextField soGioChoiField = new JTextField(String.valueOf(parsePlayTime(model.getValueAt(row, 4).toString())));
        soGioChoiField.setFont(fieldFont);
        
        JLabel soDuLabel = new JLabel("Số dư:");
        soDuLabel.setFont(labelFont);
        JTextField soDuField = new JTextField(String.valueOf(parseMoney(model.getValueAt(row, 5).toString())));
        soDuField.setFont(fieldFont);
        
        JLabel loaiKHLabel = new JLabel("Loại khách hàng:");
        loaiKHLabel.setFont(labelFont);
        JComboBox<String> loaiKHCombo = new JComboBox<>(new String[]{"Khách thường", "Thành viên"});
        loaiKHCombo.setSelectedItem(model.getValueAt(row, 6).toString());
        loaiKHCombo.setFont(fieldFont);
        
        inputPanel.add(maLabel);
        inputPanel.add(maField);
        inputPanel.add(tenLabel);
        inputPanel.add(tenField);
        inputPanel.add(sdtLabel);
        inputPanel.add(sdtField);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);
        inputPanel.add(soGioChoiLabel);
        inputPanel.add(soGioChoiField);
        inputPanel.add(soDuLabel);
        inputPanel.add(soDuField);
        inputPanel.add(loaiKHLabel);
        inputPanel.add(loaiKHCombo);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Lưu");
        JButton cancelButton = new JButton("Hủy");
        saveButton.setFont(labelFont);
        cancelButton.setFont(labelFont);
        
        saveButton.addActionListener(e -> {
            try {
                String maKH = maField.getText();
                String tenKH = tenField.getText();
                String sdt = sdtField.getText();
                String email = emailField.getText();
                String soGioChoi = soGioChoiField.getText();
                String soDu = soDuField.getText();
                
                if (!validateInput(tenKH, sdt, email, soGioChoi, soDu)) {
                    return;
                }
                
                double gioChoi = Double.parseDouble(soGioChoi);
                double du = Double.parseDouble(soDu);
                String loaiKH = loaiKHCombo.getSelectedItem().toString();
                
                // Update in database and refresh table
                updateCustomerInDatabase(maKH, tenKH, sdt, email, gioChoi, du, loaiKH);
                
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, 
                    "Vui lòng nhập số hợp lệ cho số giờ chơi và số dư", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cancelButton.addActionListener(e -> dialog.dispose());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(inputPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void deleteCustomer(int row) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa khách hàng này?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            String maKH = model.getValueAt(row, 0).toString();
            
            // Delete from database and refresh table
            deleteCustomerFromDatabase(maKH);
        }
    }
    
    private void searchCustomers(String searchText) {
        searchText = searchText.toLowerCase();
        for (int i = 0; i < model.getRowCount(); i++) {
            boolean found = false;
            for (int j = 0; j < model.getColumnCount(); j++) {
                String cellValue = model.getValueAt(i, j).toString().toLowerCase();
                if (cellValue.contains(searchText)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                ((DefaultTableModel) table.getModel()).removeRow(i);
                i--;
            }
        }
    }
} 