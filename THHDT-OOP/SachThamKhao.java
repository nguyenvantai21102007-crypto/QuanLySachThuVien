import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am (" + thue + ").");
        }
        this.thue = thue;
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
        System.out.print("Nhap tien thue: ");
        setThue(Double.parseDouble(sc.nextLine().trim()));
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toDataString() {
        return String.join("|",
                "STK",
                safe(getMaSach()),
                safe(getTieuDe()),
                safe(getTacGia()),
                String.valueOf(getNamXuatBan()),
                safe(getNgayNhap()),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                safe(getNhaXuatBan()),
                String.valueOf(thue)
        );
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + String.format(" | Thue: %.0f | Thanh tien: %.0f", thue, tinhThanhTien());
    }

    private String safe(String s) {
        return s == null ? "" : s.replace("|", "/");
    }
}