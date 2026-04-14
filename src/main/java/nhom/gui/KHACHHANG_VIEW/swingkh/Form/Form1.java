package nhom.gui.KHACHHANG_VIEW.swingkh.Form;



import nhom.BUSINESSLOGIC.KHACHHANG.Form_1_Controller;
import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.DATAACCESS.Model.KhuVuc;
import nhom.DATAACCESS.Model.LoaiMay;
import nhom.DATAACCESS.Model.MayTinh;
import nhom.gui.KHACHHANG_VIEW.swingkh.chart.ModelChart;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;


public class Form1 extends javax.swing.JPanel {
    private final KhachHang khachHang;
    private final Form_1_Controller controller;

    public Form1(KhachHang kh) {
        this.khachHang = kh;
        initComponents();
        setOpaque(false);
        controller = new Form_1_Controller(this, khachHang);
        customizeTables();
        controller.init();
    }

    private void customizeTables() {
        // Tùy chỉnh renderer cho bảng LichSuSuDung
        jTable_LichSuSuDung.setDefaultRenderer(Object.class, new TableCellRenderer() {
            private final DefaultTableCellRenderer defaultRenderer = new DefaultTableCellRenderer();

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = defaultRenderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                } else {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(173, 216, 230));
                    c.setForeground(table.getForeground());
                }
                return c;
            }
        });

        jTable_LichSuSuDung.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        jTable_LichSuSuDung.getTableHeader().setOpaque(true);
        jTable_LichSuSuDung.getTableHeader().setBackground(new Color(32, 136, 203));
        jTable_LichSuSuDung.getTableHeader().setForeground(Color.BLACK);
        jTable_LichSuSuDung.setRowHeight(25);
        jTable_LichSuSuDung.getTableHeader().setBorder(javax.swing.BorderFactory.createLineBorder(new Color(200, 230, 255), 1));

        // Tùy chỉnh bảng HoaDon
        jTable_HoaDon.setDefaultRenderer(Object.class, new TableCellRenderer() {
            private final DefaultTableCellRenderer defaultRenderer = new DefaultTableCellRenderer();

            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = defaultRenderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                } else {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(173, 216, 230));
                    c.setForeground(table.getForeground());
                }
                return c;
            }
        });

        jTable_HoaDon.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        jTable_HoaDon.getTableHeader().setOpaque(true);
        jTable_HoaDon.getTableHeader().setBackground(new Color(32, 136, 203));
        jTable_HoaDon.getTableHeader().setForeground(Color.BLACK);
        jTable_HoaDon.setRowHeight(25);
        jTable_HoaDon.getTableHeader().setBorder(javax.swing.BorderFactory.createLineBorder(new Color(200, 230, 255), 1));
    }

    // Các getter để controller truy cập components
    public JTable getJTable_LichSuSuDung() { return jTable_LichSuSuDung; }
    public JTable getJTable_HoaDon() { return jTable_HoaDon; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button getButton_Previous() { return Button_Previous; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button getButton_Next() { return Button_Next; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button getButton_PrevousAll() { return Button_PrevousAll; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button getButton_NextAll() { return Button_NextAll; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.chart.Chart getBarChart() { return barChart; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart getGaugeChart_DoAn() { return gaugeChart_DoAn; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart getGaugeChart_May() { return gaugeChart_May; }
    public nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart getGaugeChart_Game() { return gaugeChart_Game; }
    public javax.swing.JLabel getJLabel_MaMay() { return jLabel_MaMay; }
    public javax.swing.JLabel getJLabel_CPU() { return jLabel_CPU; }
    public javax.swing.JLabel getJLabel_GPU() { return jLabel_GPU; }
    public javax.swing.JLabel getJLabel_Ram() { return jLabel_Ram; }
    public javax.swing.JLabel getJLabel_SSD() { return jLabel_SSD; }
    public javax.swing.JLabel getJLabel_GiaGio() { return jLabel_GiaGio; }
    public javax.swing.JLabel getJLabel_LoaiMay() { return jLabel_LoaiMay; }
    public javax.swing.JLabel getJLabel_ThangDoAn_ThangTruocKia() { return jLabel_ThangDoAn_ThangTruocKia; }
    public javax.swing.JLabel getJLabel_ThangDoAn_ThangTruoc() { return jLabel_ThangDoAn_ThangTruoc; }
    public javax.swing.JLabel getJLabel_ThangDoAn_ThangNay() { return jLabel_ThangDoAn_ThangNay; }
    public javax.swing.JLabel getJLabel_TienDoAnThangTruocKia() { return jLabel_TienDoAnThangTruocKia; }
    public javax.swing.JLabel getJLabel_TienDoAnThangTruoc() { return jLabel_TienDoAnThangTruoc; }
    public javax.swing.JLabel getJLabel_TienDoAnThangNay() { return jLabel_TienDoAnThangNay; }
    public javax.swing.JLabel getJLabel_ThangMay_ThangTruocKia() { return jLabel_ThangMay_ThangTruocKia; }
    public javax.swing.JLabel getJLabel_ThangMay_ThangTruoc() { return jLabel_ThangMay_ThangTruoc; }
    public javax.swing.JLabel getJLabel_ThangMay_ThangNay() { return jLabel_ThangMay_ThangNay; }
    public javax.swing.JLabel getJLabel_TienMayThangTruocKia() { return jLabel_TienMayThangTruocKia; }
    public javax.swing.JLabel getJLabel_TienMayThangTruoc() { return jLabel_TienMayThangTruoc; }
    public javax.swing.JLabel getJLabel_TienMayThangNay() { return jLabel_TienMayThangNay; }
    public javax.swing.JLabel getJLabel_ThangGame_ThangTruocKia() { return jLabel_ThangGame_ThangTruocKia; }
    public javax.swing.JLabel getJLabel_ThangGame_ThangTruoc() { return jLabel_ThangGame_ThangTruoc; }
    public javax.swing.JLabel getJLabel_ThangGame_ThangNay() { return jLabel_ThangGame_ThangNay; }
    public javax.swing.JLabel getJLabel_TienGameTruocKia() { return jLabel_TienGameTruocKia; }
    public javax.swing.JLabel getJLabel_TienGameThangTruoc() { return jLabel_TienGameThangTruoc; }
    public javax.swing.JLabel getJLabel_TienGameThangNay() { return jLabel_TienGameThangNay; }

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
        panelShadow4 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        gaugeChart_DoAn = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart();
        jLabel2 = new javax.swing.JLabel();
        jLabel_ThangDoAn_ThangTruocKia = new javax.swing.JLabel();
        jLabel_ThangDoAn_ThangTruoc = new javax.swing.JLabel();
        jLabel_ThangDoAn_ThangNay = new javax.swing.JLabel();
        jLabel_TienDoAnThangTruocKia = new javax.swing.JLabel();
        jLabel_TienDoAnThangTruoc = new javax.swing.JLabel();
        jLabel_TienDoAnThangNay = new javax.swing.JLabel();
        panelShadow6 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        gaugeChart_May = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart();
        jLabel4 = new javax.swing.JLabel();
        jLabel_ThangMay_ThangTruocKia = new javax.swing.JLabel();
        jLabel_ThangMay_ThangTruoc = new javax.swing.JLabel();
        jLabel_ThangMay_ThangNay = new javax.swing.JLabel();
        jLabel_TienMayThangTruocKia = new javax.swing.JLabel();
        jLabel_TienMayThangTruoc = new javax.swing.JLabel();
        jLabel_TienMayThangNay = new javax.swing.JLabel();
        panelShadow7 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        gaugeChart_Game = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart();
        jLabel5 = new javax.swing.JLabel();
        jLabel_ThangGame_ThangTruocKia = new javax.swing.JLabel();
        jLabel_ThangGame_ThangTruoc = new javax.swing.JLabel();
        jLabel_ThangGame_ThangNay = new javax.swing.JLabel();
        jLabel_TienGameTruocKia = new javax.swing.JLabel();
        jLabel_TienGameThangTruoc = new javax.swing.JLabel();
        jLabel_TienGameThangNay = new javax.swing.JLabel();
        panelShadow1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        barChart = new nhom.gui.KHACHHANG_VIEW.swingkh.chart.Chart();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        panelShadow2 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        Button_Previous = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        Button_Next = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        jScrollPane_Table = new javax.swing.JScrollPane();
        jTable_LichSuSuDung = new javax.swing.JTable();
        Button_PrevousAll = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        Button_NextAll = new nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button();
        panelShadow9 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        imageAvatar1 = new nhom.gui.KHACHHANG_VIEW.swingkh.main.ImageAvatar();
        jLabel_LoaiMay = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel_MaMay = new javax.swing.JLabel();
        jLabel_CPU = new javax.swing.JLabel();
        jLabel_GPU = new javax.swing.JLabel();
        jLabel_Ram = new javax.swing.JLabel();
        jLabel_SSD = new javax.swing.JLabel();
        jLabel_GiaGio = new javax.swing.JLabel();
        panel_HoaDon = new nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_HoaDon = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();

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

        panelShadow4.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart_DoAn.setColor1(new java.awt.Color(51, 51, 255));
        gaugeChart_DoAn.setColor2(new java.awt.Color(255, 51, 51));
        gaugeChart_DoAn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Tỷ lệ tiền đồ ăn");

        jLabel_ThangDoAn_ThangTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn_ThangTruocKia.setText("Tháng trước kia");

        jLabel_ThangDoAn_ThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn_ThangTruoc.setText("Tháng trước");

        jLabel_ThangDoAn_ThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangDoAn_ThangNay.setForeground(new java.awt.Color(255, 51, 51));
        jLabel_ThangDoAn_ThangNay.setText("Tháng này");

        jLabel_TienDoAnThangTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangTruocKia.setText("VND");

        jLabel_TienDoAnThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangTruoc.setText("VND");

        jLabel_TienDoAnThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienDoAnThangNay.setForeground(new java.awt.Color(255, 51, 51));
        jLabel_TienDoAnThangNay.setText("VND");

        javax.swing.GroupLayout panelShadow4Layout = new javax.swing.GroupLayout(panelShadow4);
        panelShadow4.setLayout(panelShadow4Layout);
        panelShadow4Layout.setHorizontalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow4Layout.createSequentialGroup()
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow4Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelShadow4Layout.createSequentialGroup()
                        .addComponent(gaugeChart_DoAn, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_ThangDoAn_ThangTruocKia)
                            .addComponent(jLabel_ThangDoAn_ThangTruoc)
                            .addComponent(jLabel_ThangDoAn_ThangNay))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 97, Short.MAX_VALUE)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_TienDoAnThangNay)
                            .addComponent(jLabel_TienDoAnThangTruoc)
                            .addComponent(jLabel_TienDoAnThangTruocKia))))
                .addContainerGap())
        );
        panelShadow4Layout.setVerticalGroup(
            panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow4Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gaugeChart_DoAn, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow4Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn_ThangTruocKia)
                            .addComponent(jLabel_TienDoAnThangTruocKia))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn_ThangTruoc)
                            .addComponent(jLabel_TienDoAnThangTruoc))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangDoAn_ThangNay)
                            .addComponent(jLabel_TienDoAnThangNay)))))
        );

        panelShadow6.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart_May.setColor1(new java.awt.Color(0, 255, 255));
        gaugeChart_May.setColor2(new java.awt.Color(0, 255, 102));
        gaugeChart_May.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 204, 204));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Tỷ lệ tiền máy");

        jLabel_ThangMay_ThangTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangMay_ThangTruocKia.setText("Tháng trước kia");

        jLabel_ThangMay_ThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangMay_ThangTruoc.setText("Tháng trước");

        jLabel_ThangMay_ThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangMay_ThangNay.setForeground(new java.awt.Color(16, 159, 197));
        jLabel_ThangMay_ThangNay.setText("Tháng này");

        jLabel_TienMayThangTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienMayThangTruocKia.setText("VND");

        jLabel_TienMayThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienMayThangTruoc.setText("VND");

        jLabel_TienMayThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienMayThangNay.setForeground(new java.awt.Color(27, 166, 203));
        jLabel_TienMayThangNay.setText("VND");

        javax.swing.GroupLayout panelShadow6Layout = new javax.swing.GroupLayout(panelShadow6);
        panelShadow6.setLayout(panelShadow6Layout);
        panelShadow6Layout.setHorizontalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow6Layout.createSequentialGroup()
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow6Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelShadow6Layout.createSequentialGroup()
                        .addComponent(gaugeChart_May, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_ThangMay_ThangTruocKia)
                            .addComponent(jLabel_ThangMay_ThangTruoc)
                            .addComponent(jLabel_ThangMay_ThangNay))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 97, Short.MAX_VALUE)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_TienMayThangNay)
                            .addComponent(jLabel_TienMayThangTruoc)
                            .addComponent(jLabel_TienMayThangTruocKia))))
                .addContainerGap())
        );
        panelShadow6Layout.setVerticalGroup(
            panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow6Layout.createSequentialGroup()
                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gaugeChart_May, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow6Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangMay_ThangTruocKia)
                            .addComponent(jLabel_TienMayThangTruocKia))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangMay_ThangTruoc)
                            .addComponent(jLabel_TienMayThangTruoc))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangMay_ThangNay)
                            .addComponent(jLabel_TienMayThangNay)))))
        );

        panelShadow7.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        gaugeChart_Game.setColor1(new java.awt.Color(255, 255, 51));
        gaugeChart_Game.setColor2(new java.awt.Color(0, 204, 102));
        gaugeChart_Game.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 204, 51));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Tỷ lệ tiền game");

        jLabel_ThangGame_ThangTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangGame_ThangTruocKia.setText("Tháng trước kia");

        jLabel_ThangGame_ThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangGame_ThangTruoc.setText("Tháng trước");

        jLabel_ThangGame_ThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_ThangGame_ThangNay.setForeground(new java.awt.Color(0, 204, 0));
        jLabel_ThangGame_ThangNay.setText("Tháng này");

        jLabel_TienGameTruocKia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienGameTruocKia.setText("VND");

        jLabel_TienGameThangTruoc.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienGameThangTruoc.setText("VND");

        jLabel_TienGameThangNay.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel_TienGameThangNay.setForeground(new java.awt.Color(0, 204, 51));
        jLabel_TienGameThangNay.setText("VND");

        javax.swing.GroupLayout panelShadow7Layout = new javax.swing.GroupLayout(panelShadow7);
        panelShadow7.setLayout(panelShadow7Layout);
        panelShadow7Layout.setHorizontalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow7Layout.createSequentialGroup()
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow7Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelShadow7Layout.createSequentialGroup()
                        .addComponent(gaugeChart_Game, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_ThangGame_ThangTruocKia)
                            .addComponent(jLabel_ThangGame_ThangTruoc)
                            .addComponent(jLabel_ThangGame_ThangNay))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 97, Short.MAX_VALUE)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_TienGameThangNay)
                            .addComponent(jLabel_TienGameThangTruoc)
                            .addComponent(jLabel_TienGameTruocKia))))
                .addContainerGap())
        );
        panelShadow7Layout.setVerticalGroup(
            panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow7Layout.createSequentialGroup()
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gaugeChart_Game, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow7Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangGame_ThangTruocKia)
                            .addComponent(jLabel_TienGameTruocKia))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangGame_ThangTruoc)
                            .addComponent(jLabel_TienGameThangTruoc))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_ThangGame_ThangNay)
                            .addComponent(jLabel_TienGameThangNay)))))
        );

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(barChart, javax.swing.GroupLayout.PREFERRED_SIZE, 1234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(barChart, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Thống kê");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setText("Thông tin lịch sử sử dụng");

        Button_Previous.setBackground(new java.awt.Color(51, 255, 255));
        Button_Previous.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/icon/icon_Previous.png"))); // NOI18N
        Button_Previous.setPreferredSize(new java.awt.Dimension(30, 30));

        Button_Next.setBackground(new java.awt.Color(51, 255, 255));
        Button_Next.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/icon/icon_Next.png"))); // NOI18N
        Button_Next.setPreferredSize(new java.awt.Dimension(30, 30));

        jTable_LichSuSuDung.setBackground(new java.awt.Color(255, 255, 255));
        jTable_LichSuSuDung.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable_LichSuSuDung.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jTable_LichSuSuDung.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable_LichSuSuDung.setFocusable(false);
        jTable_LichSuSuDung.setRowHeight(25);
        jTable_LichSuSuDung.setSelectionBackground(new java.awt.Color(255, 0, 0));
        jTable_LichSuSuDung.setShowGrid(false);
        jTable_LichSuSuDung.setShowHorizontalLines(true);
        jTable_LichSuSuDung.getTableHeader().setReorderingAllowed(false);
        jScrollPane_Table.setViewportView(jTable_LichSuSuDung);

        Button_PrevousAll.setBackground(new java.awt.Color(51, 255, 255));
        Button_PrevousAll.setBorder(null);
        Button_PrevousAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/icon/icon_PreviousAll.png"))); // NOI18N
        Button_PrevousAll.setPreferredSize(new java.awt.Dimension(30, 30));

        Button_NextAll.setBackground(new java.awt.Color(51, 255, 255));
        Button_NextAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/swingkh/icon/icon_NextAll.png"))); // NOI18N
        Button_NextAll.setPreferredSize(new java.awt.Dimension(30, 30));

        imageAvatar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Computer.png"))); // NOI18N

        jLabel_LoaiMay.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_LoaiMay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_LoaiMay.setText("Loại máy");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Mã máy");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("CPU");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("GPU");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("Ram");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel20.setText("SSD");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel21.setText("Giá giờ");

        jLabel_MaMay.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_MaMay.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel_MaMay.setPreferredSize(new java.awt.Dimension(35, 20));

        jLabel_CPU.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_CPU.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel_CPU.setPreferredSize(new java.awt.Dimension(35, 20));

        jLabel_GPU.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_GPU.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        jLabel_Ram.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_Ram.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        jLabel_SSD.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_SSD.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        jLabel_GiaGio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_GiaGio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        javax.swing.GroupLayout panelShadow9Layout = new javax.swing.GroupLayout(panelShadow9);
        panelShadow9.setLayout(panelShadow9Layout);
        panelShadow9Layout.setHorizontalGroup(
            panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow9Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(imageAvatar1, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow9Layout.createSequentialGroup()
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(12, 12, 12)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel_Ram, javax.swing.GroupLayout.DEFAULT_SIZE, 203, Short.MAX_VALUE)
                            .addComponent(jLabel_CPU, javax.swing.GroupLayout.DEFAULT_SIZE, 203, Short.MAX_VALUE)
                            .addComponent(jLabel_MaMay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel_GPU, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel_GiaGio, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel_SSD, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jLabel_LoaiMay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        panelShadow9Layout.setVerticalGroup(
            panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow9Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow9Layout.createSequentialGroup()
                        .addComponent(jLabel_LoaiMay)
                        .addGap(12, 12, 12)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel_MaMay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel_SSD)
                                .addComponent(jLabel20))
                            .addGroup(panelShadow9Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel_CPU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_GiaGio)
                                    .addComponent(jLabel21)
                                    .addComponent(jLabel10))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(jLabel_GPU))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(jLabel_Ram)))
                    .addComponent(imageAvatar1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jTable_HoaDon.setBackground(new java.awt.Color(255, 255, 255));
        jTable_HoaDon.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable_HoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable_HoaDon);

        javax.swing.GroupLayout panel_HoaDonLayout = new javax.swing.GroupLayout(panel_HoaDon);
        panel_HoaDon.setLayout(panel_HoaDonLayout);
        panel_HoaDonLayout.setHorizontalGroup(
            panel_HoaDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_HoaDonLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panel_HoaDonLayout.setVerticalGroup(
            panel_HoaDonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_HoaDonLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGap(255, 255, 255)
                        .addComponent(Button_PrevousAll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Button_Previous, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Button_Next, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Button_NextAll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane_Table, javax.swing.GroupLayout.DEFAULT_SIZE, 711, Short.MAX_VALUE)
                            .addComponent(panelShadow9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel_HoaDon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_HoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addComponent(jScrollPane_Table, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Button_Previous, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Button_Next, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Button_NextAll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Button_PrevousAll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addComponent(panelShadow9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(41, Short.MAX_VALUE))
        );

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setText("Biểu đồ đường");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6))
                    .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel7))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(panelShadow2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panelShadow7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelShadow4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(121, Short.MAX_VALUE))
        );
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button Button_Next;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button Button_NextAll;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button Button_Previous;
    private nhom.gui.KHACHHANG_VIEW.swingkh.Button.Button Button_PrevousAll;
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.Chart barChart;
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart3;
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart_DoAn;
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart_Game;
    private nhom.gui.KHACHHANG_VIEW.swingkh.chart.GaugeChart gaugeChart_May;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.ImageAvatar imageAvatar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel_CPU;
    private javax.swing.JLabel jLabel_GPU;
    private javax.swing.JLabel jLabel_GiaGio;
    private javax.swing.JLabel jLabel_LoaiMay;
    private javax.swing.JLabel jLabel_MaMay;
    private javax.swing.JLabel jLabel_Ram;
    private javax.swing.JLabel jLabel_SSD;
    private javax.swing.JLabel jLabel_ThangDoAn6;
    private javax.swing.JLabel jLabel_ThangDoAn7;
    private javax.swing.JLabel jLabel_ThangDoAn8;
    private javax.swing.JLabel jLabel_ThangDoAn_ThangNay;
    private javax.swing.JLabel jLabel_ThangDoAn_ThangTruoc;
    private javax.swing.JLabel jLabel_ThangDoAn_ThangTruocKia;
    private javax.swing.JLabel jLabel_ThangGame_ThangNay;
    private javax.swing.JLabel jLabel_ThangGame_ThangTruoc;
    private javax.swing.JLabel jLabel_ThangGame_ThangTruocKia;
    private javax.swing.JLabel jLabel_ThangMay_ThangNay;
    private javax.swing.JLabel jLabel_ThangMay_ThangTruoc;
    private javax.swing.JLabel jLabel_ThangMay_ThangTruocKia;
    private javax.swing.JLabel jLabel_TienDoAnThangNay;
    private javax.swing.JLabel jLabel_TienDoAnThangNay2;
    private javax.swing.JLabel jLabel_TienDoAnThangTruoc;
    private javax.swing.JLabel jLabel_TienDoAnThangTruoc2;
    private javax.swing.JLabel jLabel_TienDoAnThangTruocKia;
    private javax.swing.JLabel jLabel_TienDoAnThangTruocKia2;
    private javax.swing.JLabel jLabel_TienGameThangNay;
    private javax.swing.JLabel jLabel_TienGameThangTruoc;
    private javax.swing.JLabel jLabel_TienGameTruocKia;
    private javax.swing.JLabel jLabel_TienMayThangNay;
    private javax.swing.JLabel jLabel_TienMayThangTruoc;
    private javax.swing.JLabel jLabel_TienMayThangTruocKia;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane_Table;
    private javax.swing.JTable jTable_HoaDon;
    private javax.swing.JTable jTable_LichSuSuDung;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow1;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow2;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow4;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow5;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow6;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow7;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panelShadow9;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panel_ChiTietDoAnVaGame;
    private nhom.gui.KHACHHANG_VIEW.swingkh.main.PanelShadow panel_HoaDon;
    // End of variables declaration//GEN-END:variables
}
