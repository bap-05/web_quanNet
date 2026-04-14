package nhom.BUSINESSLOGIC.KHACHHANG;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.DATAACCESS.Model.LoaiMay;
import nhom.DATAACCESS.Model.MayTinh;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form1;
import nhom.gui.KHACHHANG_VIEW.swingkh.chart.ModelChart;

import java.awt.Color;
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
import javax.swing.table.DefaultTableModel;

public class Form_1_Controller {
    private final Form1 view;
    private final KhachHang khachHang;
    private int currentPage = 1;
    private int pageSize = 10;
    private int totalRecords = 0;
    private int currentHoaDonPage = 1;
    private int totalHoaDonRecords = 0;
    private String selectedMaSuDung = null;

    public interface BillCreatedListener {
        void onBillCreated(String maSuDung, String maHoaDon);
    }

    private BillCreatedListener billCreatedListener;

    public Form_1_Controller(Form1 view, KhachHang khachHang) {
        this.view = view;
        this.khachHang = khachHang;
        setupMouseListener();
        initPaginationListeners();
        loadData();
        loadBarChartData();
        loadLichSuSuDung();
    }

    public void setBillCreatedListener(BillCreatedListener listener) {
        this.billCreatedListener = listener;
    }

    public void init() {
        view.getBarChart().addLegend("Đồ ăn", new Color(12, 84, 175), new Color(0, 108, 247));
        view.getBarChart().addLegend("Máy", new Color(54, 4, 143), new Color(104, 49, 200));
        view.getBarChart().addLegend("Game", new Color(5, 125, 0), new Color(95, 209, 69));
        view.getBarChart().start();
    }

    public void loadLichSuSuDung() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Mã Sử Dụng", "Mã Máy", "Tên Khu Vực", "Loại Máy", "Thời Gian Vào", "Thời Gian Ra"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        view.getJTable_LichSuSuDung().setModel(model);

        totalRecords = 0;

        if (khachHang == null || khachHang.getMaKhachHang() == null) {
            updatePaginationButtons();
            return;
        }

        String maKhachHang = khachHang.getMaKhachHang();

