import java.time.LocalDate;
import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;
    private String ngayNhap;
    private double donGia;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong,
                String ngayNhap, double donGia, String nhaXuatBan) {
        this(maSach, tieuDe, tacGia, namXuatBan, soLuong);
        this.ngayNhap = ngayNhap;
        setDonGia(donGia);
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) {
        int currentYear = LocalDate.now().getYear();
        if (namXuatBan < 1500 || namXuatBan > currentYear) {
            throw new IllegalArgumentException(
                    "Nam xuat ban khong hop le (" + namXuatBan + "). Phai trong khoang 1500.." + currentYear
            );
        }
        this.namXuatBan = namXuatBan;
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am (" + soLuong + ").");
        }
        this.soLuong = soLuong;
    }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am (" + donGia + ").");
        }
        this.donGia = donGia;
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public void nhapThongTinChung(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine().trim());

        System.out.print("Nhap tieu de: ");
        setTieuDe(sc.nextLine().trim());

        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine().trim());

        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));

        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        setNgayNhap(sc.nextLine().trim());

        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));

        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine().trim()));

        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine().trim());
    }

    public void hienThiThongTin() {
        System.out.println(this);
    }

    public abstract String toDataString();

    @Override
    public String toString() {
        return String.format(
                "Ma: %s | Tieu de: %s | Tac gia: %s | Nam XB: %d | Ngay nhap: %s | Don gia: %.0f | SL: %d | NXB: %s",
                maSach, tieuDe, tacGia, namXuatBan, ngayNhap, donGia, soLuong, nhaXuatBan
        );
    }
}