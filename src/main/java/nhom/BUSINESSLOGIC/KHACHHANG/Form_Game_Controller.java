package nhom.BUSINESSLOGIC.KHACHHANG;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form_Game;

import javax.swing.*;
import java.sql.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Form_Game_Controller {
    private Form_Game formGame;
    private String maKhachHang;
    private Map<String, Double> gamePrices;
    private Map<String, String> gameNames;
    private NumberFormat currencyFormat;
    private SimpleDateFormat timeFormat;
    private SimpleDateFormat dateFormat;

    public Form_Game_Controller(Form_Game formGame, String maKhachHang) {
        this.formGame = formGame;
        this.maKhachHang = maKhachHang;
        this.gamePrices = new HashMap<>();
        this.gameNames = new HashMap<>();
        this.currencyFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        this.timeFormat = new SimpleDateFormat("hh:mma", Locale.US);
        this.dateFormat = new SimpleDateFormat("d/M/yyyy");
        initialize();
    }

    private void initialize() {
        if (!testConnection()) {
            JOptionPane.showMessageDialog(formGame, "Không thể kết nối đến cơ sở dữ liệu. Vui lòng kiểm tra cấu hình.", "Lỗi Kết Nối", JOptionPane.ERROR_MESSAGE);
            return;
        }
        loadGamePrices();
        setupCheckBoxListeners();
        setupPaymentButtons();
        updateBillDetails();
    }

    private boolean testConnection() {
        try (Connection conn = JDBCUtil.getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Kết nối thất bại: " + e.getMessage());
            return false;
        }
    }

    private void loadGamePrices() {
        String sql = "SELECT maGame, tenGame, giaGame FROM Game WHERE maGame IN (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "G00007");
            stmt.setString(2, "G00010");
            stmt.setString(3, "G00011");
            stmt.setString(4, "G00012");
            stmt.setString(5, "G00013");
            stmt.setString(6, "G00014");
            stmt.setString(7, "G00015");
            stmt.setString(8, "G00016");
            stmt.setString(9, "G00017");
            stmt.setString(10, "G00018");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String maGame = rs.getString("maGame");
                String tenGame = rs.getString("tenGame");
                double giaGame = rs.getDouble("giaGame");
                gamePrices.put(maGame, giaGame);
                gameNames.put(maGame, tenGame);
            }

            updatePriceLabels();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(formGame, "Lỗi khi tải giá game: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePriceLabels() {
        formGame.getJLabel_Food1_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00007", 0.0)));
        formGame.getJLabel_Food2_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00010", 0.0)));
        formGame.getJLabel_Food3_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00011", 0.0)));
        formGame.getJLabel_Food4_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00012", 0.0)));
        formGame.getJLabel_Food5_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00013", 0.0)));
        formGame.getJLabel_Food6_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00014", 0.0)));
        formGame.getJLabel_Food7_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00015", 0.0)));
        formGame.getJLabel_Food8_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00016", 0.0)));
        formGame.getJLabel_Food9_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00017", 0.0)));
        formGame.getJLabel_Food10_GiaCa().setText(currencyFormat.format(gamePrices.getOrDefault("G00018", 0.0)));
    }

    private void setupCheckBoxListeners() {
        formGame.getJCheckBox_ThemVaoHoaDonFood1().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood2().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood3().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood4().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood5().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood6().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood7().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood8().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood9().addActionListener(e -> updateBillDetails());
        formGame.getJCheckBox_ThemVaoHoaDonFood10().addActionListener(e -> updateBillDetails());
    }

    private void setupPaymentButtons() {
        formGame.getJButton_ThanhToanTrucTiep().addActionListener(e -> saveBill("Trực tiếp"));
        formGame.getJButton_ThanhToanTaiKhoan().addActionListener(e -> {
            double total = parseTotalAmount();
            checkAccountBalance(total);
        });
    }

    private double parseTotalAmount() {
        try {
            String amountText = formGame.getTxt_SoTienHoaDon().getText().replaceAll("[^0-9,]", "").replace(",", ".");
            return Double.parseDouble(amountText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(formGame, "Lỗi định dạng số tiền hóa đơn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return 0.0;
        }
    }

    private void checkAccountBalance(double total) {
        try (Connection conn = JDBCUtil.getConnection()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(formGame, "Không thể kết nối tới database!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "SELECT soDu FROM KhachHang WHERE maKhachHang = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, maKhachHang);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("soDu");
                if (balance >= total) {
                    updateBalance(conn, balance - total);
                    saveBill("Tài khoản");
                } else {
                    JOptionPane.showMessageDialog(formGame,
                        "Số dư không đủ (" + currencyFormat.format(balance) + "). Vui lòng nạp thêm tiền!",
                        "Thiếu số dư", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(formGame, "Không tìm thấy tài khoản!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formGame, "Lỗi khi kiểm tra số dư: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBalance(Connection conn, double newBalance) throws SQLException {
        String sql = "UPDATE KhachHang SET soDu = ? WHERE maKhachHang = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDouble(1, newBalance);
        stmt.setString(2, maKhachHang);
        stmt.executeUpdate();
        stmt.close();
    }

    private String generateMaHoaDon() {
        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT MAX(CAST(SUBSTRING(maHoaDon, 3, 4) AS INT)) AS maxSeq FROM HoaDon WHERE maHoaDon LIKE 'HD%'")) {
            ResultSet rs = stmt.executeQuery();
            int nextSeq = 1;
            if (rs.next() && rs.getInt("maxSeq") > 0) {
                nextSeq = rs.getInt("maxSeq") + 1;
            }
            return String.format("HD%04d", nextSeq);
        } catch (SQLException ex) {
            ex.printStackTrace();
            return "HD0001";
        }
    }

    private String getOrCreateMaLichSuSuDung(Connection conn, Date billDate) throws SQLException {
        java.sql.Date sqlBillDate = new java.sql.Date(billDate.getTime());
        String sqlCheck = "SELECT maSuDung FROM LichSuSuDung WHERE maKhachHang = ? AND CAST(thoiGianVao AS DATE) = ?";
        PreparedStatement stmtCheck = conn.prepareStatement(sqlCheck);
        stmtCheck.setString(1, maKhachHang);
        stmtCheck.setDate(2, sqlBillDate);
        ResultSet rs = stmtCheck.executeQuery();

        if (rs.next()) {
            String maSuDung = rs.getString("maSuDung");
            rs.close();
            stmtCheck.close();
            return maSuDung;
        }
        rs.close();
        stmtCheck.close();

        String sqlMax = "SELECT MAX(CAST(SUBSTRING(maSuDung, 3, 4) AS INT)) AS maxSeq FROM LichSuSuDung WHERE maSuDung LIKE 'LS%'";
        PreparedStatement stmtMax = conn.prepareStatement(sqlMax);
        ResultSet rsMax = stmtMax.executeQuery();
        int nextSeq = 1;
        if (rsMax.next() && rsMax.getInt("maxSeq") > 0) {
            nextSeq = rsMax.getInt("maxSeq") + 1;
        }
        rsMax.close();
        stmtMax.close();

        String maSuDung = String.format("LS%04d", nextSeq);
        String sqlInsert = "INSERT INTO LichSuSuDung (maSuDung, maKhachHang, thoiGianVao) VALUES (?, ?, ?)";
        PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert);
        stmtInsert.setString(1, maSuDung);
        stmtInsert.setString(2, maKhachHang);
        stmtInsert.setTimestamp(3, new java.sql.Timestamp(billDate.getTime()));
        stmtInsert.executeUpdate();
        stmtInsert.close();

        return maSuDung;
    }

    private void saveBill(String paymentMethod) {
        Connection conn = null;
        try {
            conn = JDBCUtil.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(formGame, "Không thể kết nối tới database!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            conn.setAutoCommit(false);
            String maHoaDon = generateMaHoaDon();
            if (maHoaDon.length() != 6) {
                throw new SQLException("Mã hóa đơn không hợp lệ: " + maHoaDon);
            }

            Date billDate = new Date();
            String maSuDung = getOrCreateMaLichSuSuDung(conn, billDate);
            double total = parseTotalAmount();

            String sqlHoaDon = "INSERT INTO HoaDon (maHoaDon, maKhachHang, maSuDung, ngay, ngayDat, tongTienDoAn, tongTien, trangThai) " +
                              "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmtHoaDon = conn.prepareStatement(sqlHoaDon);
            stmtHoaDon.setString(1, maHoaDon);
            stmtHoaDon.setString(2, maKhachHang);
            stmtHoaDon.setString(3, maSuDung);
            stmtHoaDon.setDate(4, new java.sql.Date(billDate.getTime()));
            stmtHoaDon.setTimestamp(5, new java.sql.Timestamp(billDate.getTime()));
            stmtHoaDon.setDouble(6, total);
            stmtHoaDon.setDouble(7, total);
            stmtHoaDon.setString(8, "Đã thanh toán");
            stmtHoaDon.executeUpdate();
            stmtHoaDon.close();

            JCheckBox[] checkBoxes = {
                formGame.getJCheckBox_ThemVaoHoaDonFood1(), formGame.getJCheckBox_ThemVaoHoaDonFood2(),
                formGame.getJCheckBox_ThemVaoHoaDonFood3(), formGame.getJCheckBox_ThemVaoHoaDonFood4(),
                formGame.getJCheckBox_ThemVaoHoaDonFood5(), formGame.getJCheckBox_ThemVaoHoaDonFood6(),
                formGame.getJCheckBox_ThemVaoHoaDonFood7(), formGame.getJCheckBox_ThemVaoHoaDonFood8(),
                formGame.getJCheckBox_ThemVaoHoaDonFood9(), formGame.getJCheckBox_ThemVaoHoaDonFood10()
            };

            String[] maGames = {
                "G00007", "G00010", "G00011", "G00012", "G00013",
                "G00014", "G00015", "G00016", "G00017", "G00018"
            };

            String sqlHoaDonGame = "INSERT INTO HoaDonGame (maHDGame, maGame, soLuong, donGia, thanhTien) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmtHoaDonGame = conn.prepareStatement(sqlHoaDonGame);

            for (int i = 0; i < checkBoxes.length; i++) {
                if (checkBoxes[i].isSelected()) {
                    int quantity = 1;
                    double price = gamePrices.get(maGames[i]);
                    double itemTotal = price * quantity;

                    stmtHoaDonGame.setString(1, maHoaDon);
                    stmtHoaDonGame.setString(2, maGames[i]);
                    stmtHoaDonGame.setInt(3, quantity);
                    stmtHoaDonGame.setDouble(4, price);
                    stmtHoaDonGame.setDouble(5, itemTotal);
                    stmtHoaDonGame.executeUpdate();
                }
            }
            stmtHoaDonGame.close();

            conn.commit();
            JOptionPane.showMessageDialog(formGame, "Thanh toán thành công! Mã hóa đơn: " + maHoaDon, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } catch (SQLException ex) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formGame, "Lỗi khi lưu hóa đơn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            JDBCUtil.closeConnection(conn);
        }
    }

    private void clearForm() {
        formGame.getJCheckBox_ThemVaoHoaDonFood1().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood2().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood3().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood4().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood5().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood6().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood7().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood8().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood9().setSelected(false);
        formGame.getJCheckBox_ThemVaoHoaDonFood10().setSelected(false);
        formGame.getJTextArea1().setText("");
        formGame.getTxt_SoTienHoaDon().setText("");
    }

    private void updateBillDetails() {
        JCheckBox[] checkBoxes = {
            formGame.getJCheckBox_ThemVaoHoaDonFood1(), formGame.getJCheckBox_ThemVaoHoaDonFood2(),
            formGame.getJCheckBox_ThemVaoHoaDonFood3(), formGame.getJCheckBox_ThemVaoHoaDonFood4(),
            formGame.getJCheckBox_ThemVaoHoaDonFood5(), formGame.getJCheckBox_ThemVaoHoaDonFood6(),
            formGame.getJCheckBox_ThemVaoHoaDonFood7(), formGame.getJCheckBox_ThemVaoHoaDonFood8(),
            formGame.getJCheckBox_ThemVaoHoaDonFood9(), formGame.getJCheckBox_ThemVaoHoaDonFood10()
        };

        String[] maGames = {
            "G00007", "G00010", "G00011", "G00012", "G00013",
            "G00014", "G00015", "G00016", "G00017", "G00018"
        };

        Date now = new Date();
        String currentTime = timeFormat.format(now);
        String currentDate = dateFormat.format(now);

        StringBuilder billDetails = new StringBuilder();
        billDetails.append("************************ 23T1 Games ************************\n");
        billDetails.append(String.format("Thời gian: %s, %s\n", currentTime, currentDate));
        billDetails.append("****************************************************|\n");
        billDetails.append(String.format("| %-3s | %-25s | %6s | %12s |\n", "STT", "Tên Game", "Số lượng", "Tổng"));
        billDetails.append("|-----+-------------------|--------|--------------|\n");

        double total = 0.0;
        int itemNumber = 1;

        for (int i = 0; i < checkBoxes.length; i++) {
            if (checkBoxes[i].isSelected()) {
                String gameName = gameNames.getOrDefault(maGames[i], "Unknown Game");
                if (gameName.equals("Unknown Game")) {
                    System.out.println("Warning: No name for game " + maGames[i]);
                }
                double price = gamePrices.getOrDefault(maGames[i], 0.0);
                if (price == 0.0) {
                    System.out.println("Warning: No price for game " + maGames[i]);
                }
                int quantity = 1;
                double itemTotal = price * quantity;

                billDetails.append(String.format("| %-3d | %-25s | %6d | %12s |\n",
                        itemNumber++, gameName, quantity, currencyFormat.format(itemTotal)));
                total += itemTotal;
            }
        }

        billDetails.append("|-----|-------------------|--------|--------------|\n");
        formGame.getJTextArea1().setText(billDetails.toString());
        formGame.getTxt_SoTienHoaDon().setText(currencyFormat.format(total));
    }
}