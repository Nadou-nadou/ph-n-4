import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ChamCong {
    private String maChamCong;
    private ThuThu thuThu;
    private LocalDate ngay;
    private LocalTime gioVao;
    private LocalTime gioRa;
    private String trangThai; // "DiLam", "VangMat", "NghiPhep"

    private static final DateTimeFormatter FMT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FMT_TIME = DateTimeFormatter.ofPattern("HH:mm");

    public ChamCong(String maChamCong, ThuThu thuThu, LocalDate ngay, LocalTime gioVao, String trangThai) {
        this.maChamCong = maChamCong;
        this.thuThu = thuThu;
        this.ngay = ngay;
        this.gioVao = gioVao;
        this.trangThai = trangThai;
    }

    // --- Getters ---
    public String getMaChamCong()  { return maChamCong; }
    public ThuThu getThuThu()      { return thuThu; }
    public LocalDate getNgay()     { return ngay; }
    public LocalTime getGioVao()   { return gioVao; }
    public LocalTime getGioRa()    { return gioRa; }
    public String getTrangThai()   { return trangThai; }

    // --- Setters ---
    public void setGioRa(LocalTime gioRa)         { this.gioRa = gioRa; }
    public void setTrangThai(String trangThai)    { this.trangThai = trangThai; }

    /** Tính số giờ làm việc trong ngày */
    public double tinhSoGioLam() {
        if (gioVao == null || gioRa == null) return 0;
        long phut = java.time.Duration.between(gioVao, gioRa).toMinutes();
        return phut / 60.0;
    }

    @Override
    public String toString() {
        String ra = (gioRa != null) ? gioRa.format(FMT_TIME) : "--:--";
        return String.format("ChamCong[%s | %s | %s | Vào:%s Ra:%s | %.1fh | %s]",
                maChamCong,
                thuThu.getHoTen(),
                ngay.format(FMT_DATE),
                gioVao.format(FMT_TIME),
                ra,
                tinhSoGioLam(),
                trangThai);
    }
}
