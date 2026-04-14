
package nhom.gui.KHACHHANG_VIEW.swingkh.Form;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.DATAACCESS.Model.KhuVuc;
import nhom.DATAACCESS.Model.LoaiMay;
import nhom.DATAACCESS.Model.MayTinh;
import nhom.gui.KHACHHANG_VIEW.swingkh.chart.ModelChart;

import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import javax.swing.JOptionPane;

public class Form_ThongTinCaNhan extends javax.swing.JPanel {
    private KhachHang khachHang;
    private boolean isEditing = false;
    private boolean isPanelDoiMatKhauVisible = false;

    public Form_ThongTinCaNhan(String maKhachHang) {
        initComponents();
        setOpaque(false);
        panel_DoiMatKhau.setVisible(false); 
        loadThongTinKhachHang(maKhachHang); 
        disableTextFields();
    }

private void loadThongTinKhachHang(String maKhachHang) {
        try {
            Connection conn = JDBCUtil.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Kết nối cơ sở dữ liệu thất bại!");
                return;
            }
            String sql = "SELECT * FROM KhachHang WHERE maKhachHang = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, maKhachHang);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                khachHang = new KhachHang();
                khachHang.setMaKhachHang(rs.getString("maKhachHang"));
                khachHang.setTenKhachHang(rs.getString("tenKhachHang"));
                khachHang.setSdt(rs.getString("sdt"));
                khachHang.setEmail(rs.getString("email"));
                khachHang.setMatKhau(rs.getString("matKhau"));
                Object soDuObj = rs.getObject("soDu");
                khachHang.setSoDu(soDuObj != null ? rs.getDouble("soDu") : 0.0);

                String maLoaiKhachHang = rs.getString("maLoaiKhachHang");
                String sqlLoaiKH = "SELECT tenLoaiKhachHang FROM LoaiKhachHang WHERE maLoaiKhachHang = ?";
                PreparedStatement psLoaiKH = conn.prepareStatement(sqlLoaiKH);
                psLoaiKH.setString(1, maLoaiKhachHang);
                ResultSet rsLoaiKH = psLoaiKH.executeQuery();
                if (rsLoaiKH.next()) {
                    jLabel_LoaiKhachHang.setText(rsLoaiKH.getString("tenLoaiKhachHang"));
                }

                // Hiển thị thông tin lên các trường, bao gồm số dư
                txt_MaKhachHang.setText(khachHang.getMaKhachHang());
                txt_TenKhachHang.setText(khachHang.getTenKhachHang());
                txt_SDT.setText(khachHang.getSdt());
                txt_Email.setText(khachHang.getEmail());
                jLabel_SoDu.setText(String.format("%,.0f VND", khachHang.getSoDu()));
                panelShadow4.revalidate();
                panelShadow4.repaint();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng với mã: " + maKhachHang);
            }

            JDBCUtil.closeConnection(conn);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải thông tin khách hàng: " + e.getMessage());
        }
    }
private void disableTextFields() {
    txt_MaKhachHang.setEditable(false);
    txt_TenKhachHang.setEditable(false);
    txt_SDT.setEditable(false);
    txt_Email.setEditable(false);
}
private void jButton_ChinhSuaActionPerformed(java.awt.event.ActionEvent evt) {
    if (!isEditing) {
        // Cho phép chỉnh sửa
        txt_TenKhachHang.setEditable(true);
        txt_SDT.setEditable(true);
        txt_Email.setEditable(true);
        isEditing = true;
        jButton_ChinhSua.setText("Lưu"); // Thay đổi nhãn nút để người dùng hiểu
    } else {
        // Lưu thông tin và khóa chỉnh sửa
        updateThongTinKhachHang();
        disableTextFields();
        isEditing = false;
        jButton_ChinhSua.setText("Chỉnh sửa"); // Quay lại nhãn ban đầu
    }
}
private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String soTienNap = JOptionPane.showInputDialog(this, "Nhập số tiền muốn nạp (VND):");
            if (soTienNap != null && !soTienNap.isEmpty()) {
                double tienNap = Double.parseDouble(soTienNap);
                if (tienNap > 0) {
                    Connection conn = JDBCUtil.getConnection();
                    String sql = "UPDATE KhachHang SET soDu = soDu + ? WHERE maKhachHang = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setDouble(1, tienNap);
                    ps.setString(2, khachHang.getMaKhachHang());
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "Nạp tiền thành công!");
                        loadThongTinKhachHang(khachHang.getMaKhachHang());
                    } else {
                        JOptionPane.showMessageDialog(this, "Nạp tiền thất bại!");
                    }
                    JDBCUtil.closeConnection(conn);
                } else {
                    JOptionPane.showMessageDialog(this, "Số tiền nạp phải lớn hơn 0!");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ!");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi nạp tiền: " + e.getMessage());
        }
    }
