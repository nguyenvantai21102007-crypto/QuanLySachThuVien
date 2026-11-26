
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);

        System.out.print("Nhap thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThiThongTin() {
        hienThiThongTinChung();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
