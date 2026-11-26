
import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> dsSGK = new ArrayList<>();
        ArrayList<SachThamKhao> dsSTK = new ArrayList<>();

        int chon;

        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach giao khoa");
            System.out.println("4. Xuat danh sach sach tham khao");
            System.out.println("5. Tong thanh tien sach giao khoa");
            System.out.println("6. Tong thanh tien sach tham khao");
            System.out.println("7. Trung binh don gia sach tham khao");
            System.out.println("8. Sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: {
                    System.out.print("Nhap so luong sach giao khoa: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("\nNhap sach giao khoa thu " + (i + 1));

                        SachGiaoKhoa sgk = new SachGiaoKhoa();
                        sgk.nhap(sc);
                        dsSGK.add(sgk);
                    }
                    break;
                }

                case 2: {
                    System.out.print("Nhap so luong sach tham khao: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.println("\nNhap sach tham khao thu " + (i + 1));

                        SachThamKhao stk = new SachThamKhao();
                        stk.nhap(sc);
                        dsSTK.add(stk);
                    }
                    break;
                }

                case 3:
                    System.out.println("\n--- DANH SACH SACH GIAO KHOA ---");

                    for (SachGiaoKhoa s : dsSGK) {
                        s.hienThiThongTin();
                        System.out.println("-------------------------");
                    }
                    break;

                case 4:
                    System.out.println("\n--- DANH SACH SACH THAM KHAO ---");

                    for (SachThamKhao s : dsSTK) {
                        s.hienThiThongTin();
                        System.out.println("-------------------------");
                    }
                    break;

                case 5: {
                    double tong = 0;

                    for (SachGiaoKhoa s : dsSGK) {
                        tong += s.tinhThanhTien();
                    }

                    System.out.println("Tong thanh tien SGK: " + tong);
                    break;
                }

                case 6: {
                    double tong = 0;

                    for (SachThamKhao s : dsSTK) {
                        tong += s.tinhThanhTien();
                    }

                    System.out.println("Tong thanh tien STK: " + tong);
                    break;
                }

                case 7: {
                    if (dsSTK.isEmpty()) {
                        System.out.println("Chua co sach tham khao!");
                    } else {
                        double tong = 0;

                        for (SachThamKhao s : dsSTK) {
                            tong += s.getDonGia();
                        }

                        System.out.println("Trung binh don gia STK: "
                                + tong / dsSTK.size());
                    }
                    break;
                }

                case 8: {
                    boolean timThay = false;

                    System.out.println("\n--- SACH GIAO KHOA NHA XUAT BAN X ---");

                    for (SachGiaoKhoa s : dsSGK) {
                        if (s.getNhaXuatBan().equalsIgnoreCase("X")) {
                            s.hienThiThongTin();
                            System.out.println("-------------------------");
                            timThay = true;
                        }
                    }

                    if (!timThay) {
                        System.out.println("Khong tim thay sach!");
                    }
                    break;
                }

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);

        sc.close();
    }
}
