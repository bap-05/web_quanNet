package nhom.gui.KHACHHANG_VIEW.swingkh.Form;
import nhom.CONNECTIONDATA.JDBCUtil;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;

public class Form_DoAn extends javax.swing.JPanel {

    public Form_DoAn() {
        initComponents();
        setVisible(true); // E
    }

    public JLabel getJLabel_Food1_GiaCa() { return jLabel_Food1_GiaCa; }
    public JLabel getJLabel_Food2_GiaCa() { return jLabel_Food2_GiaCa; }
    public JLabel getJLabel_Food3_GiaCa() { return jLabel_Food3_GiaCa; }
    public JLabel getJLabel_Food4_GiaCa() { return jLabel_Food4_GiaCa; }
    public JLabel getJLabel_Food5_GiaCa() { return jLabel_Food5_GiaCa; }
    public JLabel getJLabel_Food6_GiaCa() { return jLabel_Food6_GiaCa; }
    public JLabel getJLabel_Food7_GiaCa() { return jLabel_Food7_GiaCa; }
    public JLabel getJLabel_Food8_GiaCa() { return jLabel_Food8_GiaCa; }
    public JLabel getJLabel_Food9_GiaCa() { return jLabel_Food9_GiaCa; }
    public JLabel getJLabel_Food10_GiaCa() { return jLabel_Food10_GiaCa; }