private void updateThongTinKhachHang() {
    try {
        Connection conn = JDBCUtil.getConnection();
        String sql = "UPDATE KhachHang SET tenKhachHang = ?, sdt = ?, email = ? WHERE maKhachHang = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, txt_TenKhachHang.getText());
        ps.setString(2, txt_SDT.getText());
        ps.setString(3, txt_Email.getText());
        ps.setString(4, khachHang.getMaKhachHang());
        
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
            khachHang.setTenKhachHang(txt_TenKhachHang.getText());
            khachHang.setSdt(txt_SDT.getText());
            khachHang.setEmail(txt_Email.getText());
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thất bại!");
        }
        
        JDBCUtil.closeConnection(conn);
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật thông tin!");
    }
}

private void jButton_DoiMatKhauActionPerformed(java.awt.event.ActionEvent evt) {
    isPanelDoiMatKhauVisible = !isPanelDoiMatKhauVisible;
    panel_DoiMatKhau.setVisible(isPanelDoiMatKhauVisible);
}

private void jButton_XacNhanDoiMatKhauActionPerformed(java.awt.event.ActionEvent evt) {
    String matKhauCu = new String(passWord_MatKhauCu.getPassword());
    String matKhauMoi = new String(passWord_MatKhauMoi.getPassword());
    String xacNhanMatKhauMoi = new String(passWord_XacNhanMatKhauMoi.getPassword());
    
    // Kiểm tra mật khẩu cũ
    if (!matKhauCu.equals(khachHang.getMatKhau())) {
        JOptionPane.showMessageDialog(this, "Mật khẩu cũ không đúng!");
        return;
    }
    
    // Kiểm tra mật khẩu mới khác mật khẩu cũ
    if (matKhauMoi.equals(matKhauCu)) {
        JOptionPane.showMessageDialog(this, "Mật khẩu mới phải khác mật khẩu cũ!");
        return;
    }
    
    // Kiểm tra mật khẩu mới khớp với xác nhận
    if (!matKhauMoi.equals(xacNhanMatKhauMoi)) {
        JOptionPane.showMessageDialog(this, "Xác nhận mật khẩu mới không khớp!");
        return;
    }
    
    // Kiểm tra mật khẩu mới có ký tự đặc biệt và số
    if (!isPasswordValid(matKhauMoi)) {
        JOptionPane.showMessageDialog(this, "Mật khẩu mới phải chứa ký tự đặc biệt và số!");
        return;
    }
    
    // Cập nhật mật khẩu
    try {
        Connection conn = JDBCUtil.getConnection();
        String sql = "UPDATE KhachHang SET matKhau = ? WHERE maKhachHang = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, matKhauMoi);
        ps.setString(2, khachHang.getMaKhachHang());
        
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!");
            khachHang.setMatKhau(matKhauMoi);
            panel_DoiMatKhau.setVisible(false);
            isPanelDoiMatKhauVisible = false;
            passWord_MatKhauCu.setText("");
            passWord_MatKhauMoi.setText("");
            passWord_XacNhanMatKhauMoi.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thất bại!");
        }
        
        JDBCUtil.closeConnection(conn);
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi đổi mật khẩu!");
    }
}

