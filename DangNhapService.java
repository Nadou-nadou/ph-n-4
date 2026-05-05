import java.util.ArrayList;
import java.util.List;

public class DangNhapService {
    private List<TaiKhoan> danhSachTaiKhoan;
    private TaiKhoan taiKhoanHienTai;

    public DangNhapService() {
        danhSachTaiKhoan = new ArrayList<>();
        taiKhoanHienTai = null;
        khoiTaoDuLieuMau();
    }

    private void khoiTaoDuLieuMau() {
        danhSachTaiKhoan.add(new TaiKhoan("admin", "admin123", "Admin"));
        danhSachTaiKhoan.add(new TaiKhoan("thuthu1", "tt123", "ThuThu"));
        danhSachTaiKhoan.add(new TaiKhoan("thuthu2", "tt456", "ThuThu"));
    }

    public boolean dangNhap(String tenDangNhap, String matKhau) {
        for (TaiKhoan tk : danhSachTaiKhoan) {
            if (tk.getTenDangNhap().equals(tenDangNhap)
                    && tk.getMatKhau().equals(matKhau)
                    && tk.isDangHoatDong()) {
                taiKhoanHienTai = tk;
                System.out.println("✅ Đăng nhập thành công! Xin chào " + tk.getTenDangNhap()
                        + " [" + tk.getVaiTro() + "]");
                return true;
            }
        }
        System.out.println("❌ Tên đăng nhập hoặc mật khẩu không đúng!");
        return false;
    }

    public void dangXuat() {
        if (taiKhoanHienTai != null) {
            System.out.println("👋 Đã đăng xuất tài khoản: " + taiKhoanHienTai.getTenDangNhap());
            taiKhoanHienTai = null;
        } else {
            System.out.println("⚠️ Chưa có tài khoản nào đang đăng nhập.");
        }
    }

    public boolean daDangNhap() {
        return taiKhoanHienTai != null;
    }

    public TaiKhoan getTaiKhoanHienTai() {
        return taiKhoanHienTai;
    }

    /**
     * Kiểm tra quyền. Chỉ Admin mới được thực hiện một số thao tác.
     */
    public boolean kiemTraQuyen(String vaiTroYeuCau) {
        if (!daDangNhap()) {
            System.out.println("⚠️ Bạn chưa đăng nhập!");
            return false;
        }
        if (!taiKhoanHienTai.getVaiTro().equalsIgnoreCase(vaiTroYeuCau)) {
            System.out.println("🚫 Bạn không có quyền thực hiện chức năng này! (Yêu cầu: " + vaiTroYeuCau + ")");
            return false;
        }
        return true;
    }

    /** Phân quyền linh hoạt: Admin hoặc ThuThu */
    public boolean kiemTraQuyenHoac(String vaiTro1, String vaiTro2) {
        if (!daDangNhap()) {
            System.out.println("⚠️ Bạn chưa đăng nhập!");
            return false;
        }
        String vt = taiKhoanHienTai.getVaiTro();
        return vt.equalsIgnoreCase(vaiTro1) || vt.equalsIgnoreCase(vaiTro2);
    }

    public List<TaiKhoan> getDanhSachTaiKhoan() {
        return danhSachTaiKhoan;
    }
}
