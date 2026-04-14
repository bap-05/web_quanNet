package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import model.Invoice;
import nhom.bll.InvoiceBll;

public class InvoiceExportGui extends JPanel {

    private JTextField customerField;
    private JButton searchButton;
    private JTable invoiceTable;
    private DefaultTableModel tableModel;

    private InvoiceBll invoiceBll;

    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(150, 150, 150); // Đổi màu viền sang xám đậm hơn
    private Color lightPrimaryColor = new Color(178, 235, 242); // Light Cyan for subtle backgrounds

    public InvoiceExportGui() {
        invoiceBll = new InvoiceBll(); // Khởi tạo BLL
        initComponents();
        loadInitialData(); // Tải dữ liệu ban đầu
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(bgColor);

        JLabel titleLabel = new JLabel("Xuất hóa đơn");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 34));
        titleLabel.setForeground(primaryColor);
        titlePanel.add(titleLabel);

        add(titlePanel, BorderLayout.NORTH);

        // Panel nội dung chính
        JPanel contentPanel = new JPanel(new BorderLayout(0, 20));
        contentPanel.setBackground(bgColor);

        // Panel bộ lọc
        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBackground(bgColor);
        filterPanel.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(borderColor, 1),
                "Bộ lọc tìm kiếm",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                textColor
        ));
        filterPanel.setPreferredSize(new Dimension(getWidth(), 90));
        filterPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Tên khách hàng
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel customerLabel = new JLabel("Tên khách hàng:");
        customerLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        filterPanel.add(customerLabel, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        customerField = new JTextField(30);
        customerField.setFont(new Font("Arial", Font.PLAIN, 15));
        filterPanel.add(customerField, gbc);

        // Nút tìm kiếm
        gbc.gridx = 3;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        searchButton = new JButton("Tìm kiếm");
        searchButton.setFont(new Font("Arial", Font.BOLD, 15));
        searchButton.setBackground(primaryColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setPreferredSize(new Dimension(100, 30));
        searchButton.setBorder(null);
        filterPanel.add(searchButton, gbc);

        // Panel hiển thị bảng hóa đơn
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(bgColor);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(borderColor, 1),
                "Danh sách hóa đơn",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                textColor
        ));

        String[] columnNames = {"Invoice", "Mã hóa đơn", "Ngày", "Khách hàng", "Số giờ chơi", "Tổng tiền", "Game", "Đồ ăn"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép sửa trực tiếp trên bảng
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return Invoice.class;
                return super.getColumnClass(columnIndex);
            }
        };

        invoiceTable = new JTable(tableModel);
        invoiceTable.removeColumn(invoiceTable.getColumnModel().getColumn(0)); // Ẩn cột Invoice
        invoiceTable.setFont(new Font("Arial", Font.PLAIN, 15));
        invoiceTable.setRowHeight(28);
        JTableHeader tableHeader = invoiceTable.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 16));
        tableHeader.setBackground(primaryColor);
        tableHeader.setForeground(textColor);
        tableHeader.setBorder(BorderFactory.createLineBorder(borderColor));

        JScrollPane scrollPane = new JScrollPane(invoiceTable);
        scrollPane.setBackground(bgColor);
        scrollPane.getViewport().setBackground(bgColor);
        scrollPane.setBorder(new EmptyBorder(10, 0, 0, 0));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Panel chức năng xuất file
        JPanel exportButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        exportButtonPanel.setBackground(bgColor);
        exportButtonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        JButton printInvoiceButton = new JButton("In hóa đơn");
        printInvoiceButton.setFont(new Font("Arial", Font.BOLD, 15));
        printInvoiceButton.setBackground(new Color(52, 152, 219));
        printInvoiceButton.setForeground(Color.WHITE);
        printInvoiceButton.setFocusPainted(false);
        printInvoiceButton.setPreferredSize(new Dimension(100, 30));
        printInvoiceButton.setBorder(null);

        exportButtonPanel.add(printInvoiceButton);

        contentPanel.add(filterPanel, BorderLayout.NORTH);
        contentPanel.add(tablePanel, BorderLayout.CENTER);
        contentPanel.add(exportButtonPanel, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);

        searchButton.addActionListener(e -> performSearch());
        printInvoiceButton.addActionListener(e -> printInvoice());
    }

    private void performSearch() {
        String customerName = customerField.getText().trim();
        try {
            List<Invoice> invoices = invoiceBll.getInvoices(null, null, customerName);
            displayInvoices(invoices);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu hóa đơn: " + e.getMessage(), "Lỗi database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadInitialData() {
        try {
            List<Invoice> invoices = invoiceBll.getInvoices(null, null, null); // Lấy tất cả hóa đơn
            displayInvoices(invoices);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu hóa đơn ban đầu: " + e.getMessage(), "Lỗi database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayInvoices(List<Invoice> invoices) {
        tableModel.setRowCount(0); // Xóa dữ liệu cũ
        if (invoices != null) {
            for (Invoice invoice : invoices) {
                // Tạo chuỗi tên game từ danh sách chi tiết
                StringBuilder gameNames = new StringBuilder();
                for (Invoice.GameDetail game : invoice.getGameDetails()) {
                    if (gameNames.length() > 0) {
                        gameNames.append(", ");
                    }
                    gameNames.append(game.getTenGame());
                }

                // Tạo chuỗi tên đồ ăn từ danh sách chi tiết
                StringBuilder foodNames = new StringBuilder();
                for (Invoice.FoodDetail food : invoice.getFoodDetails()) {
                    if (foodNames.length() > 0) {
                        foodNames.append(", ");
                    }
                    foodNames.append(food.getTenDoAn());
                }

                tableModel.addRow(new Object[]{
                    invoice, // Lưu đối tượng Invoice ở cột đầu tiên
                    invoice.getMaHoaDon(),
                    invoice.getNgayHoaDon(),
                    invoice.getTenKhachHang(),
                    invoice.getSoGioChoi(),
                    invoice.getSoTien(),
                    gameNames.toString(),
                    foodNames.toString()
                });
            }
        }
    }

    private void exportToPdf() {
        // Chức năng xuất PDF đã bị xóa
        JOptionPane.showMessageDialog(this, "Chức năng Xuất PDF đã bị xóa.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    private void exportToExcel() {
        // Chức năng xuất Excel đã bị xóa
        JOptionPane.showMessageDialog(this, "Chức năng Xuất Excel đã bị xóa.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }

    // Phương thức cần triển khai cho chức năng in hóa đơn
    private void printInvoice() {
        int selectedRow = invoiceTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần in.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Lấy đối tượng Invoice từ cột ẩn (cột 0)
        Invoice invoice = (Invoice) tableModel.getValueAt(selectedRow, 0);

        // Create and display the custom invoice details panel
        JPanel invoiceDetailsPanel = createInvoiceDetailsPanel(invoice);
        JOptionPane.showMessageDialog(this, invoiceDetailsPanel, "Thông tin Hóa đơn", JOptionPane.PLAIN_MESSAGE);
    }

    private JPanel createInvoiceDetailsPanel(Invoice invoice) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5); // Padding between components
        
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font valueFont = new Font("Arial", Font.PLAIN, 14);
        Font titleFont = new Font("Arial", Font.BOLD, 16);
        
        int row = 0;
        
        // Add invoice details
        gbc.gridx = 0; gbc.gridy = row++;
        JLabel titleLabel = new JLabel("--- THÔNG TIN HÓA ĐƠN ---");
        titleLabel.setFont(titleFont);
        gbc.gridwidth = 2; // Span across two columns
        panel.add(titleLabel, gbc);
        gbc.gridwidth = 1; // Reset gridwidth
        
        // Thông tin cơ bản
        gbc.gridx = 0; gbc.gridy = row++;
        JLabel maHoaDonLabel = new JLabel("Mã hóa đơn:");
        maHoaDonLabel.setFont(labelFont);
        panel.add(maHoaDonLabel, gbc);
        gbc.gridx = 1;
        JLabel maHoaDonValue = new JLabel(invoice.getMaHoaDon());
        maHoaDonValue.setFont(valueFont);
        panel.add(maHoaDonValue, gbc);
        
        gbc.gridx = 0; gbc.gridy = row++;
        JLabel ngayLabel = new JLabel("Ngày:");
        ngayLabel.setFont(labelFont);
        panel.add(ngayLabel, gbc);
        gbc.gridx = 1;
        JLabel ngayValue = new JLabel(invoice.getNgayHoaDon().toString());
        ngayValue.setFont(valueFont);
        panel.add(ngayValue, gbc);
        
        gbc.gridx = 0; gbc.gridy = row++;
        JLabel khachHangLabel = new JLabel("Khách hàng:");
        khachHangLabel.setFont(labelFont);
        panel.add(khachHangLabel, gbc);
        gbc.gridx = 1;
        JLabel khachHangValue = new JLabel(invoice.getTenKhachHang());
        khachHangValue.setFont(valueFont);
        panel.add(khachHangValue, gbc);
        
        // Thông tin giờ chơi
        if (invoice.getSoGioChoi() > 0) {
            gbc.gridx = 0; gbc.gridy = row++;
            JLabel soGioLabel = new JLabel("Số giờ chơi:");
            soGioLabel.setFont(labelFont);
            panel.add(soGioLabel, gbc);
            gbc.gridx = 1;
            JLabel soGioValue = new JLabel(String.format("%.1f giờ", invoice.getSoGioChoi()));
            soGioValue.setFont(valueFont);
            panel.add(soGioValue, gbc);
        }
        
        // Separator
        gbc.gridx = 0; gbc.gridy = row++;
        gbc.gridwidth = 2;
        panel.add(new JLabel("----------------------------"), gbc);
        gbc.gridwidth = 1;
        
        // Chi tiết game
        List<Invoice.GameDetail> gameDetails = invoice.getGameDetails();
        if (!gameDetails.isEmpty()) {
            gbc.gridx = 0; gbc.gridy = row++;
            gbc.gridwidth = 2;
            JLabel gameTitle = new JLabel("GAME ĐÃ CHƠI");
            gameTitle.setFont(labelFont);
            panel.add(gameTitle, gbc);
            gbc.gridwidth = 1;
            
            for (Invoice.GameDetail game : gameDetails) {
                gbc.gridx = 0; gbc.gridy = row;
                JLabel gameLabel = new JLabel(String.format("- %s (x%d)", 
                    game.getTenGame(), game.getSoLuong()));
                gameLabel.setFont(valueFont);
                panel.add(gameLabel, gbc);
                
                gbc.gridx = 1;
                JLabel priceLabel = new JLabel(String.format("%,.0f đ", game.getThanhTien()));
                priceLabel.setFont(valueFont);
                panel.add(priceLabel, gbc);
                
                row++;
            }
        }
        
        // Chi tiết đồ ăn
        List<Invoice.FoodDetail> foodDetails = invoice.getFoodDetails();
        if (!foodDetails.isEmpty()) {
            gbc.gridx = 0; gbc.gridy = row++;
            gbc.gridwidth = 2;
            JLabel foodTitle = new JLabel("ĐỒ ĂN ĐÃ ĐẶT");
            foodTitle.setFont(labelFont);
            panel.add(foodTitle, gbc);
            gbc.gridwidth = 1;
            
            for (Invoice.FoodDetail food : foodDetails) {
                gbc.gridx = 0; gbc.gridy = row;
                JLabel foodLabel = new JLabel(String.format("- %s (x%d)", 
                    food.getTenDoAn(), food.getSoLuong()));
                foodLabel.setFont(valueFont);
                panel.add(foodLabel, gbc);
                
                gbc.gridx = 1;
                JLabel priceLabel = new JLabel(String.format("%,.0f đ", food.getThanhTien()));
                priceLabel.setFont(valueFont);
                panel.add(priceLabel, gbc);
                
                row++;
            }
        }
        
        // Separator
        gbc.gridx = 0; gbc.gridy = row++;
        gbc.gridwidth = 2;
        panel.add(new JLabel("----------------------------"), gbc);
        gbc.gridwidth = 1;
        
        // Tổng tiền
        gbc.gridx = 0; gbc.gridy = row++;
        JLabel tongTienLabel = new JLabel("TỔNG TIỀN:");
        tongTienLabel.setFont(labelFont);
        panel.add(tongTienLabel, gbc);
        gbc.gridx = 1;
        JLabel tongTienValue = new JLabel(String.format("%,.0f đ", invoice.getSoTien()));
        tongTienValue.setFont(labelFont);
        panel.add(tongTienValue, gbc);
        
        return panel;
    }
} 