import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * QuanLyThuThu – quản lý danh sách thủ thư, chấm công và thống kê.
 */
public class QuanLyThuThu {
    private List<ThuThu> danhSachThuThu;
    private List<ChamCong> danhSachChamCong;
    private int soThuThuTiepTheo = 1;
    private int soChamCongTiepTheo = 1;

    public QuanLyThuThu() {
        danhSachThuThu = new ArrayList<>();
        danhSachChamCong = new ArrayList<>();
    }

    // ===================== QUẢN LÝ THỦ THƯ =====================

    public ThuThu themThuThu(String hoTen, String sdt, String email, TaiKhoan taiKhoan) {
        String ma = String.format("TT%03d", soThuThuTiepTheo++);
        ThuThu tt = new ThuThu(ma, hoTen, sdt, email, taiKhoan);
        danhSachThuThu.add(tt);
        System.out.println("✅ Thêm thủ thư thành công: " + tt);
        return tt;
    }

    public boolean xoaThuThu(String maThuThu) {
        ThuThu tt = timThuThu(maThuThu);
        if (tt != null) {
            danhSachThuThu.remove(tt);
            System.out.println("🗑️ Đã xoá thủ thư: " + maThuThu);
            return true;
        }
        System.out.println("❌ Không tìm thấy thủ thư: " + maThuThu);
        return false;
    }

    public ThuThu timThuThu(String maThuThu) {
        return danhSachThuThu.stream()
                .filter(tt -> tt.getMaThuThu().equalsIgnoreCase(maThuThu))
                .findFirst().orElse(null);
    }

    public void hienThiDanhSach() {
        System.out.println("\n📋 DANH SÁCH THỦ THƯ (" + danhSachThuThu.size() + " người):");
        System.out.println("-".repeat(60));
        if (danhSachThuThu.isEmpty()) {
            System.out.println("  (Chưa có thủ thư nào)");
        } else {
            danhSachThuThu.forEach(tt -> System.out.println("  " + tt));
        }
        System.out.println("-".repeat(60));
    }

    // ===================== CHẤM CÔNG =====================

    public ChamCong chamCong(String maThuThu, String trangThai) {
        ThuThu tt = timThuThu(maThuThu);
        if (tt == null) {
            System.out.println("❌ Không tìm thấy thủ thư: " + maThuThu);
            return null;
        }
        String ma = String.format("CC%04d", soChamCongTiepTheo++);
        ChamCong cc = new ChamCong(ma, tt, LocalDate.now(), LocalTime.now(), trangThai);
        danhSachChamCong.add(cc);
        System.out.println("✅ Chấm công: " + cc);
        return cc;
    }

    public void checkOut(String maChamCong) {
        danhSachChamCong.stream()
                .filter(cc -> cc.getMaChamCong().equals(maChamCong))
                .findFirst()
                .ifPresentOrElse(cc -> {
                    cc.setGioRa(LocalTime.now());
                    System.out.println("✅ Check-out: " + cc);
                }, () -> System.out.println("❌ Không tìm thấy bản ghi chấm công: " + maChamCong));
    }

    // ===================== THỐNG KÊ =====================

    public void thongKeChamCongTheoThang(int thang, int nam) {
        List<ChamCong> ds = danhSachChamCong.stream()
                .filter(cc -> cc.getNgay().getMonthValue() == thang && cc.getNgay().getYear() == nam)
                .collect(Collectors.toList());

        System.out.printf("\n📊 THỐNG KÊ CHẤM CÔNG THÁNG %02d/%d:%n", thang, nam);
        System.out.println("-".repeat(60));

        if (ds.isEmpty()) {
            System.out.println("  Không có dữ liệu.");
        } else {
            // Nhóm theo thủ thư
            danhSachThuThu.forEach(tt -> {
                List<ChamCong> dsTheoTT = ds.stream()
                        .filter(cc -> cc.getThuThu().getMaThuThu().equals(tt.getMaThuThu()))
                        .collect(Collectors.toList());
                long soNgayDiLam = dsTheoTT.stream().filter(cc -> "DiLam".equals(cc.getTrangThai())).count();
                long soNgayVang = dsTheoTT.stream().filter(cc -> "VangMat".equals(cc.getTrangThai())).count();
                double tongGio = dsTheoTT.stream().mapToDouble(ChamCong::tinhSoGioLam).sum();
                System.out.printf("  %-20s | Đi làm: %2d | Vắng: %2d | Tổng giờ: %.1fh%n",
                        tt.getHoTen(), soNgayDiLam, soNgayVang, tongGio);
            });
        }
        System.out.println("-".repeat(60));
    }

    public void thongKeTongQuat() {
        System.out.println("\n📈 THỐNG KÊ TỔNG QUÁT:");
        System.out.println("  Tổng số thủ thư  : " + danhSachThuThu.size());
        System.out.println("  Tổng bản ghi CC  : " + danhSachChamCong.size());
        long diLam = danhSachChamCong.stream().filter(cc -> "DiLam".equals(cc.getTrangThai())).count();
        long vang  = danhSachChamCong.stream().filter(cc -> "VangMat".equals(cc.getTrangThai())).count();
        System.out.println("  Tổng ngày đi làm : " + diLam);
        System.out.println("  Tổng ngày vắng   : " + vang);
    }

    // ===================== GETTERS =====================
    public List<ThuThu> getDanhSachThuThu() { return danhSachThuThu; }
    public List<ChamCong> getDanhSachChamCong() { return danhSachChamCong; }
}
