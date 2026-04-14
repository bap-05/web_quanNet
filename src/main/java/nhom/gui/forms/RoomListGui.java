package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

import nhom.dal.RoomDal;
import nhom.dal.impl.RoomDalImpl;
import model.Room;

public class RoomListGui extends JPanel {
    private Color primaryColor = new Color(0, 188, 212); // Cyan color
    private Color bgColor = Color.WHITE;        // White background
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(200, 200, 200); // Light border
    
    private RoomDal roomDal;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    
    public RoomListGui() {
        try {
            roomDal = new RoomDalImpl();
            initComponents();
            refreshData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Không thể kết nối đến cơ sở dữ liệu. Vui lòng kiểm tra lại cấu hình kết nối.",
                "Lỗi kết nối",
                JOptionPane.ERROR_MESSAGE);
            System.err.println("Lỗi khi khởi tạo RoomListPanel: " + e.getMessage());
        }
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(bgColor);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Tiêu đề
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel("Danh sách khu vực");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(textColor);
        titlePanel.add(titleLabel);
        
        // Thanh công cụ
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolPanel.setBackground(bgColor);
        toolPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(borderColor, 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        
        JButton searchButton = createButton("Tìm kiếm");
        JButton refreshButton = createButton("Làm mới");
        
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchRooms();
            }
        });
        
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshData();
            }
        });
        
        // Thêm các nút chức năng
        addButton = createButton("Thêm mới");
        editButton = createButton("Sửa");
        deleteButton = createButton("Xóa");
        
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddDialog();
            }
        });
        
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showEditDialog();
            }
        });
        
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRoom();
            }
        });
        
        toolPanel.add(new JLabel("Tìm kiếm:"));
        toolPanel.add(searchField);
        toolPanel.add(searchButton);
        toolPanel.add(refreshButton);
        toolPanel.add(addButton);
        toolPanel.add(editButton);
        toolPanel.add(deleteButton);
        
        // Bảng danh sách khu vực
        String[] columnNames = {"Mã khu", "Tên khu", "Mô tả"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho phép chỉnh sửa bất kỳ cột nào
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Layout
        add(titlePanel, BorderLayout.NORTH);
        add(toolPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }
    
    private void refreshData() {
        try {
            tableModel.setRowCount(0); // Xóa dữ liệu cũ
            List<Room> rooms = roomDal.getAllRooms();
            
            if (rooms != null && !rooms.isEmpty()) {
                for (Room room : rooms) {
                    Object[] row = {
                        room.getMaKhu(),
                        room.getTenKhu(),
                        room.getMoTa()
                    };
                    tableModel.addRow(row);
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Không có dữ liệu khu vực nào được tìm thấy.",
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi tải dữ liệu: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            System.err.println("Lỗi khi tải dữ liệu: " + e.getMessage());
        }
    }
    
    private void searchRooms() {
        try {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Vui lòng nhập từ khóa tìm kiếm.",
                    "Thông báo",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            tableModel.setRowCount(0); // Xóa dữ liệu cũ
            List<Room> rooms = roomDal.searchRooms(keyword);
            
            if (rooms != null && !rooms.isEmpty()) {
                for (Room room : rooms) {
                    Object[] row = {
                        room.getMaKhu(),
                        room.getTenKhu(),
                        room.getMoTa()
                    };
                    tableModel.addRow(row);
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Không tìm thấy khu vực nào phù hợp với từ khóa: " + keyword,
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Lỗi khi tìm kiếm: " + e.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
            System.err.println("Lỗi khi tìm kiếm: " + e.getMessage());
        }
    }
    
    private void showAddDialog() {
        JTextField maKhuField = new JTextField();
        JTextField tenKhuField = new JTextField();
        JTextField moTaField = new JTextField();
        JTextField soMayField = new JTextField();
        JTextField trangThaiField = new JTextField("Hoạt động"); // Mặc định là "Hoạt động"

        Object[] message = {
            "Mã khu:", maKhuField,
            "Tên khu:", tenKhuField,
            "Mô tả:", moTaField,
            "Số máy:", soMayField,
            "Trạng thái:", trangThaiField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Thêm khu vực mới",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                String maKhu = maKhuField.getText().trim();
                String tenKhu = tenKhuField.getText().trim();
                String moTa = moTaField.getText().trim();
                int soMay = Integer.parseInt(soMayField.getText().trim());
                String trangThai = trangThaiField.getText().trim();

                Room room = new Room(maKhu, tenKhu, moTa, soMay, trangThai);

                if (roomDal.addRoom(room)) {
                    JOptionPane.showMessageDialog(this, "Thêm khu vực thành công!");
                    refreshData();
                } else {
                    JOptionPane.showMessageDialog(this, "Thêm khu vực thất bại!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số máy phải là số nguyên!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        }
    }
    
    private void showEditDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khu vực cần sửa!");
            return;
        }

        String maKhu = table.getValueAt(selectedRow, 0).toString();
        String tenKhu = table.getValueAt(selectedRow, 1).toString();
        String moTa = table.getValueAt(selectedRow, 2).toString();
        int soMay = 0; // Lấy từ database
        String trangThai = "Hoạt động"; // Lấy từ database

        try {
            Room currentRoom = roomDal.getRoomById(maKhu);
            if (currentRoom != null) {
                soMay = currentRoom.getSoMay();
                trangThai = currentRoom.getTrangThai();
            }
        } catch (Exception ex) {
            System.err.println("Lỗi khi lấy thông tin khu vực: " + ex.getMessage());
        }

        JTextField tenKhuField = new JTextField(tenKhu);
        JTextField moTaField = new JTextField(moTa);
        JTextField soMayField = new JTextField(String.valueOf(soMay));
        JTextField trangThaiField = new JTextField(trangThai);

        Object[] message = {
            "Mã khu (không thể sửa):", maKhu,
            "Tên khu:", tenKhuField,
            "Mô tả:", moTaField,
            "Số máy:", soMayField,
            "Trạng thái:", trangThaiField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Sửa khu vực",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                String newTenKhu = tenKhuField.getText().trim();
                String newMoTa = moTaField.getText().trim();
                int newSoMay = Integer.parseInt(soMayField.getText().trim());
                String newTrangThai = trangThaiField.getText().trim();

                Room room = new Room(maKhu, newTenKhu, newMoTa, newSoMay, newTrangThai);

                if (roomDal.updateRoom(room)) {
                    JOptionPane.showMessageDialog(this, "Cập nhật khu vực thành công!");
                    refreshData();
                } else {
                    JOptionPane.showMessageDialog(this, "Cập nhật khu vực thất bại!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số máy phải là số nguyên!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        }
    }
    
    private void deleteRoom() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khu vực cần xóa!");
            return;
        }
        
        String maKhu = table.getValueAt(selectedRow, 0).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc chắn muốn xóa khu vực này?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
                
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (roomDal.deleteRoom(maKhu)) {
                    JOptionPane.showMessageDialog(this, "Xóa khu vực thành công!");
                    refreshData();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa khu vực thất bại!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        }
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