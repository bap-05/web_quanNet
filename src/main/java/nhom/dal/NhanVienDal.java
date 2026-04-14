package nhom.dal;

import model.NhanVien;
import java.util.List;

public interface NhanVienDal {
    // Phương thức kiểm tra đăng nhập
    boolean checkLogin(String maNhanVien, String matKhau);

    // Phương thức lấy thông tin nhân viên
    String getTenNhanVien(String maNhanVien);

    // Phương thức lấy loại nhân viên
    String getLoaiNhanVien(String maNhanVien);
    
    // Phương thức lấy thông tin chi tiết nhân viên
    NhanVien getNhanVienByMa(String maNhanVien);

    // Phương thức cập nhật avatar
    boolean updateAvatar(String maNhanVien, byte[] avatar);

    // Phương thức lấy avatar
    byte[] getAvatar(String maNhanVien);

    // Phương thức cập nhật thông tin nhân viên
    boolean updateNhanVien(NhanVien nhanVien);
    
    // Phương thức cập nhật mật khẩu
    boolean updatePassword(String maNhanVien, String matKhauMoi);

    // Phương thức lấy danh sách tên loại nhân viên
    List<String> getAllLoaiNhanVienNames();

    // Phương thức lấy danh sách tên phòng ban
    List<String> getAllPhongBanNames();
} 