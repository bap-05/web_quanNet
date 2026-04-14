package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import nhom.dal.NhanVienDal;
import nhom.dal.impl.NhanVienDalImpl;
import model.NhanVien;

public class EditProfileDialog extends JDialog {
    private Color primaryColor = new Color(0, 188, 212);
    private Color bgColor = Color.WHITE;
    private Color textColor = Color.BLACK;
    private Color borderColor = new Color(200, 200, 200);
    
    private String maNhanVien;
    private NhanVienDal nhanVienDal;
    private NhanVien nhanVien;
    
    private JTextField txtTenNhanVien;
    private JTextField txtNgaySinh;
    private JTextField txtGioiTinh;
    private JTextField txtCmnd;
    private JTextField txtNgayCap;
    private JTextField txtNoiCap;
    private JTextField txtSoDienThoai;
    private JTextField txtEmail;
    private JTextField txtDiaChi;
    
    public EditProfileDialog(String maNhanVien) {
        this.maNhanVien = maNhanVien;
        this.nhanVienDal = new NhanVienDalImpl();
        this.nhanVien = nhanVienDal.getNhanVienByMa(maNhanVien);
        
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Chỉnh sửa thông tin cá nhân");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setModal(true);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(bgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Thêm các trường thông tin
        int row = 0;
        
        // Họ và tên
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Họ và tên:"), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtTenNhanVien = new JTextField(20);
        formPanel.add(txtTenNhanVien, gbc);
        
        // Ngày sinh
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Ngày sinh (dd/MM/yyyy):"), gbc);
        
        gbc.gridx = 1;
        txtNgaySinh = new JTextField(20);
        formPanel.add(txtNgaySinh, gbc);
        
        // Giới tính
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Giới tính:"), gbc);
        
        gbc.gridx = 1;
        txtGioiTinh = new JTextField(20);
        formPanel.add(txtGioiTinh, gbc);
        
        // CMND/CCCD
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("CMND/CCCD:"), gbc);
        
        gbc.gridx = 1;
        txtCmnd = new JTextField(20);
        formPanel.add(txtCmnd, gbc);
        
        // Ngày cấp
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Ngày cấp (dd/MM/yyyy):"), gbc);
        
        gbc.gridx = 1;
        txtNgayCap = new JTextField(20);
        formPanel.add(txtNgayCap, gbc);
        
        // Nơi cấp
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Nơi cấp:"), gbc);
        
        gbc.gridx = 1;
        txtNoiCap = new JTextField(20);
        formPanel.add(txtNoiCap, gbc);
        
        // Số điện thoại
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Số điện thoại:"), gbc);
        
        gbc.gridx = 1;
        txtSoDienThoai = new JTextField(20);
        formPanel.add(txtSoDienThoai, gbc);
        
        // Email
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        formPanel.add(txtEmail, gbc);
        
        // Địa chỉ
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Địa chỉ:"), gbc);
        
        gbc.gridx = 1;
        txtDiaChi = new JTextField(20);
        formPanel.add(txtDiaChi, gbc);
        
        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(bgColor);
        
        JButton btnSave = new JButton("Lưu");
        btnSave.setBackground(primaryColor);
        btnSave.setForeground(Color.WHITE);
        btnSave.setBorder(null);
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setPreferredSize(new Dimension(100, 30));
        
        JButton btnCancel = new JButton("Hủy");
        btnCancel.setBackground(borderColor);
        btnCancel.setForeground(textColor);
        btnCancel.setBorder(null);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setPreferredSize(new Dimension(100, 30));
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        // Add action listeners
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveChanges();
            }
        });
        
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadData() {
        if (nhanVien != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            
            txtTenNhanVien.setText(nhanVien.getTenNhanVien());
            txtNgaySinh.setText(nhanVien.getNgaySinh() != null ? dateFormat.format(nhanVien.getNgaySinh()) : "");
            txtGioiTinh.setText(nhanVien.getGioiTinh());
            txtCmnd.setText(nhanVien.getCmnd());
            txtNgayCap.setText(nhanVien.getNgayCap() != null ? dateFormat.format(nhanVien.getNgayCap()) : "");
            txtNoiCap.setText(nhanVien.getNoiCap());
            txtSoDienThoai.setText(nhanVien.getSoDienThoai());
            txtEmail.setText(nhanVien.getEmail());
            txtDiaChi.setText(nhanVien.getDiaChi());
        }
    }
    
    private void saveChanges() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            
            // Validate input
            if (txtTenNhanVien.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập họ và tên!");
                return;
            }
            
            if (txtSoDienThoai.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại!");
                return;
            }
            
            if (txtEmail.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập email!");
                return;
            }
            
            // Update employee information
            nhanVien.setTenNhanVien(txtTenNhanVien.getText().trim());
            nhanVien.setNgaySinh(dateFormat.parse(txtNgaySinh.getText().trim()));
            nhanVien.setGioiTinh(txtGioiTinh.getText().trim());
            nhanVien.setCmnd(txtCmnd.getText().trim());
            nhanVien.setNgayCap(dateFormat.parse(txtNgayCap.getText().trim()));
            nhanVien.setNoiCap(txtNoiCap.getText().trim());
            nhanVien.setSoDienThoai(txtSoDienThoai.getText().trim());
            nhanVien.setEmail(txtEmail.getText().trim());
            nhanVien.setDiaChi(txtDiaChi.getText().trim());
            
            // Save to database
            if (nhanVienDal.updateNhanVien(nhanVien)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thông tin thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
} 