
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

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int currentYear = LocalDate.now().getYear();
        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("Nam xuat ban khong hop le (" + namXuatBan + "). Phai nam trong khoang 1.." + currentYear);
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("So luong khong hop le (" + soLuong + "). So luong phai >= 0.");
        }
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia khong hop le (" + donGia + "). Don gia phai >= 0.");
        }
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhapThongTinChung(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());

        System.out.print("Nhap tieu de: ");
        setTieuDe(sc.nextLine());

        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine());

        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine()));

        System.out.print("Nhap ngay nhap: ");
        setNgayNhap(sc.nextLine());

        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine()));

        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine()));

        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    public void hienThiThongTinChung() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam XB: " + namXuatBan);
        System.out.println("Ngay nhap: " + ngayNhap);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }

    public void hienThiThongTin() {
        System.out.printf("Ma sach: %-8s | Tieu de: %-26s | Tac gia: %-18s | Nam XB: %-5d | So luong: %d%n",
                maSach, tieuDe, tacGia, namXuatBan, soLuong);
    }
}