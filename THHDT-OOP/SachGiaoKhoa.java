
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public void nhap(Scanner sc) {
        nhapThongTinChung(sc);

        System.out.print("Nhap tinh trang (Moi/Cu): ");
        tinhTrang = sc.nextLine();
    }

    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5;
        }
    }

    @Override
    public void hienThiThongTin() {
        hienThiThongTinChung();
        System.out.println("Tinh trang: " + tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}

