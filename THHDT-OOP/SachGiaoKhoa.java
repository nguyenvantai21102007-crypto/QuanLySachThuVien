import java.time.LocalDate;
import java.util.Scanner;

class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null &&
                (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("mới"))) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" | Ngay nhap: %s | Don gia: %.0f | NXB: %-8s | Tinh trang: %-4s | Thanh tien: %.0f%n",
                getNgayNhap(), getDonGia(), getNhaXuatBan(), tinhTrang, tinhThanhTien());
    }
}

