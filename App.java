import java.util.Scanner;

/**
 * App – điểm khởi chạy chính của chương trình.
 * Chứa menu chính và điều hướng theo vai trò.
 */
public class App {
    private static DangNhapService dangNhapService = new DangNhapService();
    private static QuanLyThuThu quanLyThuThu = new QuanLyThuThu();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   HỆ THỐNG QUẢN LÝ THƯ VIỆN             ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // Thêm dữ liệu mẫu thủ thư
        khoiTaoDuLieuMau();

        boolean tiepTuc = true;
        while (tiepTuc) {
            if (!dangNhapService.daDangNhap()) {
                tiepTuc = menuDangNhap();
            } else {
                TaiKhoan tk = dangNhapService.getTaiKhoanHienTai();
                if (tk.laAdmin()) {
                    tiepTuc = menuAdmin();
                } else {
                    tiepTuc = menuThuThu();
                }
            }
        }

        System.out.println("\n👋 Hẹn gặp lại! Tạm biệt.");
        scanner.close();
    }

    // ===================== MENU ĐĂNG NHẬP =====================
    private static boolean menuDangNhap() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         ĐĂNG NHẬP            │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│ 1. Đăng nhập                 │");
        System.out.println("│ 0. Thoát                     │");
        System.out.println("└─────────────────────────────┘");
        System.out.print("Chọn: ");
        String chon = scanner.nextLine().trim();

        switch (chon) {
            case "1":
                System.out.print("Tên đăng nhập: ");
                String ten = scanner.nextLine().trim();
                System.out.print("Mật khẩu    : ");
                String mk = scanner.nextLine().trim();
                dangNhapService.dangNhap(ten, mk);
                return true;
            case "0":
                return false;
            default:
                System.out.println("⚠️ Lựa chọn không hợp lệ.");
                return true;
        }
    }

    // ===================== MENU ADMIN =====================
    private static boolean menuAdmin() {
        TaiKhoan tk = dangNhapService.getTaiKhoanHienTai();
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.printf( "│ ADMIN: %-30s│%n", tk.getTenDangNhap());
        System.out.println("├──────────────────────────────────────┤");
        System.out.println("│ 1. Xem danh sách thủ thư             │");
        System.out.println("│ 2. Thêm thủ thư                      │");
        System.out.println("│ 3. Xoá thủ thư                       │");
        System.out.println("│ 4. Thống kê chấm công theo tháng     │");
        System.out.println("│ 5. Thống kê tổng quát                │");
        System.out.println("│ 6. Đăng xuất                         │");
        System.out.println("│ 0. Thoát                             │");
        System.out.println("└──────────────────────────────────────┘");
        System.out.print("Chọn: ");
        String chon = scanner.nextLine().trim();

        switch (chon) {
            case "1":
                quanLyThuThu.hienThiDanhSach();
                break;
            case "2":
                themThuThu();
                break;
            case "3":
                xoaThuThu();
                break;
            case "4":
                thongKeChamCong();
                break;
            case "5":
                quanLyThuThu.thongKeTongQuat();
                break;
            case "6":
                dangNhapService.dangXuat();
                break;
            case "0":
                return false;
            default:
                System.out.println("⚠️ Lựa chọn không hợp lệ.");
        }
        return true;
    }

    // ===================== MENU THỦ THƯ =====================
    private static boolean menuThuThu() {
        TaiKhoan tk = dangNhapService.getTaiKhoanHienTai();
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.printf( "│ THỦ THƯ: %-28s│%n", tk.getTenDangNhap());
        System.out.println("├──────────────────────────────────────┤");
        System.out.println("│ 1. Chấm công (Check-in)              │");
        System.out.println("│ 2. Check-out                         │");
        System.out.println("│ 3. Xem thống kê của tôi              │");
        System.out.println("│ 4. Đăng xuất                         │");
        System.out.println("│ 0. Thoát                             │");
        System.out.println("└──────────────────────────────────────┘");
        System.out.print("Chọn: ");
        String chon = scanner.nextLine().trim();

        switch (chon) {
            case "1":
                chamCong();
                break;
            case "2":
                checkOut();
                break;
            case "3":
                quanLyThuThu.thongKeTongQuat();
                break;
            case "4":
                dangNhapService.dangXuat();
                break;
            case "0":
                return false;
            default:
                System.out.println("⚠️ Lựa chọn không hợp lệ.");
        }
        return true;
    }

    // ===================== CÁC CHỨC NĂNG PHỤ =====================

    private static void themThuThu() {
        System.out.println("\n➕ THÊM THỦ THƯ MỚI");
        System.out.print("Họ tên       : ");
        String hoTen = scanner.nextLine().trim();
        System.out.print("Số điện thoại: ");
        String sdt = scanner.nextLine().trim();
        System.out.print("Email        : ");
        String email = scanner.nextLine().trim();
        System.out.print("Tên đăng nhập: ");
        String tenDN = scanner.nextLine().trim();
        System.out.print("Mật khẩu     : ");
        String mk = scanner.nextLine().trim();

        TaiKhoan tkMoi = new TaiKhoan(tenDN, mk, "ThuThu");
        dangNhapService.getDanhSachTaiKhoan().add(tkMoi);
        quanLyThuThu.themThuThu(hoTen, sdt, email, tkMoi);
    }

    private static void xoaThuThu() {
        System.out.print("Nhập mã thủ thư cần xoá: ");
        String ma = scanner.nextLine().trim();
        quanLyThuThu.xoaThuThu(ma);
    }

    private static void chamCong() {
        System.out.print("Nhập mã thủ thư: ");
        String ma = scanner.nextLine().trim();
        System.out.print("Trạng thái (DiLam / NghiPhep / VangMat): ");
        String tt = scanner.nextLine().trim();
        quanLyThuThu.chamCong(ma, tt);
    }

    private static void checkOut() {
        System.out.print("Nhập mã chấm công (CC...): ");
        String ma = scanner.nextLine().trim();
        quanLyThuThu.checkOut(ma);
    }

    private static void thongKeChamCong() {
        System.out.print("Nhập tháng (1-12): ");
        int thang = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Nhập năm (vd: 2025): ");
        int nam = Integer.parseInt(scanner.nextLine().trim());
        quanLyThuThu.thongKeChamCongTheoThang(thang, nam);
    }

    private static void khoiTaoDuLieuMau() {
        // Lấy tài khoản mẫu để gắn vào thủ thư
        TaiKhoan tk1 = dangNhapService.getDanhSachTaiKhoan().get(1); // thuthu1
        TaiKhoan tk2 = dangNhapService.getDanhSachTaiKhoan().get(2); // thuthu2
        quanLyThuThu.themThuThu("Nguyễn Thị Lan", "0901234567", "lan@library.vn", tk1);
        quanLyThuThu.themThuThu("Trần Văn Hùng", "0912345678", "hung@library.vn", tk2);
    }
}
