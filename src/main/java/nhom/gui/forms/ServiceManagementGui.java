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

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class ServiceManagementGui extends JPanel {
    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(200, 200, 200); // Light border
    
    public ServiceManagementGui() {
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel("Quản lý dịch vụ");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(textColor);
        titlePanel.add(titleLabel);
        
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(bgColor);
        
        // Form thêm/sửa dịch vụ
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(bgColor);
        formPanel.setBorder(BorderFactory.createTitledBorder(
            new LineBorder(borderColor, 1),
            "Thông tin dịch vụ",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            textColor
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Mã dịch vụ
        JLabel idLabel = new JLabel("Mã dịch vụ:");
        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(idLabel, gbc);
        
        JTextField idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 14));
        idField.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        formPanel.add(idField, gbc);
        
        // Tên dịch vụ
        JLabel nameLabel = new JLabel("Tên dịch vụ:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(nameLabel, gbc);
        
        JTextField nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        nameField.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        // Giá
        JLabel priceLabel = new JLabel("Giá:");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(priceLabel, gbc);
        
        JTextField priceField = new JTextField();
        priceField.setFont(new Font("Arial", Font.PLAIN, 14));
        priceField.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        formPanel.add(priceField, gbc);
        
        // Nút thao tác
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(bgColor);
        
        JButton addButton = createButton("Thêm");
        JButton editButton = createButton("Sửa");
        JButton deleteButton = createButton("Xóa");
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Bảng danh sách dịch vụ
        String[] columnNames = {"Mã dịch vụ", "Tên dịch vụ", "Giá"};
        Object[][] data = {
            {"DV001", "Nước ngọt", "15,000"},
            {"DV002", "Mì tôm", "20,000"},
            {"DV003", "Bánh mì", "10,000"}
        };
        
        JTable table = new JTable(data, columnNames);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Layout
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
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
} 