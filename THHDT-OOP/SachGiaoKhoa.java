import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tinh trang sach khong duoc de trong.");
        }
        this.tinhTrang = tinhTrang.trim();
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang) || "mới".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toDataString() {
        return String.join("|",
                "SGK",
                safe(getMaSach()),
                safe(getTieuDe()),
                safe(getTacGia()),
                String.valueOf(getNamXuatBan()),
                safe(getNgayNhap()),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                safe(getNhaXuatBan()),
                safe(tinhTrang)
        );
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + String.format(" | Tinh trang: %s | Thanh tien: %.0f", tinhTrang, tinhThanhTien());
    }

    private String safe(String s) {
        return s == null ? "" : s.replace("|", "/");
    }
}