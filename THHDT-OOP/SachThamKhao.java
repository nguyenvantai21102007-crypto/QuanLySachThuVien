
import java.util.Scanner;

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                        String ngayNhap, double donGia, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, ngayNhap, donGia, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);
        System.out.print("Nhap tien thue: ");
        setThue(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" | Ngay nhap: %s | Don gia: %.0f | NXB: %-8s | Thue: %.0f | Thanh tien: %.0f%n",
                getNgayNhap(), getDonGia(), getNhaXuatBan(), thue, tinhThanhTien());
    }
}
