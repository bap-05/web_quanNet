package nhom.BUSINESSLOGIC.KHACHHANG;

import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.gui.KHACHHANG_VIEW.swingkh.Form.Form_DoAn;

public class Form_DoAn_Controller {
    private KhachHang kh;
    private Form_DoAn formDoAn;
    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    private final String[] foodNames = {
        "Pizza", "Coca", "Hamburger", "Trà sữa", "Mỳ ý",
        "Gà rán", "Pepsi", "Bánh mì", "Nước ép cam", "Bún bò"
    };

    public Form_DoAn_Controller(Form_DoAn formDoAn, KhachHang kh) {
        this.formDoAn = formDoAn;
        this.kh = kh;
        formDoAn.getJTextArea1().setFont(new Font("Arial", Font.PLAIN, 14));
        loadFoodPrices();
        handleCheckBoxEvents();
        setupPaymentButtons();
        updateBillDetails();
    }

    private void loadFoodPrices() {
        Connection conn = null;
        try {
            conn = JDBCUtil.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(formDoAn, "Không thể kết nối tới database!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "SELECT maDoAn, giaDoAn FROM DoAn WHERE maDoAn LIKE 'DA%' ORDER BY maDoAn";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            JLabel[] priceLabels = {
                formDoAn.getJLabel_Food1_GiaCa(), formDoAn.getJLabel_Food2_GiaCa(),
                formDoAn.getJLabel_Food3_GiaCa(), formDoAn.getJLabel_Food4_GiaCa(),
                formDoAn.getJLabel_Food5_GiaCa(), formDoAn.getJLabel_Food6_GiaCa(),
                formDoAn.getJLabel_Food7_GiaCa(), formDoAn.getJLabel_Food8_GiaCa(),
                formDoAn.getJLabel_Food9_GiaCa(), formDoAn.getJLabel_Food10_GiaCa()
            };

            int index = 0;
            while (rs.next() && index < priceLabels.length) {
                String maDoAn = rs.getString("maDoAn");
                double price = rs.getDouble("giaDoAn");
                if (maDoAn.equals(String.format("DA%04d", index + 1))) {
                    priceLabels[index].setText(currencyFormat.format(price));
                    index++;
                }
            }

            if (index < priceLabels.length) {
                JOptionPane.showMessageDialog(formDoAn, "Không đủ dữ liệu đồ ăn trong database!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            }

            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formDoAn, "Lỗi khi tải giá đồ ăn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            JDBCUtil.closeConnection(conn);
        }
    }

    private void handleCheckBoxEvents() {
        JCheckBox[] checkBoxes = {
            formDoAn.getJCheckBox_ThemVaoHoaDonFood1(), formDoAn.getJCheckBox_ThemVaoHoaDonFood2(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood3(), formDoAn.getJCheckBox_ThemVaoHoaDonFood4(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood5(), formDoAn.getJCheckBox_ThemVaoHoaDonFood6(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood7(), formDoAn.getJCheckBox_ThemVaoHoaDonFood8(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood9(), formDoAn.getJCheckBox_ThemVaoHoaDonFood10()
        };

        JSpinner[] spinners = {
            formDoAn.getJSpinner_SoLuongFood1(), formDoAn.getJSpinner_SoLuongFood2(),
            formDoAn.getJSpinner_SoLuongFood3(), formDoAn.getJSpinner_SoLuongFood4(),
            formDoAn.getJSpinner_SoLuongFood5(), formDoAn.getJSpinner_SoLuongFood6(),
            formDoAn.getJSpinner_SoLuongFood7(), formDoAn.getJSpinner_SoLuongFood8(),
            formDoAn.getJSpinner_SoLuongFood9(), formDoAn.getJSpinner_SoLuongFood10()
        };

        for (int i = 0; i < checkBoxes.length; i++) {
            final int index = i;
            checkBoxes[i].addActionListener(e -> {
                if (checkBoxes[index].isSelected()) {
                    int quantity = (int) spinners[index].getValue();
                    if (quantity == 0) {
                        JOptionPane.showMessageDialog(formDoAn,
                            "Vui lòng chọn số lượng lớn hơn 0!",
                            "Thông báo",
                            JOptionPane.WARNING_MESSAGE);
                        checkBoxes[index].setSelected(false);
                    }
                }
                updateBillDetails();
            });

            spinners[i].addChangeListener(e -> {
                if (checkBoxes[index].isSelected()) {
                    int quantity = (int) spinners[index].getValue();
                    if (quantity == 0) {
                        JOptionPane.showMessageDialog(formDoAn,
                            "Vui lòng chọn số lượng lớn hơn 0!",
                            "Thông báo",
                            JOptionPane.WARNING_MESSAGE);
                        checkBoxes[index].setSelected(false);
                    }
                }
                updateBillDetails();
            });
        }
    }

    private void setupPaymentButtons() {
        formDoAn.getJButton_ThanhToanTrucTiep().addActionListener(e -> saveBill("Trực tiếp"));
        formDoAn.getJButton_ThanhToanTaiKhoan().addActionListener(e -> {
            double total = parseTotalAmount();
            checkAccountBalance(total);
        });
    }

    private double parseTotalAmount() {
        try {
            String amountText = formDoAn.getTxt_SoTienHoaDon().getText().replaceAll("[^0-9,]", "").replace(",", ".");
            return Double.parseDouble(amountText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(formDoAn, "Lỗi định dạng số tiền hóa đơn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return 0.0;
        }
    }

    private void checkAccountBalance(double total) {
        Connection conn = null;
        try {
            conn = JDBCUtil.getConnection();
            if (conn == null) {
                JOptionPane.showMessageDialog(formDoAn, "Không thể kết nối tới database!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "SELECT soDu FROM KhachHang WHERE maKhachHang = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, kh.getMaKhachHang());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("soDu");
                if (balance >= total) {
                    updateBalance(conn, balance - total);
                    saveBill("Tài khoản");
                } else {
                    JOptionPane.showMessageDialog(formDoAn,
                        "Số dư không đủ (" + currencyFormat.format(balance) + "). Vui lòng nạp thêm tiền!",
                        "Thiếu số dư", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(formDoAn, "Không tìm thấy tài khoản!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formDoAn, "Lỗi khi kiểm tra số dư: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } finally {
            JDBCUtil.closeConnection(conn);
        }
    }

    private void updateBalance(Connection conn, double newBalance) throws SQLException {
        String sql = "UPDATE KhachHang SET soDu = ? WHERE maKhachHang = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDouble(1, newBalance);
        stmt.setString(2, kh.getMaKhachHang());
        stmt.executeUpdate();
        stmt.close();
    }

    private String generateMaHoaDon() {
        Connection conn = null;
        try {
            conn = JDBCUtil.getConnection();
            String sql = "SELECT MAX(CAST(SUBSTRING(maHoaDon, 3, 4) AS INT)) AS maxSeq FROM HoaDon WHERE maHoaDon LIKE 'HD%'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            int nextSeq = 1;
            if (rs.next() && rs.getInt("maxSeq") > 0) {
                nextSeq = rs.getInt("maxSeq") + 1;
            }
            rs.close();
            stmt.close();
            return String.format("HD%04d", nextSeq);
        } catch (SQLException ex) {
            ex.printStackTrace();
            return "HD0001";
        } finally {
            JDBCUtil.closeConnection(conn);
        }
    }

    private String getOrCreateMaLichSuSuDung(Connection conn, Date billDate) throws SQLException {
        // Tạo mã sử dụng mới cho mỗi hóa đơn
        String sqlMax = "SELECT MAX(CAST(SUBSTRING(maSuDung, 3, 4) AS INT)) AS maxSeq FROM LichSuSuDung WHERE maSuDung LIKE 'LS%'";
        PreparedStatement stmtMax = conn.prepareStatement(sqlMax);
        ResultSet rsMax = stmtMax.executeQuery();
        int nextSeq = 1;
        if (rsMax.next()) {
            nextSeq = rsMax.getInt("maxSeq") + 1;
        }
        rsMax.close();
        stmtMax.close();

        String maSuDung = String.format("LS%04d", nextSeq);
        String sqlInsert = "INSERT INTO LichSuSuDung (maSuDung, maKhachHang, thoiGianVao) VALUES (?, ?, ?)";
        PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert);
        stmtInsert.setString(1, maSuDung);
        stmtInsert.setString(2, kh.getMaKhachHang());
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
                JOptionPane.showMessageDialog(formDoAn, "Không thể kết nối tới database!", "Lỗi", JOptionPane.ERROR_MESSAGE);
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
            stmtHoaDon.setString(2, kh.getMaKhachHang());
            stmtHoaDon.setString(3, maSuDung);
            stmtHoaDon.setDate(4, new java.sql.Date(billDate.getTime()));
            stmtHoaDon.setTimestamp(5, new java.sql.Timestamp(billDate.getTime()));
            stmtHoaDon.setDouble(6, total);
            stmtHoaDon.setDouble(7, total);
            stmtHoaDon.setString(8, "Đã thanh toán");
            stmtHoaDon.executeUpdate();
            stmtHoaDon.close();

            JCheckBox[] checkBoxes = {
                formDoAn.getJCheckBox_ThemVaoHoaDonFood1(), formDoAn.getJCheckBox_ThemVaoHoaDonFood2(),
                formDoAn.getJCheckBox_ThemVaoHoaDonFood3(), formDoAn.getJCheckBox_ThemVaoHoaDonFood4(),
                formDoAn.getJCheckBox_ThemVaoHoaDonFood5(), formDoAn.getJCheckBox_ThemVaoHoaDonFood6(),
                formDoAn.getJCheckBox_ThemVaoHoaDonFood7(), formDoAn.getJCheckBox_ThemVaoHoaDonFood8(),
                formDoAn.getJCheckBox_ThemVaoHoaDonFood9(), formDoAn.getJCheckBox_ThemVaoHoaDonFood10()
            };

            JSpinner[] spinners = {
                formDoAn.getJSpinner_SoLuongFood1(), formDoAn.getJSpinner_SoLuongFood2(),
                formDoAn.getJSpinner_SoLuongFood3(), formDoAn.getJSpinner_SoLuongFood4(),
                formDoAn.getJSpinner_SoLuongFood5(), formDoAn.getJSpinner_SoLuongFood6(),
                formDoAn.getJSpinner_SoLuongFood7(), formDoAn.getJSpinner_SoLuongFood8(),
                formDoAn.getJSpinner_SoLuongFood9(), formDoAn.getJSpinner_SoLuongFood10()
            };

            JLabel[] priceLabels = {
                formDoAn.getJLabel_Food1_GiaCa(), formDoAn.getJLabel_Food2_GiaCa(),
                formDoAn.getJLabel_Food3_GiaCa(), formDoAn.getJLabel_Food4_GiaCa(),
                formDoAn.getJLabel_Food5_GiaCa(), formDoAn.getJLabel_Food6_GiaCa(),
                formDoAn.getJLabel_Food7_GiaCa(), formDoAn.getJLabel_Food8_GiaCa(),
                formDoAn.getJLabel_Food9_GiaCa(), formDoAn.getJLabel_Food10_GiaCa()
            };

            String sqlHoaDonDoAn = "INSERT INTO HoaDonDoAn (maHDDoAn, maDoAn, soLuong, donGia, thanhTien) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmtHoaDonDoAn = conn.prepareStatement(sqlHoaDonDoAn);

            for (int i = 0; i < checkBoxes.length; i++) {
                if (checkBoxes[i].isSelected()) {
                    int quantity = (int) spinners[i].getValue();
                    String priceText = priceLabels[i].getText().replaceAll("[^0-9,]", "").replace(",", ".");
                    double price = Double.parseDouble(priceText);
                    double itemTotal = price * quantity;
                    String maDoAn = String.format("DA%04d", i + 1);

                    stmtHoaDonDoAn.setString(1, maHoaDon);
                    stmtHoaDonDoAn.setString(2, maDoAn);
                    stmtHoaDonDoAn.setInt(3, quantity);
                    stmtHoaDonDoAn.setDouble(4, price);
                    stmtHoaDonDoAn.setDouble(5, itemTotal);
                    stmtHoaDonDoAn.executeUpdate();
                }
            }
            stmtHoaDonDoAn.close();

            conn.commit();
            JOptionPane.showMessageDialog(formDoAn, "Thanh toán thành công! Mã hóa đơn: " + maHoaDon, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } catch (SQLException ex) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formDoAn, "Lỗi khi lưu hóa đơn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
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
        JCheckBox[] checkBoxes = {
            formDoAn.getJCheckBox_ThemVaoHoaDonFood1(), formDoAn.getJCheckBox_ThemVaoHoaDonFood2(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood3(), formDoAn.getJCheckBox_ThemVaoHoaDonFood4(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood5(), formDoAn.getJCheckBox_ThemVaoHoaDonFood6(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood7(), formDoAn.getJCheckBox_ThemVaoHoaDonFood8(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood9(), formDoAn.getJCheckBox_ThemVaoHoaDonFood10()
        };
        JSpinner[] spinners = {
            formDoAn.getJSpinner_SoLuongFood1(), formDoAn.getJSpinner_SoLuongFood2(),
            formDoAn.getJSpinner_SoLuongFood3(), formDoAn.getJSpinner_SoLuongFood4(),
            formDoAn.getJSpinner_SoLuongFood5(), formDoAn.getJSpinner_SoLuongFood6(),
            formDoAn.getJSpinner_SoLuongFood7(), formDoAn.getJSpinner_SoLuongFood8(),
            formDoAn.getJSpinner_SoLuongFood9(), formDoAn.getJSpinner_SoLuongFood10()
        };

        for (JCheckBox cb : checkBoxes) cb.setSelected(false);
        for (JSpinner sp : spinners) sp.setValue(0);
        formDoAn.getJTextArea1().setText("");
        formDoAn.getTxt_SoTienHoaDon().setText("");
    }

    private void updateBillDetails() {
        // Lấy các thành phần cần thiết
        JCheckBox[] checkBoxes = {
            formDoAn.getJCheckBox_ThemVaoHoaDonFood1(), formDoAn.getJCheckBox_ThemVaoHoaDonFood2(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood3(), formDoAn.getJCheckBox_ThemVaoHoaDonFood4(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood5(), formDoAn.getJCheckBox_ThemVaoHoaDonFood6(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood7(), formDoAn.getJCheckBox_ThemVaoHoaDonFood8(),
            formDoAn.getJCheckBox_ThemVaoHoaDonFood9(), formDoAn.getJCheckBox_ThemVaoHoaDonFood10()
        };

        JSpinner[] spinners = {
            formDoAn.getJSpinner_SoLuongFood1(), formDoAn.getJSpinner_SoLuongFood2(),
            formDoAn.getJSpinner_SoLuongFood3(), formDoAn.getJSpinner_SoLuongFood4(),
            formDoAn.getJSpinner_SoLuongFood5(), formDoAn.getJSpinner_SoLuongFood6(),
            formDoAn.getJSpinner_SoLuongFood7(), formDoAn.getJSpinner_SoLuongFood8(),
            formDoAn.getJSpinner_SoLuongFood9(), formDoAn.getJSpinner_SoLuongFood10()
        };

        JLabel[] priceLabels = {
            formDoAn.getJLabel_Food1_GiaCa(), formDoAn.getJLabel_Food2_GiaCa(),
            formDoAn.getJLabel_Food3_GiaCa(), formDoAn.getJLabel_Food4_GiaCa(),
            formDoAn.getJLabel_Food5_GiaCa(), formDoAn.getJLabel_Food6_GiaCa(),
            formDoAn.getJLabel_Food7_GiaCa(), formDoAn.getJLabel_Food8_GiaCa(),
            formDoAn.getJLabel_Food9_GiaCa(), formDoAn.getJLabel_Food10_GiaCa()
        };

        // Tạo danh sách các món đã chọn
        java.util.List<OrderItem> orderItems = new java.util.ArrayList<>();
        double totalAmount = 0.0;

        for (int i = 0; i < checkBoxes.length; i++) {
            if (checkBoxes[i].isSelected()) {
                int quantity = (int) spinners[i].getValue();
                try {
                    String priceText = priceLabels[i].getText().replaceAll("[^0-9,]", "").replace(",", ".");
                    double price = Double.parseDouble(priceText);
                    double itemTotal = price * quantity;
                    orderItems.add(new OrderItem(foodNames[i], quantity, price, itemTotal));
                    totalAmount += itemTotal;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(formDoAn,
                        "Lỗi định dạng giá cho món " + foodNames[i],
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // Tạo hóa đơn với style mới
        String receipt = generateModernReceipt(orderItems, totalAmount);
        formDoAn.getJTextArea1().setText(receipt);
        formDoAn.getTxt_SoTienHoaDon().setText(currencyFormat.format(totalAmount));
    }

    // Class để lưu thông tin món hàng
    private class OrderItem {
        String name;
        int quantity;
        double price;
        double total;

        OrderItem(String name, int quantity, double price, double total) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
            this.total = total;
        }
    }

    private String generateModernReceipt(java.util.List<OrderItem> items, double totalAmount) {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date now = new Date();
        String currentTime = timeFormat.format(now);
        String currentDate = dateFormat.format(now);

        StringBuilder receipt = new StringBuilder();
        
        // Header
        receipt.append("----------------------------------------\n");
        receipt.append("              NET GAMER                \n");
        receipt.append("           Gaming Center 23T1          \n");
        receipt.append("    97 Man Thiện, TP. Thủ Đức, HCM    \n");
        receipt.append("         Hotline: 0123.456.789        \n");
        receipt.append("----------------------------------------\n");
        receipt.append("             HÓA ĐƠN BÁN             \n");
        receipt.append("----------------------------------------\n");
        
        // Thông tin thời gian
        receipt.append(String.format("Ngày: %s\n", currentDate));
        receipt.append(String.format("Giờ: %s\n", currentTime));
        receipt.append("----------------------------------------\n");

        // Header bảng
        receipt.append("STT | Tên món     | SL | Thành tiền     \n");
        receipt.append("----------------------------------------\n");

        // Chi tiết các món - đảm bảo độ rộng cố định cho mỗi cột
        for (int i = 0; i < items.size(); i++) {
            OrderItem item = items.get(i);
            receipt.append(String.format("%-3d | %-11s | %2d | %,13d đ\n",
                i + 1,
                truncateString(item.name, 11),
                item.quantity,
                (long)item.total));
        }

        // Tổng cộng - căn chỉnh để thẳng với cột thành tiền
        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Tổng cộng:%,32d đ\n", (long)totalAmount));

        // Thông tin ưu đãi
        receipt.append("----------------------------------------\n");
        receipt.append("Ưu đãi:\n");
        receipt.append("- Giảm 10% cho khách hàng VIP\n");
        receipt.append("- Tích điểm đổi quà hấp dẫn\n");
        receipt.append("- Free nước khi chơi trên 2 giờ\n");
        receipt.append("----------------------------------------\n");

        // Footer
        receipt.append("Website: www.netgamer23t1.com.vn\n");
        receipt.append("Zalo/FB: Net Gamer 23T1\n");
        receipt.append("\n");
        receipt.append("        Cảm ơn quý khách đã ghé!      \n");
        receipt.append("        Hẹn gặp lại quý khách!        \n");
        receipt.append("----------------------------------------\n");

        return receipt.toString();
    }

    // Phương thức phụ trợ để cắt chuỗi và thêm khoảng trắng nếu cần
    private String truncateString(String str, int length) {
        if (str == null) return String.format("%-" + length + "s", "");
        if (str.length() <= length) {
            return String.format("%-" + length + "s", str);
        }
        return str.substring(0, length);
    }

    // Phương thức tạo đường kẻ ngang
    private String createLine(char left, char middle, char right, int length) {
        StringBuilder line = new StringBuilder();
        line.append(left);
        for (int i = 0; i < length - 2; i++) {
            line.append(middle);
        }
        line.append(right);
        return line.toString();
    }
}