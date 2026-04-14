package nhom.bll;

import nhom.dal.NhanVienDal;
import nhom.dal.impl.NhanVienDalImpl;
import java.util.List;

public class NhanVienBll {
    private NhanVienDal nhanVienDal;
    
    public NhanVienBll() {
        this.nhanVienDal = new NhanVienDalImpl();
    }
    
    public boolean checkLogin(String maNhanVien, String matKhau) {
        try {
            if (maNhanVien == null || maNhanVien.trim().isEmpty()) {
                System.err.println("Mã nhân viên không được để trống");
                return false;
            }
            
            if (matKhau == null || matKhau.trim().isEmpty()) {
                System.err.println("Mật khẩu không được để trống");
                return false;
            }
            
            // Thực hiện đăng nhập
            boolean result = nhanVienDal.checkLogin(maNhanVien, matKhau);
            
            if (!result) {
                System.err.println("Đăng nhập thất bại - Mã nhân viên hoặc mật khẩu không đúng");
            }
            
            return result;
            
        } catch (Exception e) {
            System.err.println("Lỗi khi kiểm tra đăng nhập: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public String getTenNhanVien(String maNhanVien) {
        try {
            return nhanVienDal.getTenNhanVien(maNhanVien);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy tên nhân viên: " + e.getMessage());
            return null;
        }
    }
    
    public String getLoaiNhanVien(String maNhanVien) {
        try {
            return nhanVienDal.getLoaiNhanVien(maNhanVien);
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy loại nhân viên: " + e.getMessage());
            return null;
        }
    }

    public List<String> getAllLoaiNhanVien() {
        try {
            return nhanVienDal.getAllLoaiNhanVienNames();
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách loại nhân viên: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    // Thêm phương thức lấy danh sách phòng ban
    public List<String> getAllPhongBan() {
        try {
            return nhanVienDal.getAllPhongBanNames(); // Gọi phương thức từ DAL
        } catch (Exception e) {
            System.err.println("Lỗi khi lấy danh sách phòng ban: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
} 