private boolean isPasswordValid(String password) {
    String specialChars = "!@#$%^&*()-_=+<>?";
    boolean hasSpecial = false;
    boolean hasNumber = false;
    for (char c : password.toCharArray()) {
        if (Character.isDigit(c)) hasNumber = true;
        if (specialChars.indexOf(c) != -1) hasSpecial = true;
        if (hasNumber && hasSpecial) return true;
    }
    return false;
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow5 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        gaugeChart3 = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        panelShadow1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        panelShadow4 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        jLabel_SoDu = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        pictureBox1 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_MaKhachHang = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_TenKhachHang = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txt_SDT = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txt_Email = new javax.swing.JTextField();
        jButton_ChinhSua = new javax.swing.JButton();
        jButton_DoiMatKhau = new javax.swing.JButton();
        jLabel_LoaiKhachHang = new javax.swing.JLabel();
        pictureBox2 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jPanel4 = new javax.swing.JPanel();
        panel_DoiMatKhau = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        passWord_MatKhauCu = new javax.swing.JPasswordField();
        jLabel10 = new javax.swing.JLabel();
        passWord_MatKhauMoi = new javax.swing.JPasswordField();
        passWord_XacNhanMatKhauMoi = new javax.swing.JPasswordField();
        jLabel11 = new javax.swing.JLabel();
        jButton_XacNhanDoiMatKhau = new javax.swing.JButton();

        panelShadow5.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart3.setColor1(new java.awt.Color(51, 51, 255));
        gaugeChart3.setColor2(new java.awt.Color(255, 51, 51));
        gaugeChart3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        gaugeChart3.setValue(50);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Tỷ lệ tiền đồ ăn");

        javax.swing.GroupLayout panelShadow5Layout = new javax.swing.GroupLayout(panelShadow5);
        panelShadow5.setLayout(panelShadow5Layout);
        panelShadow5Layout.setHorizontalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow5Layout.createSequentialGroup()
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(gaugeChart3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE))
                .addGap(0, 58, Short.MAX_VALUE))
        );
        panelShadow5Layout.setVerticalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow5Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gaugeChart3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        panelShadow4.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Số dư");

        jLabel_SoDu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_SoDu.setForeground(new java.awt.Color(51, 204, 255));
        jLabel_SoDu.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel_SoDu.setText("VND");

        jButton1.setBackground(new java.awt.Color(102, 102, 255));
        jButton1.setForeground(new java.awt.Color(51, 255, 255));
        jButton1.setText("Nạp");
        jButton1.setBorder(null);

        javax.swing.GroupLayout panelShadow4Layout = new javax.swing.GroupLayout(panelShadow4);
        panelShadow4.setLayout(panelShadow4Layout);
        panelShadow4Layout.setHorizontalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_SoDu, javax.swing.GroupLayout.DEFAULT_SIZE, 434, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );
        panelShadow4Layout.setVerticalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel_SoDu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/Account.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 153, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Thông tin cá nhân");

        jLabel4.setBackground(new java.awt.Color(153, 153, 153));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 204, 255));
        jLabel4.setText("Mã khách hàng");

        txt_MaKhachHang.setBackground(new java.awt.Color(255, 255, 255));
        txt_MaKhachHang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 255)));

        jLabel5.setBackground(new java.awt.Color(153, 153, 153));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 204, 255));
        jLabel5.setText("Tên khách hàng");

        txt_TenKhachHang.setBackground(new java.awt.Color(255, 255, 255));
        txt_TenKhachHang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 255)));

        jLabel6.setBackground(new java.awt.Color(153, 153, 153));
        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 204, 255));
        jLabel6.setText("Số điện thoại");

        txt_SDT.setBackground(new java.awt.Color(255, 255, 255));
        txt_SDT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 255)));

        jLabel7.setBackground(new java.awt.Color(153, 153, 153));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 204, 255));
        jLabel7.setText("Email");

        txt_Email.setBackground(new java.awt.Color(255, 255, 255));
        txt_Email.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 255, 255)));

        jButton_ChinhSua.setBackground(new java.awt.Color(51, 255, 255));
        jButton_ChinhSua.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jButton_ChinhSua.setForeground(new java.awt.Color(255, 255, 255));
        jButton_ChinhSua.setText("Chỉnh sửa");
        jButton_ChinhSua.setBorder(null);
        jButton_ChinhSua.setPreferredSize(new java.awt.Dimension(100, 22));

        jButton_DoiMatKhau.setBackground(new java.awt.Color(51, 255, 255));
        jButton_DoiMatKhau.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jButton_DoiMatKhau.setForeground(new java.awt.Color(255, 255, 255));
        jButton_DoiMatKhau.setText("Đổi mật khẩu");
        jButton_DoiMatKhau.setBorder(null);
        jButton_DoiMatKhau.setPreferredSize(new java.awt.Dimension(105, 22));

        jLabel_LoaiKhachHang.setFont(new java.awt.Font("Segoe UI", 3, 13)); // NOI18N
        jLabel_LoaiKhachHang.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_LoaiKhachHang.setText("Account");

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/LOGO.png"))); // NOI18N

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setBackground(new java.awt.Color(153, 153, 153));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Đổi mật khẩu");

        jLabel9.setBackground(new java.awt.Color(153, 153, 153));
        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Mật khẩu cũ");

        passWord_MatKhauCu.setBackground(new java.awt.Color(255, 255, 255));
        passWord_MatKhauCu.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passWord_MatKhauCu.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        passWord_MatKhauCu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel10.setBackground(new java.awt.Color(153, 153, 153));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("Mật khẩu mới");

        passWord_MatKhauMoi.setBackground(new java.awt.Color(255, 255, 255));
        passWord_MatKhauMoi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passWord_MatKhauMoi.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        passWord_MatKhauMoi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        passWord_XacNhanMatKhauMoi.setBackground(new java.awt.Color(255, 255, 255));
        passWord_XacNhanMatKhauMoi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passWord_XacNhanMatKhauMoi.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        passWord_XacNhanMatKhauMoi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel11.setBackground(new java.awt.Color(153, 153, 153));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Xác nhận mật khẩu mới");

        jButton_XacNhanDoiMatKhau.setBackground(new java.awt.Color(51, 255, 255));
        jButton_XacNhanDoiMatKhau.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jButton_XacNhanDoiMatKhau.setForeground(new java.awt.Color(255, 255, 255));
        jButton_XacNhanDoiMatKhau.setText("Xác nhận");
        jButton_XacNhanDoiMatKhau.setBorder(null);
        jButton_XacNhanDoiMatKhau.setPreferredSize(new java.awt.Dimension(105, 22));

        javax.swing.GroupLayout panel_DoiMatKhauLayout = new javax.swing.GroupLayout(panel_DoiMatKhau);
        panel_DoiMatKhau.setLayout(panel_DoiMatKhauLayout);
        panel_DoiMatKhauLayout.setHorizontalGroup(
            panel_DoiMatKhauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_DoiMatKhauLayout.createSequentialGroup()
                .addGroup(panel_DoiMatKhauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_DoiMatKhauLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panel_DoiMatKhauLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(panel_DoiMatKhauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton_XacNhanDoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11)
                            .addComponent(passWord_XacNhanMatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10)
                            .addComponent(passWord_MatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(passWord_MatKhauCu, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 12, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panel_DoiMatKhauLayout.setVerticalGroup(
            panel_DoiMatKhauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_DoiMatKhauLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passWord_MatKhauCu, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passWord_MatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passWord_XacNhanMatKhauMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton_XacNhanDoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 302, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_DoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap()))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 342, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_DoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap()))
        );

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 411, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 21, Short.MAX_VALUE))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(pictureBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_Email)
                            .addComponent(txt_SDT)
                            .addComponent(txt_MaKhachHang)
                            .addComponent(txt_TenKhachHang)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton_DoiMatKhau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton_ChinhSua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel_LoaiKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel_LoaiKhachHang)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_MaKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_TenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_SDT, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt_Email, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelShadow1Layout.createSequentialGroup()
                                .addComponent(jButton_DoiMatKhau, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton_ChinhSua, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(pictureBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        jButton_ChinhSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_ChinhSuaActionPerformed(evt);
            }
        });

        jButton_DoiMatKhau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_DoiMatKhauActionPerformed(evt);
            }
        });

        jButton_XacNhanDoiMatKhau.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_XacNhanDoiMatKhauActionPerformed(evt);
            }
        });

        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart3;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton_ChinhSua;
    private javax.swing.JButton jButton_DoiMatKhau;
    private javax.swing.JButton jButton_XacNhanDoiMatKhau;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel_LoaiKhachHang;
    private javax.swing.JLabel jLabel_SoDu;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow4;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow5;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panel_DoiMatKhau;
    private javax.swing.JPasswordField passWord_MatKhauCu;
    private javax.swing.JPasswordField passWord_MatKhauMoi;
    private javax.swing.JPasswordField passWord_XacNhanMatKhauMoi;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox2;
    private javax.swing.JTextField txt_Email;
    private javax.swing.JTextField txt_MaKhachHang;
    private javax.swing.JTextField txt_SDT;
    private javax.swing.JTextField txt_TenKhachHang;
    // End of variables declaration//GEN-END:variables
}
