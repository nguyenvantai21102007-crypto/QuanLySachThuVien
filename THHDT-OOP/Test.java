import java.io.IOException;
import java.util.Scanner;

public class Test {
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();

        int chon = -1;
        do {
            System.out.println("\n QUAN LY THU VIEN (OOP)");
            System.out.println("1. Them Sach Giao Khoa");
            System.out.println("2. Them Sach Tham Khao");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Sua thong tin sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke tong tien & TB don gia STK");
            System.out.println("8. Xuat SGK theo nha xuat ban");
            System.out.println("9. Ghi danh sach ra SACH.TXT");
            System.out.println("10. Doc danh sach tu SACH.TXT");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1: {
                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhap(sc);
                        ql.themSach(sgk);
                        System.out.println("Da them Sach Giao Khoa.");
                        break;
                    }
                    case 2: {
                        SachThamKhao stk = new SachThamKhao();
                        stk.nhap(sc);
                        ql.themSach(stk);
                        System.out.println("Da them Sach Tham Khao.");
                        break;
                    }
                    case 3:
                        ql.hienThiTatCa();
                        break;
                    case 4: {
                        System.out.print("Nhap ma sach can tim: ");
                        Sach s = ql.timKiemSach(sc.nextLine());
                        s.hienThiThongTin();
                        break;
                    }
                    case 5: {
                        System.out.print("Nhap ma sach can sua: ");
                        String ma = sc.nextLine().trim();
                        ql.timKiemSach(ma);

                        System.out.print("Tieu de moi: ");
                        String td = sc.nextLine().trim();
                        System.out.print("Tac gia moi: ");
                        String tg = sc.nextLine().trim();
                        System.out.print("Nam XB moi: ");
                        int nam = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("So luong moi: ");
                        int sl = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia moi: ");
                        double dg = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("NXB moi: ");
                        String nxb = sc.nextLine().trim();

                        ql.suaThongTinSach(ma, td, tg, nam, sl, dg, nxb);
                        System.out.println("Cap nhat thanh cong.");
                        break;
                    }
                    case 6: {
                        System.out.print("Nhap ma sach can xoa: ");
                        ql.xoaSach(sc.nextLine());
                        System.out.println("Da xoa sach.");
                        break;
                    }
                    case 7:
                        System.out.printf("Tong tien SGK: %.0f%n", ql.tongTienSGK());
                        System.out.printf("Tong tien STK: %.0f%n", ql.tongTienSTK());
                        System.out.printf("Tong tien tat ca sach: %.0f%n", ql.tongTienTatCa());
                        System.out.printf("Trung binh don gia STK: %.0f%n", ql.trungBinhDonGiaSTK());
                        break;
                    case 8: {
                        System.out.print("Nhap ten NXB can loc: ");
                        ql.xuatSGKTheoNXB(sc.nextLine().trim());
                        break;
                    }
                    case 9:
                        ql.ghiFile(FILE_NAME);
                        System.out.println("Da ghi du lieu ra " + FILE_NAME);
                        break;
                    case 10:
                        ql.docFile(FILE_NAME);
                        ql.hienThiTatCa();
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi dinh dang so: " + e.getMessage());
            } catch (IllegalArgumentException | BookNotFoundException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi thao tac file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}