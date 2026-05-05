public class TaiKhoan {
    private String tenDangNhap;
    private String matKhau;
    private String vaiTro; // "Admin" hoặc "ThuThu"
    private boolean dangHoatDong;

    public TaiKhoan(String tenDangNhap, String matKhau, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.vaiTro = vaiTro;
        this.dangHoatDong = true;
    }

    public String getTenDangNhap() { return tenDangNhap; }
    public String getMatKhau()     { return matKhau; }
    public String getVaiTro()      { return vaiTro; }
    public boolean isDangHoatDong(){ return dangHoatDong; }

    public void setDangHoatDong(boolean trangThai) { this.dangHoatDong = trangThai; }

    public boolean laAdmin()   { return "Admin".equalsIgnoreCase(vaiTro); }
    public boolean laThuThu() { return "ThuThu".equalsIgnoreCase(vaiTro); }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", vaiTro, tenDangNhap, dangHoatDong ? "Active" : "Inactive");
    }
}