        String countSql = "SELECT COUNT(*) AS total FROM LichSuSuDung WHERE maKhachHang = ?";
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(countSql)) {
            stmt.setString(1, maKhachHang);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                totalRecords = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi đếm số bản ghi lịch sử sử dụng!");
            updatePaginationButtons();
            return;
        }

        String sql = "SELECT lssd.maSuDung, lssd.maMay, kv.tenKhu, lm.tenLoaiMay, " +
                     "lssd.thoiGianVao, lssd.thoiGianRa " +
                     "FROM LichSuSuDung lssd " +
                     "LEFT JOIN MayTinh mt ON lssd.maMay = mt.maMay " +
                     "LEFT JOIN KhuVuc kv ON mt.maKhu = kv.maKhu " +
                     "LEFT JOIN LoaiMay lm ON mt.maLoaiMay = lm.maLoaiMay " +
                     "WHERE lssd.maKhachHang = ? " +
                     "ORDER BY lssd.thoiGianVao DESC " +
                     "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maKhachHang);
            stmt.setInt(2, (currentPage - 1) * pageSize);
            stmt.setInt(3, pageSize);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String maSuDung = rs.getString("maSuDung");
                String maMay = rs.getString("maMay");
                String tenKhu = rs.getString("tenKhu");
                String tenLoaiMay = rs.getString("tenLoaiMay");
                Timestamp thoiGianVao = rs.getTimestamp("thoiGianVao");
                Timestamp thoiGianRa = rs.getTimestamp("thoiGianRa");

                model.addRow(new Object[]{
                    maSuDung,
                    maMay != null ? maMay : "N/A",
                    tenKhu != null ? tenKhu : "N/A",
                    tenLoaiMay != null ? tenLoaiMay : "N/A",
                    thoiGianVao != null ? thoiGianVao.toString() : "N/A",
                    thoiGianRa != null ? thoiGianRa.toString() : "N/A"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi tải dữ liệu lịch sử sử dụng: " + e.getMessage());
        }

        if (model.getRowCount() > 0) {
            view.getJTable_LichSuSuDung().setRowSelectionInterval(0, 0);
            String maSuDung = model.getValueAt(0, 0).toString();
            selectedMaSuDung = maSuDung;
            loadHoaDonByMaSuDung(maSuDung);
        }
        updatePaginationButtons();
    }

    public void loadHoaDonByMaSuDung(String maSuDung) {
        DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Mã Hóa Đơn", "Ngày", "Số Giờ Chơi", "Tổng Tiền"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        view.getJTable_HoaDon().setModel(model);

        totalHoaDonRecords = 0;

        if (maSuDung == null) {
            return;
        }

        String countSql = "SELECT COUNT(*) AS total FROM HoaDon WHERE maSuDung = ?";
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(countSql)) {
            stmt.setString(1, maSuDung);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                totalHoaDonRecords = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi đếm số bản ghi hóa đơn!");
            return;
        }

        String sql = "SELECT hd.maHoaDon, hd.ngay, hd.soGioChoi, " +
                     "COALESCE((SELECT SUM(ctda.soLuong * ctda.donGia) " +
                     "          FROM HoaDonDoAn ctda " +
                     "          WHERE ctda.maHDDoAn = hd.maHoaDon), 0) + " +
                     "COALESCE((SELECT SUM(ctg.soLuong * ctg.donGia) " +
                     "          FROM HoaDonGame ctg " +
                     "          WHERE ctg.maHDGame = hd.maHoaDon), 0) AS tongTien " +
                     "FROM HoaDon hd " +
                     "WHERE hd.maSuDung = ? " +
                     "ORDER BY hd.ngay DESC " +
                     "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maSuDung);
            stmt.setInt(2, (currentHoaDonPage - 1) * pageSize);
            stmt.setInt(3, pageSize);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String maHoaDon = rs.getString("maHoaDon");
                Timestamp ngay = rs.getTimestamp("ngay");
                int soGioChoi = rs.getInt("soGioChoi");
                double tongTien = rs.getDouble("tongTien");

                model.addRow(new Object[]{
                    maHoaDon,
                    ngay != null ? ngay.toString() : "N/A",
                    soGioChoi,
                    String.format("%.0f VND", tongTien)
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi tải dữ liệu hóa đơn: " + e.getMessage());
        }

        if (model.getRowCount() > 0) {
            view.getJTable_HoaDon().setRowSelectionInterval(0, 0);
        }
    }

    private void setupMouseListener() {
        view.getJTable_LichSuSuDung().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && !e.isConsumed()) {
                    e.consume();
                    int row = view.getJTable_LichSuSuDung().getSelectedRow();
                    if (row != -1) {
                        String maMay = view.getJTable_LichSuSuDung().getValueAt(row, 1).toString();
                        String maSuDung = view.getJTable_LichSuSuDung().getValueAt(row, 0).toString();
                        selectedMaSuDung = maSuDung;
                        if (!maMay.equals("N/A")) {
                            MayTinh may = getMayByMaMay(maMay);
                            if (may != null) {
                                view.getJLabel_MaMay().setText(may.getMaMay());
                                view.getJLabel_CPU().setText(may.getCpu());
                                view.getJLabel_GPU().setText(may.getGpu());
                                view.getJLabel_Ram().setText(may.getRam());
                                view.getJLabel_SSD().setText(may.getSsd());
                                view.getJLabel_GiaGio().setText(String.format("%.0f VND", may.getGiaGio()));
                                view.getJLabel_LoaiMay().setText(may.getLoaiMay() != null ? may.getLoaiMay().getTenLoaiMay() : "N/A");
                            } else {
                                JOptionPane.showMessageDialog(view, "Không tìm thấy thông tin máy!");
                            }
                        } else {
                            view.getJLabel_MaMay().setText("N/A");
                            view.getJLabel_CPU().setText("N/A");
                            view.getJLabel_GPU().setText("N/A");
                            view.getJLabel_Ram().setText("N/A");
                            view.getJLabel_SSD().setText("N/A");
                            view.getJLabel_GiaGio().setText("N/A");
                            view.getJLabel_LoaiMay().setText("N/A");
                        }
                        loadHoaDonByMaSuDung(maSuDung);
                        currentHoaDonPage = 1;
                    }
                }
            }
        });
    }

    private MayTinh getMayByMaMay(String maMay) {
        String sql = "SELECT mt.*, lm.tenLoaiMay " +
                     "FROM MayTinh mt " +
                     "JOIN LoaiMay lm ON mt.maLoaiMay = lm.maLoaiMay " +
                     "WHERE mt.maMay = ?";
        
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maMay);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    MayTinh may = new MayTinh();
                    may.setMaMay(rs.getString("maMay"));
                    may.setCpu(rs.getString("cpu"));
                    may.setGpu(rs.getString("gpu"));
                    may.setRam(rs.getString("ram"));
                    may.setSsd(rs.getString("ssd"));
                    may.setGiaGio(rs.getDouble("giaGio"));
                    LoaiMay loaiMay = new LoaiMay();
                    loaiMay.setTenLoaiMay(rs.getString("tenLoaiMay"));
                    may.setLoaiMay(loaiMay);
                    return may;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi tải thông tin máy!");
        }
        return null;
    }

    private void updatePaginationButtons() {
        int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
        if (totalRecords > 0 && totalPages == 0) totalPages = 1;
        if (currentPage > totalPages) currentPage = totalPages;
        if (currentPage < 1) currentPage = 1;

        view.getButton_PrevousAll().setEnabled(currentPage > 1 || totalRecords > 0);
        view.getButton_Previous().setEnabled(currentPage > 1 || (view.getJTable_LichSuSuDung().getRowCount() > 0 && view.getJTable_LichSuSuDung().getSelectedRow() > 0));
        view.getButton_Next().setEnabled(currentPage < totalPages || (view.getJTable_LichSuSuDung().getRowCount() > 0 && view.getJTable_LichSuSuDung().getSelectedRow() < view.getJTable_LichSuSuDung().getRowCount() - 1));
        view.getButton_NextAll().setEnabled(currentPage < totalPages || totalRecords > 0);
    }

    private void initPaginationListeners() {
        view.getButton_PrevousAll().addActionListener(e -> {
            if (khachHang == null) {
                JOptionPane.showMessageDialog(view, "Khách hàng chưa được khởi tạo!");
                return;
            }
            currentPage = 1;
            loadLichSuSuDung();
        });

        view.getButton_Previous().addActionListener(e -> {
            if (khachHang == null) {
                JOptionPane.showMessageDialog(view, "Khách hàng chưa được khởi tạo!");
                return;
            }
            int selectedRow = view.getJTable_LichSuSuDung().getSelectedRow();
            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);

            if (selectedRow > 0) {
                view.getJTable_LichSuSuDung().setRowSelectionInterval(selectedRow - 1, selectedRow - 1);
            } else if (currentPage > 1) {
                currentPage--;
                loadLichSuSuDung();
                if (view.getJTable_LichSuSuDung().getRowCount() > 0) {
                    view.getJTable_LichSuSuDung().setRowSelectionInterval(view.getJTable_LichSuSuDung().getRowCount() - 1, view.getJTable_LichSuSuDung().getRowCount() - 1);
                }
            }
        });

        view.getButton_Next().addActionListener(e -> {
            if (khachHang == null) {
                JOptionPane.showMessageDialog(view, "Khách hàng chưa được khởi tạo!");
                return;
            }
            int selectedRow = view.getJTable_LichSuSuDung().getSelectedRow();
            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);

            if (selectedRow >= 0 && selectedRow < view.getJTable_LichSuSuDung().getRowCount() - 1) {
                view.getJTable_LichSuSuDung().setRowSelectionInterval(selectedRow + 1, selectedRow + 1);
            } else if (currentPage < totalPages) {
                currentPage++;
                loadLichSuSuDung();
                if (view.getJTable_LichSuSuDung().getRowCount() > 0) {
                    view.getJTable_LichSuSuDung().setRowSelectionInterval(0, 0);
                }
            }
        });

        view.getButton_NextAll().addActionListener(e -> {
            if (khachHang == null) {
                JOptionPane.showMessageDialog(view, "Khách hàng chưa được khởi tạo!");
                return;
            }
            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
            currentPage = totalPages > 0 ? totalPages : 1;
            loadLichSuSuDung();
            if (view.getJTable_LichSuSuDung().getRowCount() > 0) {
                view.getJTable_LichSuSuDung().setRowSelectionInterval(view.getJTable_LichSuSuDung().getRowCount() - 1, view.getJTable_LichSuSuDung().getRowCount() - 1);
            }
        });
    }

   public void loadBarChartData() {
        DecimalFormat df = new DecimalFormat("#,##0");
        if (khachHang == null || khachHang.getMaKhachHang() == null) {
            view.getBarChart().clear();
            view.getBarChart().start();
            // JOptionPane.showMessageDialog(view, "Không có thông tin khách hàng!");
            return;
        }

        String maKhachHang = khachHang.getMaKhachHang();

        try (Connection conn = JDBCUtil.getConnection()) {
            String sql = "SELECT " +
                         "DATENAME(MONTH, hd.ngay) + ' ' + CAST(YEAR(hd.ngay) AS VARCHAR(4)) AS Thang, " +
                         "COALESCE(SUM(hd.soGioChoi * 10000), 0) AS DoanhThuMay, " +
                         "COALESCE(SUM(ctda.soLuong * ctda.donGia), 0) AS DoanhThuDoAn, " +
                         "COALESCE(SUM(ctg.soLuong * ctg.donGia), 0) AS DoanhThuGame " +
                         "FROM HoaDon hd " +
                         "JOIN LichSuSuDung lssd ON hd.maSuDung = lssd.maSuDung " +
                         "LEFT JOIN HoaDonDoAn ctda ON hd.maHoaDon = ctda.maHDDoAn " +
                         "LEFT JOIN HoaDonGame ctg ON hd.maHoaDon = ctg.maHDGame " +
                         "WHERE lssd.maKhachHang = ? " +
                         "GROUP BY YEAR(hd.ngay), MONTH(hd.ngay), DATENAME(MONTH, hd.ngay) " +
                         "ORDER BY YEAR(hd.ngay), MONTH(hd.ngay)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, maKhachHang);
                try (ResultSet rs = stmt.executeQuery()) {
                    view.getBarChart().clear();
                    
                    while (rs.next()) {
                        String thang = rs.getString("Thang");
                        double doAn = rs.getDouble("DoanhThuDoAn");
                        double may = rs.getDouble("DoanhThuMay");
                        double game = rs.getDouble("DoanhThuGame");
                        view.getBarChart().addData(new ModelChart(thang, new double[]{doAn, may, game}));
                    }
                    
                    view.getBarChart().start();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi tải dữ liệu biểu đồ!");
        }
    }

    public void loadData() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("###,###,### VND", symbols);

        if (khachHang == null || khachHang.getMaKhachHang() == null) {
            setDefaultValues();
            // JOptionPane.showMessageDialog(view, "Không có thông tin khách hàng!");
            return;
        }

        String maKhachHang = khachHang.getMaKhachHang();

        try (Connection conn = JDBCUtil.getConnection()) {
            if (conn == null) {
                setDefaultValues();
                return;
            }

            // Lấy ba tháng gần nhất của khách hàng
            String sqlMonths = "SELECT DISTINCT TOP 3 MONTH(hd.ngay) AS thang, YEAR(hd.ngay) AS nam " +
                               "FROM HoaDon hd " +
                               "JOIN LichSuSuDung lssd ON hd.maSuDung = lssd.maSuDung " +
                               "WHERE lssd.maKhachHang = ? " +
                               "ORDER BY nam DESC, thang DESC";
            int[] months = new int[3];
            int index = 0;
            try (PreparedStatement stmtMonths = conn.prepareStatement(sqlMonths)) {
                stmtMonths.setString(1, maKhachHang);
                try (ResultSet rsMonths = stmtMonths.executeQuery()) {
                    if (!rsMonths.next()) {
                        setDefaultValues();
                    } else {
                        do {
                            months[index] = rsMonths.getInt("thang");
                            index++;
                        } while (rsMonths.next() && index < 3);
                        setThang(index >= 3 ? months[2] : 0, index >= 2 ? months[1] : 0, index >= 1 ? months[0] : 0);
                    }
                }
            }

            // Doanh thu đồ ăn
            String sqlDoAn = "SELECT MONTH(hd.ngay) AS thang, SUM(ct.soLuong * ct.donGia) AS doanhThuDoAn " +
                             "FROM HoaDonDoAn ct " +
                             "JOIN HoaDon hd ON ct.maHDDoAn = hd.maHoaDon " +
                             "JOIN LichSuSuDung lssd ON hd.maSuDung = lssd.maSuDung " +
                             "WHERE lssd.maKhachHang = ? AND MONTH(hd.ngay) IN (?,?,?) " +
                             "GROUP BY MONTH(hd.ngay)";
            double[] doanhThuDoAn = new double[3];
            try (PreparedStatement stmtDoAn = conn.prepareStatement(sqlDoAn)) {
                stmtDoAn.setString(1, maKhachHang);
                stmtDoAn.setInt(2, months[0]);
                stmtDoAn.setInt(3, months[1]);
                stmtDoAn.setInt(4, months[2]);
                ResultSet rsDoAn = stmtDoAn.executeQuery();
                while (rsDoAn.next()) {
                    int thang = rsDoAn.getInt("thang");
                    for (int i = 0; i < 3; i++) {
                        if (thang == months[i]) {
                            doanhThuDoAn[i] = rsDoAn.getDouble("doanhThuDoAn");
                            break;
                        }
                    }
                }
                setTienDoAn(df.format(doanhThuDoAn[2]), df.format(doanhThuDoAn[1]), df.format(doanhThuDoAn[0]));
            }

            // Doanh thu máy
            String sqlMay = "SELECT MONTH(hd.ngay) AS thang, SUM(hd.soGioChoi * 10000) AS doanhThuMay " +
                            "FROM HoaDon hd " +
                            "JOIN LichSuSuDung lssd ON hd.maSuDung = lssd.maSuDung " +
                            "WHERE lssd.maKhachHang = ? AND MONTH(hd.ngay) IN (?,?,?) " +
                            "GROUP BY MONTH(hd.ngay)";
            double[] doanhThuMay = new double[3];
            try (PreparedStatement stmtMay = conn.prepareStatement(sqlMay)) {
                stmtMay.setString(1, maKhachHang);
                stmtMay.setInt(2, months[0]);
                stmtMay.setInt(3, months[1]);
                stmtMay.setInt(4, months[2]);
                ResultSet rsMay = stmtMay.executeQuery();
                while (rsMay.next()) {
                    int thang = rsMay.getInt("thang");
                    for (int i = 0; i < 3; i++) {
                        if (thang == months[i]) {
                            doanhThuMay[i] = rsMay.getDouble("doanhThuMay");
                            break;
                        }
                    }
                }
                setTienMay(df.format(doanhThuMay[2]), df.format(doanhThuMay[1]), df.format(doanhThuMay[0]));
            }

            // Doanh thu game
            String sqlGame = "SELECT MONTH(hd.ngay) AS thang, SUM(ct.soLuong * ct.donGia) AS doanhThuGame " +
                             "FROM HoaDonGame ct " +
                             "JOIN HoaDon hd ON ct.maHDGame = hd.maHoaDon " +
                             "JOIN LichSuSuDung lssd ON hd.maSuDung = lssd.maSuDung " +
                             "WHERE lssd.maKhachHang = ? AND MONTH(hd.ngay) IN (?,?,?) " +
                             "GROUP BY MONTH(hd.ngay)";
            double[] doanhThuGame = new double[3];
            try (PreparedStatement stmtGame = conn.prepareStatement(sqlGame)) {
                stmtGame.setString(1, maKhachHang);
                stmtGame.setInt(2, months[0]);
                stmtGame.setInt(3, months[1]);
                stmtGame.setInt(4, months[2]);
                ResultSet rsGame = stmtGame.executeQuery();
                while (rsGame.next()) {
                    int thang = rsGame.getInt("thang");
                    for (int i = 0; i < 3; i++) {
                        if (thang == months[i]) {
                            doanhThuGame[i] = rsGame.getDouble("doanhThuGame");
                            break;
                        }
                    }
                }
                setTienGame(df.format(doanhThuGame[2]), df.format(doanhThuGame[1]), df.format(doanhThuGame[0]));
            }

            // Cập nhật biểu đồ gauge cho tỷ lệ tăng trưởng
            int doanhThuDoAnThangTruoc = parseCurrency(view.getJLabel_TienDoAnThangTruoc().getText());
            int doanhThuDoAnThangNay = parseCurrency(view.getJLabel_TienDoAnThangNay().getText());
            int tyLeDoAn = calculateGrowthRate(doanhThuDoAnThangNay, doanhThuDoAnThangTruoc);
            view.getGaugeChart_DoAn().setValueWithAnimation(tyLeDoAn);

            int doanhThuMayThangTruoc = parseCurrency(view.getJLabel_TienMayThangTruoc().getText());
            int doanhThuMayThangNay = parseCurrency(view.getJLabel_TienMayThangNay().getText());
            int tyLeMay = calculateGrowthRate(doanhThuMayThangNay, doanhThuMayThangTruoc);
            view.getGaugeChart_May().setValueWithAnimation(tyLeMay);

            int doanhThuGameThangTruoc = parseCurrency(view.getJLabel_TienGameThangTruoc().getText());
            int doanhThuGameThangNay = parseCurrency(view.getJLabel_TienGameThangNay().getText());
            int tyLeGame = calculateGrowthRate(doanhThuGameThangNay, doanhThuGameThangTruoc);
            view.getGaugeChart_Game().setValueWithAnimation(tyLeGame);

        } catch (SQLException e) {
            e.printStackTrace();
            setDefaultValues();
            JOptionPane.showMessageDialog(view, "Lỗi tải dữ liệu: " + e.getMessage());
        }
    }

    private void setDefaultValues() {
        setThang(0, 0, 0);
        setTienDoAn("0 VND", "0 VND", "0 VND");
        setTienMay("0 VND", "0 VND", "0 VND");
        setTienGame("0 VND", "0 VND", "0 VND");
    }

    private int calculateGrowthRate(int currentMonth, int previousMonth) {
        if (previousMonth == 0) {
            return currentMonth > 0 ? 100 : 0;
        }
        return (int) (((currentMonth - previousMonth) / (float) previousMonth) * 100);
    }

    private int parseCurrency(String currencyStr) {
        try {
            String numberStr = currencyStr.replaceAll("[^\\d]", "");
            return Integer.parseInt(numberStr);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setThang(int n, int a, int b) {
        view.getJLabel_ThangDoAn_ThangTruocKia().setText("Tháng " + n);
        view.getJLabel_ThangDoAn_ThangTruoc().setText("Tháng " + a);
        view.getJLabel_ThangDoAn_ThangNay().setText("Tháng " + b);
        
        view.getJLabel_ThangMay_ThangTruocKia().setText("Tháng " + n);
        view.getJLabel_ThangMay_ThangTruoc().setText("Tháng " + a);
        view.getJLabel_ThangMay_ThangNay().setText("Tháng " + b);
        
        view.getJLabel_ThangGame_ThangTruocKia().setText("Tháng " + n);
        view.getJLabel_ThangGame_ThangTruoc().setText("Tháng " + a);
        view.getJLabel_ThangGame_ThangNay().setText("Tháng " + b);
    }

    public void setTienDoAn(String n, String a, String b) {
        view.getJLabel_TienDoAnThangTruocKia().setText(n);
        view.getJLabel_TienDoAnThangTruoc().setText(a);
        view.getJLabel_TienDoAnThangNay().setText(b);
    }

    public void setTienMay(String n, String a, String b) {
        view.getJLabel_TienMayThangTruocKia().setText(n);
        view.getJLabel_TienMayThangTruoc().setText(a);
        view.getJLabel_TienMayThangNay().setText(b);
    }

    public void setTienGame(String n, String a, String b) {
        view.getJLabel_TienGameTruocKia().setText(n);
        view.getJLabel_TienGameThangTruoc().setText(a);
        view.getJLabel_TienGameThangNay().setText(b);
    }

    public void refreshData(String maSuDung, String maHoaDon) {
        currentPage = 1;
        loadLichSuSuDung();
        if (maSuDung != null) {
            selectedMaSuDung = maSuDung;
            loadHoaDonByMaSuDung(maSuDung);
            DefaultTableModel model = (DefaultTableModel) view.getJTable_LichSuSuDung().getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(maSuDung)) {
                    view.getJTable_LichSuSuDung().setRowSelectionInterval(i, i);
                    break;
                }
            }
        }
    }
}