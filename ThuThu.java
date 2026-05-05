public class ThuThu {
    private String maThuThu;
    private String hoTen;
    private String soDienThoai;
    private String email;
    private TaiKhoan taiKhoan;

    public ThuThu(String maThuThu, String hoTen, String soDienThoai, String email, TaiKhoan taiKhoan) {
        this.maThuThu = maThuThu;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.email = email;
        this.taiKhoan = taiKhoan;
    }

    public String getMaThuThu()    { return maThuThu; }
    public String getHoTen()       { return hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getEmail()       { return email; }
    public TaiKhoan getTaiKhoan()  { return taiKhoan; }

    public void setHoTen(String hoTen)             { this.hoTen = hoTen; }
    public void setSoDienThoai(String sdt)         { this.soDienThoai = sdt; }
    public void setEmail(String email)             { this.email = email; }

    @Override
    public String toString() {
        return String.format("ThuThu{ma='%s', hoTen='%s', sdt='%s', email='%s'}",
                maThuThu, hoTen, soDienThoai, email);
    }
}