    public JCheckBox getJCheckBox_ThemVaoHoaDonFood1() { return jCheckBox_ThemVaoHoaDonFood1; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood2() { return jCheckBox_ThemVaoHoaDonFood2; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood3() { return jCheckBox_ThemVaoHoaDonFood3; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood4() { return jCheckBox_ThemVaoHoaDonFood4; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood5() { return jCheckBox_ThemVaoHoaDonFood5; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood6() { return jCheckBox_ThemVaoHoaDonFood6; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood7() { return jCheckBox_ThemVaoHoaDonFood7; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood8() { return jCheckBox_ThemVaoHoaDonFood8; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood9() { return jCheckBox_ThemVaoHoaDonFood9; }
    public JCheckBox getJCheckBox_ThemVaoHoaDonFood10() { return jCheckBox_ThemVaoHoaDonFood10; }

    public JSpinner getJSpinner_SoLuongFood1() { return jSpinner_SoLuongFood1; }
    public JSpinner getJSpinner_SoLuongFood2() { return jSpinner_SoLuongFood2; }
    public JSpinner getJSpinner_SoLuongFood3() { return jSpinner_SoLuongFood3; }
    public JSpinner getJSpinner_SoLuongFood4() { return jSpinner_SoLuongFood4; }
    public JSpinner getJSpinner_SoLuongFood5() { return jSpinner_SoLuongFood5; }
    public JSpinner getJSpinner_SoLuongFood6() { return jSpinner_SoLuongFood6; }
    public JSpinner getJSpinner_SoLuongFood7() { return jSpinner_SoLuongFood7; }
    public JSpinner getJSpinner_SoLuongFood8() { return jSpinner_SoLuongFood8; }
    public JSpinner getJSpinner_SoLuongFood9() { return jSpinner_SoLuongFood9; }
    public JSpinner getJSpinner_SoLuongFood10() { return jSpinner_SoLuongFood10;}

    public JTextArea getJTextArea1() { return jTextArea1; }
    public JTextField getTxt_SoTienHoaDon() { return txt_SoTienHoaDon; }

    public JButton getJButton_ThanhToanTrucTiep() { return jButton_ThanhToanTrucTiep; }
    public JButton getJButton_ThanhToanTaiKhoan() { return jButton_ThanhToanBangTaiKhoan; }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow5 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        gaugeChart3 = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart();
        jLabel3 = new javax.swing.JLabel();
        jLabel_ThangDoAn6 = new javax.swing.JLabel();
        jLabel_ThangDoAn7 = new javax.swing.JLabel();
        jLabel_ThangDoAn8 = new javax.swing.JLabel();
        jLabel_TienDoAnThangTruocKia2 = new javax.swing.JLabel();
        jLabel_TienDoAnThangTruoc2 = new javax.swing.JLabel();
        jLabel_TienDoAnThangNay2 = new javax.swing.JLabel();
        panel_ChiTietDoAnVaGame = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        jPanel1 = new javax.swing.JPanel();
        panelShadow1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox1 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel_Food1_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood1 = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood1 = new javax.swing.JCheckBox();
        jLabel6 = new javax.swing.JLabel();
        panelShadow2 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox2 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel_Food2_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood2 = new javax.swing.JSpinner();
        jLabel10 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood2 = new javax.swing.JCheckBox();
        jLabel11 = new javax.swing.JLabel();
        panelShadow3 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox3 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel_Food3_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood3 = new javax.swing.JSpinner();
        jLabel15 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood3 = new javax.swing.JCheckBox();
        jLabel16 = new javax.swing.JLabel();
        panelShadow4 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox4 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel_Food4_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood4 = new javax.swing.JSpinner();
        jLabel20 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood4 = new javax.swing.JCheckBox();
        jLabel21 = new javax.swing.JLabel();
        panelShadow6 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox5 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel_Food5_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood5 = new javax.swing.JSpinner();
        jLabel25 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood5 = new javax.swing.JCheckBox();
        jLabel26 = new javax.swing.JLabel();
        panelShadow7 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox6 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel_Food6_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood6 = new javax.swing.JSpinner();
        jLabel30 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood6 = new javax.swing.JCheckBox();
        jLabel31 = new javax.swing.JLabel();
        panelShadow8 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox7 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel_Food7_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood7 = new javax.swing.JSpinner();
        jLabel35 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood7 = new javax.swing.JCheckBox();
        jLabel36 = new javax.swing.JLabel();
        panelShadow9 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox8 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel_Food8_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood8 = new javax.swing.JSpinner();
        jLabel40 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood8 = new javax.swing.JCheckBox();
        jLabel41 = new javax.swing.JLabel();
        panelShadow10 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox9 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel_Food9_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood9 = new javax.swing.JSpinner();
        jLabel45 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood9 = new javax.swing.JCheckBox();
        jLabel46 = new javax.swing.JLabel();
        panelShadow11 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        pictureBox10 = new nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel_Food10_GiaCa = new javax.swing.JLabel();
        jSpinner_SoLuongFood10 = new javax.swing.JSpinner();
        jLabel50 = new javax.swing.JLabel();
        jCheckBox_ThemVaoHoaDonFood10 = new javax.swing.JCheckBox();
        jLabel51 = new javax.swing.JLabel();
        jButton_ThanhToanTrucTiep = new javax.swing.JButton();
        jButton_ThanhToanBangTaiKhoan = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        panelShadow12 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        txt_SoTienHoaDon = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();

        panelShadow5.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart3.setColor1(new java.awt.Color(51, 51, 255));
        gaugeChart3.setColor2(new java.awt.Color(255, 51, 51));
        gaugeChart3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        gaugeChart3.setValue(50);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Tỷ lệ tiền đồ ăn");

        jLabel_ThangDoAn6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn6.setText("Tháng trước kia");

        jLabel_ThangDoAn7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn7.setText("Tháng trước");

        jLabel_ThangDoAn8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn8.setForeground(new java.awt.Color(16, 159, 197));
        jLabel_ThangDoAn8.setText("Tháng này");

        jLabel_TienDoAnThangTruocKia2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangTruocKia2.setText("VND");

        jLabel_TienDoAnThangTruoc2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangTruoc2.setText("VND");

        jLabel_TienDoAnThangNay2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangNay2.setForeground(new java.awt.Color(27, 166, 203));
        jLabel_TienDoAnThangNay2.setText("VND");

        javax.swing.GroupLayout panelShadow5Layout = new javax.swing.GroupLayout(panelShadow5);
        panelShadow5.setLayout(panelShadow5Layout);
        panelShadow5Layout.setHorizontalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow5Layout.createSequentialGroup()
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(gaugeChart3, javax.swing.GroupLayout.DEFAULT_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_ThangDoAn6)
                    .addComponent(jLabel_ThangDoAn7)
                    .addComponent(jLabel_ThangDoAn8))
                .addGap(18, 18, 18)
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_TienDoAnThangNay2)
                    .addComponent(jLabel_TienDoAnThangTruoc2)
                    .addComponent(jLabel_TienDoAnThangTruocKia2))
                .addGap(0, 58, Short.MAX_VALUE))
        );
        panelShadow5Layout.setVerticalGroup(
            panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow5Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gaugeChart3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow5Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn6)
                            .addComponent(jLabel_TienDoAnThangTruocKia2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn7)
                            .addComponent(jLabel_TienDoAnThangTruoc2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn8)
                            .addComponent(jLabel_TienDoAnThangNay2)))))
        );

        javax.swing.GroupLayout panel_ChiTietDoAnVaGameLayout = new javax.swing.GroupLayout(panel_ChiTietDoAnVaGame);
        panel_ChiTietDoAnVaGame.setLayout(panel_ChiTietDoAnVaGameLayout);
        panel_ChiTietDoAnVaGameLayout.setHorizontalGroup(
            panel_ChiTietDoAnVaGameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 380, Short.MAX_VALUE)
        );
        panel_ChiTietDoAnVaGameLayout.setVerticalGroup(
            panel_ChiTietDoAnVaGameLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 364, Short.MAX_VALUE)
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        panelShadow1.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox1.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food1.jpg"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Pizza");

        jLabel2.setText("Giá");

        jLabel_Food1_GiaCa.setText("jLabel4");

        jSpinner_SoLuongFood1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel5.setText("Số lượng");

        jLabel6.setText("Thêm");

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food1_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood1))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel_Food1_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood1)
                    .addComponent(jLabel6))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow2.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox2.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food2.jpg"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Coca Cola");

        jLabel8.setText("Giá");

        jLabel_Food2_GiaCa.setText("jLabel4");

        jSpinner_SoLuongFood2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel10.setText("Số lượng");

        jLabel11.setText("Thêm");

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food2_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood2))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel_Food2_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood2)
                    .addComponent(jLabel11))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow3.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox3.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food3.jpg"))); // NOI18N

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Hambuger");

        jLabel13.setText("Giá");

        jLabel_Food3_GiaCa.setText("jLabel4");

        jSpinner_SoLuongFood3.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel15.setText("Số lượng");

        jLabel16.setText("Thêm");

        javax.swing.GroupLayout panelShadow3Layout = new javax.swing.GroupLayout(panelShadow3);
        panelShadow3.setLayout(panelShadow3Layout);
        panelShadow3Layout.setHorizontalGroup(
            panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow3Layout.createSequentialGroup()
                        .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(jLabel15)
                            .addComponent(jLabel16))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food3_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood3))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow3Layout.setVerticalGroup(
            panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel_Food3_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood3)
                    .addComponent(jLabel16))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow4.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox4.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food4.jpg"))); // NOI18N

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Trà sữa chân châu");

        jLabel18.setText("Giá");

        jLabel_Food4_GiaCa.setText("...");

        jSpinner_SoLuongFood4.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel20.setText("Số lượng");

        jLabel21.setText("Thêm");

        javax.swing.GroupLayout panelShadow4Layout = new javax.swing.GroupLayout(panelShadow4);
        panelShadow4.setLayout(panelShadow4Layout);
        panelShadow4Layout.setHorizontalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow4Layout.createSequentialGroup()
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food4_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood4))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow4Layout.setVerticalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(jLabel_Food4_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood4)
                    .addComponent(jLabel21))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow6.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox5.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food5.jpg"))); // NOI18N

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Mỳ ý");

        jLabel23.setText("Giá");

        jLabel_Food5_GiaCa.setText("...");

        jSpinner_SoLuongFood5.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel25.setText("Số lượng");

        jLabel26.setText("Thêm");

        javax.swing.GroupLayout panelShadow6Layout = new javax.swing.GroupLayout(panelShadow6);
        panelShadow6.setLayout(panelShadow6Layout);
        panelShadow6Layout.setHorizontalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow6Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow6Layout.createSequentialGroup()
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel23)
                            .addComponent(jLabel25)
                            .addComponent(jLabel26))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food5_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood5))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow6Layout.setVerticalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow6Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(jLabel_Food5_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood5)
                    .addComponent(jLabel26))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow7.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox6.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food6.jpg"))); // NOI18N

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("Gà rán");

        jLabel28.setText("Giá");

        jLabel_Food6_GiaCa.setText("...");

        jSpinner_SoLuongFood6.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel30.setText("Số lượng");

        jLabel31.setText("Thêm");

        javax.swing.GroupLayout panelShadow7Layout = new javax.swing.GroupLayout(panelShadow7);
        panelShadow7.setLayout(panelShadow7Layout);
        panelShadow7Layout.setHorizontalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow7Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel27, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow7Layout.createSequentialGroup()
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel28)
                            .addComponent(jLabel30)
                            .addComponent(jLabel31))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food6_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood6))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow7Layout.setVerticalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow7Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(jLabel_Food6_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood6)
                    .addComponent(jLabel31))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow8.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox7.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food7.jpg"))); // NOI18N

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel32.setText("Pepsi");

        jLabel33.setText("Giá");

        jLabel_Food7_GiaCa.setText("...");

        jSpinner_SoLuongFood7.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel35.setText("Số lượng");

        jLabel36.setText("Thêm");

        javax.swing.GroupLayout panelShadow8Layout = new javax.swing.GroupLayout(panelShadow8);
        panelShadow8.setLayout(panelShadow8Layout);
        panelShadow8Layout.setHorizontalGroup(
            panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow8Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow8Layout.createSequentialGroup()
                        .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel33)
                            .addComponent(jLabel35)
                            .addComponent(jLabel36))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food7_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood7))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow8Layout.setVerticalGroup(
            panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow8Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel32)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33)
                    .addComponent(jLabel_Food7_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel35))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood7)
                    .addComponent(jLabel36))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow9.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox8.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food8.jpg"))); // NOI18N

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setText("Bánh mỳ");

        jLabel38.setText("Giá");

        jLabel_Food8_GiaCa.setText("...");

        jSpinner_SoLuongFood8.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel40.setText("Số lượng");

        jLabel41.setText("Thêm");

        javax.swing.GroupLayout panelShadow9Layout = new javax.swing.GroupLayout(panelShadow9);
        panelShadow9.setLayout(panelShadow9Layout);
        panelShadow9Layout.setHorizontalGroup(
            panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow9Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow9Layout.createSequentialGroup()
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel38)
                            .addComponent(jLabel40)
                            .addComponent(jLabel41))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food8_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood8))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow9Layout.setVerticalGroup(
            panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow9Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox8, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel37)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel38)
                    .addComponent(jLabel_Food8_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel40))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood8)
                    .addComponent(jLabel41))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow10.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox9.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food9.jpg"))); // NOI18N

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("Nước cam ép");

        jLabel43.setText("Giá");

        jLabel_Food9_GiaCa.setText("...");

        jSpinner_SoLuongFood9.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel45.setText("Số lượng");

        jLabel46.setText("Thêm");

        javax.swing.GroupLayout panelShadow10Layout = new javax.swing.GroupLayout(panelShadow10);
        panelShadow10.setLayout(panelShadow10Layout);
        panelShadow10Layout.setHorizontalGroup(
            panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow10Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel42, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow10Layout.createSequentialGroup()
                        .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel43)
                            .addComponent(jLabel45)
                            .addComponent(jLabel46))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food9_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood9))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow10Layout.setVerticalGroup(
            panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow10Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox9, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel42)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43)
                    .addComponent(jLabel_Food9_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel45))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood9)
                    .addComponent(jLabel46))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        panelShadow11.setPreferredSize(new java.awt.Dimension(265, 340));

        pictureBox10.setImage(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/DoAn/images/foods/food10.jpg"))); // NOI18N

        jLabel47.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel47.setText("Bún bò");

        jLabel48.setText("Giá");

        jLabel_Food10_GiaCa.setText("...");

        jSpinner_SoLuongFood10.setModel(new javax.swing.SpinnerNumberModel(0, 0, 20, 1));

        jLabel50.setText("Số lượng");

        jLabel51.setText("Thêm");

        javax.swing.GroupLayout panelShadow11Layout = new javax.swing.GroupLayout(panelShadow11);
        panelShadow11.setLayout(panelShadow11Layout);
        panelShadow11Layout.setHorizontalGroup(
            panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow11Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(pictureBox10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE))
                    .addGroup(panelShadow11Layout.createSequentialGroup()
                        .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel48)
                            .addComponent(jLabel50)
                            .addComponent(jLabel51))
                        .addGap(54, 54, 54)
                        .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner_SoLuongFood10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_Food10_GiaCa)
                            .addComponent(jCheckBox_ThemVaoHoaDonFood10))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        panelShadow11Layout.setVerticalGroup(
            panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow11Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(pictureBox10, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel47)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel48)
                    .addComponent(jLabel_Food10_GiaCa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinner_SoLuongFood10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel50))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelShadow11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox_ThemVaoHoaDonFood10)
                    .addComponent(jLabel51))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        jButton_ThanhToanTrucTiep.setText("Thanh toán trực tiếp");

        jButton_ThanhToanBangTaiKhoan.setText("Thanh toán bằng tài khoản");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jTextArea1.setBackground(new java.awt.Color(204, 204, 204));
        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        txt_SoTienHoaDon.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_SoTienHoaDon.setText("0.0");
        txt_SoTienHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_SoTienHoaDonActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Tổng số tiền");

        javax.swing.GroupLayout panelShadow12Layout = new javax.swing.GroupLayout(panelShadow12);
        panelShadow12.setLayout(panelShadow12Layout);
        panelShadow12Layout.setHorizontalGroup(
            panelShadow12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow12Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelShadow12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 435, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 435, Short.MAX_VALUE)
                    .addComponent(txt_SoTienHoaDon))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        panelShadow12Layout.setVerticalGroup(
            panelShadow12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow12Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt_SoTienHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(panelShadow8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelShadow10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelShadow11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton_ThanhToanTrucTiep, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton_ThanhToanBangTaiKhoan)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelShadow3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelShadow8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelShadow11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton_ThanhToanTrucTiep, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton_ThanhToanBangTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 24, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txt_SoTienHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_SoTienHoaDonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_SoTienHoaDonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart3;
    private javax.swing.JButton jButton_ThanhToanBangTaiKhoan;
    private javax.swing.JButton jButton_ThanhToanTrucTiep;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood1;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood10;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood2;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood3;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood4;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood5;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood6;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood7;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood8;
    private javax.swing.JCheckBox jCheckBox_ThemVaoHoaDonFood9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel_Food10_GiaCa;
    private javax.swing.JLabel jLabel_Food1_GiaCa;
    private javax.swing.JLabel jLabel_Food2_GiaCa;
    private javax.swing.JLabel jLabel_Food3_GiaCa;
    private javax.swing.JLabel jLabel_Food4_GiaCa;
    private javax.swing.JLabel jLabel_Food5_GiaCa;
    private javax.swing.JLabel jLabel_Food6_GiaCa;
    private javax.swing.JLabel jLabel_Food7_GiaCa;
    private javax.swing.JLabel jLabel_Food8_GiaCa;
    private javax.swing.JLabel jLabel_Food9_GiaCa;
    private javax.swing.JLabel jLabel_ThangDoAn6;
    private javax.swing.JLabel jLabel_ThangDoAn7;
    private javax.swing.JLabel jLabel_ThangDoAn8;
    private javax.swing.JLabel jLabel_TienDoAnThangNay2;
    private javax.swing.JLabel jLabel_TienDoAnThangTruoc2;
    private javax.swing.JLabel jLabel_TienDoAnThangTruocKia2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner_SoLuongFood1;
    private javax.swing.JSpinner jSpinner_SoLuongFood10;
    private javax.swing.JSpinner jSpinner_SoLuongFood2;
    private javax.swing.JSpinner jSpinner_SoLuongFood3;
    private javax.swing.JSpinner jSpinner_SoLuongFood4;
    private javax.swing.JSpinner jSpinner_SoLuongFood5;
    private javax.swing.JSpinner jSpinner_SoLuongFood6;
    private javax.swing.JSpinner jSpinner_SoLuongFood7;
    private javax.swing.JSpinner jSpinner_SoLuongFood8;
    private javax.swing.JSpinner jSpinner_SoLuongFood9;
    private javax.swing.JTextArea jTextArea1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow10;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow11;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow12;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow2;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow3;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow4;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow5;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow6;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow7;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow8;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow9;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panel_ChiTietDoAnVaGame;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox10;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox2;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox3;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox4;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox5;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox6;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox7;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox8;
    private nhom.gui.KHACHHANG_VIEW.swingkh.shadow.PictureBox pictureBox9;
    private javax.swing.JTextField txt_SoTienHoaDon;
    // End of variables declaration//GEN-END:variables
    public void dispose() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dispose'");
    }
}
