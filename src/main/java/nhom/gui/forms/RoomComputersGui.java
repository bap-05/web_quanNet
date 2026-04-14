package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.Scrollable;
import model.Computer;
import model.Room;
import nhom.bll.ComputerBll;
import nhom.bll.RoomBll;
import nhom.bll.impl.RoomBllImpl;

public class RoomComputersGui extends JPanel {
    private ComputerBll computerBll;
    private RoomBll roomBll;
    private ScrollableFlowPanel computerPanel;
    private JComboBox<String> roomComboBox;
    private List<Room> rooms;
    private List<Computer> allComputers;
    private Computer selectedComputer;
    private JTextField searchFieldComputer;
    private JLabel searchLabelComputer;

    public RoomComputersGui(ComputerBll computerBll) {
        this.computerBll = computerBll;
        this.roomBll = new RoomBllImpl();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Lấy danh sách khu
        rooms = roomBll.getAllRooms();
        // Lấy tất cả máy tính
        allComputers = computerBll.getAllComputers();

        // Tạo combo box lọc khu
        roomComboBox = new JComboBox<>();
        roomComboBox.addItem("Tất cả khu");
        for (Room room : rooms) {
            roomComboBox.addItem(room.getTenKhu());
        }
        roomComboBox.addActionListener(e -> refreshComputerPanel());

        // Thêm các nút chức năng máy
        JButton addComputerButton = new JButton("Thêm máy");
        JButton editComputerButton = new JButton("Sửa máy");
        JButton deleteComputerButton = new JButton("Xóa máy");
        Font btnFont = new Font("Arial", Font.BOLD, 13);
        addComputerButton.setFont(btnFont);
        editComputerButton.setFont(btnFont);
        deleteComputerButton.setFont(btnFont);
        addComputerButton.setBackground(new Color(0, 120, 212));
        addComputerButton.setBorder(null);
        addComputerButton.setForeground(Color.WHITE);
        editComputerButton.setBackground(new Color(52, 152, 219));
        editComputerButton.setBorder(null);
        editComputerButton.setForeground(Color.WHITE);
        deleteComputerButton.setBackground(new Color(231, 76, 60));
        deleteComputerButton.setBorder(null);
        deleteComputerButton.setForeground(Color.WHITE);
        addComputerButton.setFocusPainted(false);
        editComputerButton.setFocusPainted(false);
        deleteComputerButton.setFocusPainted(false);
        addComputerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        editComputerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteComputerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Tăng kích thước các nút
        Dimension btnSize = new Dimension(120, 40);
        addComputerButton.setPreferredSize(btnSize);
        addComputerButton.setMinimumSize(btnSize);
        addComputerButton.setMaximumSize(btnSize);
        editComputerButton.setPreferredSize(btnSize);
        editComputerButton.setMinimumSize(btnSize);
        editComputerButton.setMaximumSize(btnSize);
        deleteComputerButton.setPreferredSize(btnSize);
        deleteComputerButton.setMinimumSize(btnSize);
        deleteComputerButton.setMaximumSize(btnSize);

        // Panel chứa các nút chức năng máy
        JPanel computerActionPanel = new JPanel();
        computerActionPanel.setLayout(new BoxLayout(computerActionPanel, BoxLayout.X_AXIS));
        computerActionPanel.setBackground(Color.WHITE);
        computerActionPanel.add(addComputerButton);
        computerActionPanel.add(Box.createHorizontalStrut(10));
        computerActionPanel.add(editComputerButton);
        computerActionPanel.add(Box.createHorizontalStrut(10));
        computerActionPanel.add(deleteComputerButton);

        // Sự kiện cho các nút
        addComputerButton.addActionListener(e -> showAddComputerDialog());
        editComputerButton.addActionListener(e -> showEditComputerDialog());
        deleteComputerButton.addActionListener(e -> deleteSelectedComputer());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        
        // Panel chứa thanh tìm kiếm và combo box lọc khu
        JPanel filterPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        filterPanel.setBackground(Color.WHITE);
        
        // Thanh tìm kiếm máy
        searchLabelComputer = new JLabel("Tìm kiếm máy:");
        searchLabelComputer.setFont(new Font("Arial", Font.PLAIN, 13));
        searchFieldComputer = new JTextField(15);
        searchFieldComputer.setFont(new Font("Arial", Font.PLAIN, 13));
        searchFieldComputer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1), // Added border for visibility
            BorderFactory.createEmptyBorder(5, 5, 5, 5) // Added padding
        ));
        searchFieldComputer.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { refreshComputerPanel(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { refreshComputerPanel(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { refreshComputerPanel(); }
        });
        
        filterPanel.add(searchLabelComputer);
        filterPanel.add(searchFieldComputer);
        filterPanel.add(roomComboBox);
        
        topPanel.add(filterPanel, BorderLayout.WEST);
        topPanel.add(computerActionPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Panel hiển thị máy
        computerPanel = new ScrollableFlowPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 20));
        computerPanel.setBackground(Color.WHITE);
        computerPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        add(computerPanel, BorderLayout.CENTER);
        refreshComputerPanel();

        // Biến lưu máy đang chọn
        selectedComputer = null;
    }

    private void refreshComputerPanel() {
        computerPanel.removeAll();
        String selectedRoom = (String) roomComboBox.getSelectedItem();
        List<Computer> computersToShow;
        if (selectedRoom == null || selectedRoom.equals("Tất cả khu")) {
            computersToShow = new java.util.ArrayList<>(allComputers); // Start with all computers
        } else {
            // Lấy maKhu tương ứng với tên khu được chọn
            String selectedMaKhu = null;
            for (Room room : rooms) {
                if (room.getTenKhu().equals(selectedRoom)) {
                    selectedMaKhu = room.getMaKhu();
                    break;
                }
            }
            computersToShow = new java.util.ArrayList<>();
            if (selectedMaKhu != null) {
                for (Computer computer : allComputers) {
                    if (selectedMaKhu.equals(computer.getMaKhu())) {
                        computersToShow.add(computer);
                    }
                }
            }
        }
        
        // Apply search filter
        String searchText = searchFieldComputer.getText().trim().toLowerCase();
        if (!searchText.isEmpty()) {
            List<Computer> searchFilteredComputers = new java.util.ArrayList<>();
            for (Computer computer : computersToShow) {
                if (computer.getName().toLowerCase().contains(searchText)) {
                    searchFilteredComputers.add(computer);
                }
            }
            computersToShow = searchFilteredComputers; // Use the search-filtered list
        }

        for (Computer computer : computersToShow) {
            JPanel computerBox = createComputerBox(computer);
            computerPanel.add(computerBox);
        }

        computerPanel.revalidate();
        computerPanel.repaint();
    }

    private JPanel createComputerBox(Computer computer) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        // Đổi màu nền theo trạng thái
        String status = computer.getStatus();
        if (status != null && status.trim().equalsIgnoreCase("Còn trống")) {
            panel.setBackground(new Color(144, 238, 144)); // Xanh lá nhạt
        } else {
            panel.setBackground(new Color(255, 102, 102)); // Đỏ nhạt
        }
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.setPreferredSize(new java.awt.Dimension(150, 180));
        panel.setMaximumSize(new java.awt.Dimension(150, 180));
        panel.setMinimumSize(new java.awt.Dimension(150, 180));
        // Sử dụng ảnh monitor.png làm icon
        ImageIcon monitorIcon = new ImageIcon("icon/monitor.png");
        Image img = monitorIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(img));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel nameLabel = new JLabel(computer.getName());
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        // Thêm label tình trạng máy dưới tên máy
        JLabel statusLabel = new JLabel(computer.getStatus());
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(Box.createVerticalStrut(10));
        panel.add(iconLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(nameLabel);
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(10));
        // Sự kiện chọn máy
        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectedComputer = computer;
                // Đánh dấu viền khi chọn
                for (Component comp : computerPanel.getComponents()) {
                    if (comp instanceof JPanel) {
                        ((JPanel) comp).setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                    }
                }
                panel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
            }
        });
        return panel;
    }

    // Hiển thị dialog thêm máy mới
    private void showAddComputerDialog() {
        JTextField maMayField = new JTextField();
        JTextField nameField = new JTextField();
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Còn trống", "Đang thuê", "Đã đặt trước", "Đang hư"});
        JComboBox<String> roomBox = new JComboBox<>();
        for (Room room : rooms) {
            roomBox.addItem(room.getMaKhu());
        }
        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Mã máy:"));
        panel.add(maMayField);
        panel.add(new JLabel("Tên máy:"));
        panel.add(nameField);
        panel.add(new JLabel("Trạng thái:"));
        panel.add(statusBox);
        panel.add(new JLabel("Mã khu:"));
        panel.add(roomBox);
        int result = JOptionPane.showConfirmDialog(this, panel, "Thêm máy mới", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String maMay = maMayField.getText().trim();
            String name = nameField.getText().trim();
            String status = (String) statusBox.getSelectedItem();
            String maKhu = (String) roomBox.getSelectedItem();
            if (maMay.isEmpty() || name.isEmpty() || maKhu == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ mã máy, tên máy và chọn mã khu!");
                return;
            }
            Computer newComputer = new Computer();
            newComputer.setId(maMay);
            newComputer.setName(name);
            newComputer.setStatus(status);
            newComputer.setMaKhu(maKhu);
            boolean success = computerBll.addComputer(newComputer);
            if (success) {
                allComputers.add(newComputer);
                refreshComputerPanel();
                JOptionPane.showMessageDialog(this, "Thêm máy thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Thêm máy thất bại!");
            }
        }
    }

    // Hiển thị dialog sửa máy
    private void showEditComputerDialog() {
        if (selectedComputer == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn máy cần sửa!");
            return;
        }
        JTextField nameField = new JTextField(selectedComputer.getName());
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Còn trống", "Đang thuê", "Đã đặt trước", "Đang hư"});
        statusBox.setSelectedItem(selectedComputer.getStatus());
        JComboBox<String> roomBox = new JComboBox<>();
        for (Room room : rooms) {
            roomBox.addItem(room.getMaKhu());
        }
        roomBox.setSelectedItem(selectedComputer.getMaKhu());
        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Tên máy:"));
        panel.add(nameField);
        panel.add(new JLabel("Trạng thái:"));
        panel.add(statusBox);
        panel.add(new JLabel("Mã khu:"));
        panel.add(roomBox);
        int result = JOptionPane.showConfirmDialog(this, panel, "Sửa máy", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            selectedComputer.setName(nameField.getText().trim());
            selectedComputer.setStatus((String) statusBox.getSelectedItem());
            selectedComputer.setMaKhu((String) roomBox.getSelectedItem());
            boolean success = computerBll.updateComputer(selectedComputer);
            if (success) {
                allComputers = computerBll.getAllComputers();
                refreshComputerPanel();
                JOptionPane.showMessageDialog(this, "Sửa máy thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Sửa máy thất bại!");
            }
        }
    }

    // Xóa máy đang chọn
    private void deleteSelectedComputer() {
        if (selectedComputer == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn máy cần xóa!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa máy này?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = computerBll.deleteComputer(String.valueOf(selectedComputer.getId()));
            if (success) {
                allComputers.remove(selectedComputer);
                selectedComputer = null;
                refreshComputerPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa máy thất bại!");
            }
        }
    }

    // Custom JPanel that implements Scrollable to work correctly with JScrollPane for wrapping
    private static class ScrollableFlowPanel extends JPanel implements Scrollable {

        public ScrollableFlowPanel(java.awt.FlowLayout layout) {
            super(layout);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 20; // Scroll by a small amount, e.g., the gap size
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 180 + 20; // Scroll by the height of a computer box + gap
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true; // Crucial for making FlowLayout wrap with JScrollPane
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false; // Don't track height, let FlowLayout and JScrollPane handle it
        }
    }
}