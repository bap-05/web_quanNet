import java.sql.*;
import util.DBConnect;

public class TestLoginQuery {
  public static void main(String[] args) throws Exception {
    String u=args[0], p=args[1];
    String sql="SELECT TOP 1 displayName, role FROM ("
      + "SELECT nv.tenNhanVien AS displayName, CASE WHEN nv.maLoaiNhanVien = 'LNV001' THEN 'ADMIN' ELSE 'STAFF' END AS role, 1 AS priority "
      + "FROM NhanVien nv WHERE nv.sdt = ? AND nv.matKhau = ? "
      + "UNION ALL "
      + "SELECT kh.tenKhachHang AS displayName, 'CUSTOMER' AS role, 2 AS priority "
      + "FROM KhachHang kh WHERE kh.sdt = ? AND kh.matKhau = ?"
      + ") u ORDER BY priority";
    try (Connection c=DBConnect.getConnection(); PreparedStatement st=c.prepareStatement(sql)) {
      st.setString(1,u); st.setString(2,p); st.setString(3,u); st.setString(4,p);
      try(ResultSet rs=st.executeQuery()) {
        if(rs.next()) System.out.println("name="+rs.getString("displayName")+" role="+rs.getString("role"));
        else System.out.println("no_row");
      }
    }
  }
}
