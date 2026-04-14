package dao.DATAACCESS_KHACHHANG.DAOModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import nhom.CONNECTIONDATA.JDBCUtil;
import nhom.DATAACCESS.Interface.DAOInterface;
import nhom.DATAACCESS.Model.KhachHang;
import nhom.DATAACCESS.Model.LoaiKhachHang;

public class KhachHangDAO implements DAOInterface <KhachHang>{

    public static KhachHangDAO getInstance()
    {
        return new KhachHangDAO();
    }

    @Override
    public int insert(KhachHang t) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insert'");
    }

    @Override
    public int update(KhachHang t) {
        int ketQua = 0;
                try {
                    Connection con = JDBCUtil.getConnection();

                    String sql = "UPDATE KhachHang " +
                                "SET tenKhachHang = ?, sdt = ?, email = ?, matKhau = ?, " +
                                "soGioChoi = ?, soDu = ?, maLoaiKhachHang = ? " +
                                "WHERE maKhachHang = ?";


                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, t.getTenKhachHang());
                    ps.setString(2, t.getSdt());
                    ps.setString(3, t.getEmail());
                    ps.setString(4, t.getMatKhau());
                    ps.setDouble(5, t.getSoGioChoi());
                    ps.setDouble(6, t.getSoDu());
                    ps.setString(7, t.getLoaiKhachHang().getMaLoaiKhachhang());
                    ps.setString(8, t.getMaKhachHang());


                    ketQua = ps.executeUpdate();
                    System.out.println("Bạn đã thực thi: " + sql);
                    System.out.println("Có " + ketQua + " dòng bị thay đổi");

                    JDBCUtil.closeConnection(con);

                } catch (Exception e) {
                    e.printStackTrace();
                }
                return ketQua;
            }

@Override
    public KhachHang selectById(KhachHang t) {
        KhachHang ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM KhachHang WHERE maKhachHang = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, t.getMaKhachHang());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String maKhachHang = rs.getString("maKhachHang");
                String tenKhachHang = rs.getString("tenKhachHang");
                String sdt = rs.getString("sdt");
                String email = rs.getString("email");
                String matKhau = rs.getString("matKhau");
                Double soGioChoi = rs.getDouble("soGioChoi");
                Double soDu = rs.getDouble("soDu");
                String maLoaiKhachHang = rs.getString("maLoaiKhachHang");

                LoaiKhachHang loaiKhachHang = new LoaiKhachHang();
                loaiKhachHang.setMaLoaiKhachhang(maLoaiKhachHang);
                ketQua = new KhachHang(maKhachHang, tenKhachHang, sdt, email, matKhau, soGioChoi, soDu, loaiKhachHang);
            }
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }


    public KhachHang login(String maKhachHang, String matKhau) {
        KhachHang ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();

            String sql = "SELECT * FROM KhachHang WHERE maKhachHang = ? AND matKhau = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maKhachHang);
            ps.setString(2, matKhau);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String tenKhachHang = rs.getString("tenKhachHang") != null ? rs.getString("tenKhachHang") : "";
                String sdt = rs.getString("sdt") != null ? rs.getString("sdt") : "";
                String email = rs.getString("email") != null ? rs.getString("email") : "";
                Double soGioChoi = rs.getObject("soGioChoi") != null ? rs.getDouble("soGioChoi") : 0.0;
                Double soDu = rs.getObject("soDu") != null ? rs.getDouble("soDu") : 0.0;
                String maLoaiKhachHang = rs.getString("maLoaiKhachHang") != null ? rs.getString("maLoaiKhachHang") : "";

                LoaiKhachHang loaiKhachHang = new LoaiKhachHang();
                loaiKhachHang.setMaLoaiKhachhang(maLoaiKhachHang);

                ketQua = new KhachHang(maKhachHang, tenKhachHang, sdt, email, matKhau, soGioChoi, soDu, loaiKhachHang);
            }

            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }
    

    @Override
    public int delete(KhachHang t) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public ArrayList<KhachHang> selectAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectAll'");
    }
    
    public boolean checkKhachHangExist(String maKhachHang, String email) {
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "SELECT COUNT(*) FROM KhachHang WHERE maKhachHang = ? AND email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maKhachHang);
            ps.setString(2, email);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
