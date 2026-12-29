import java.io.*;
import java.util.ArrayList;

public class DSSach {
    private final ArrayList<Sach> dsSach = new ArrayList<>();

    // Nạp chồng themSach() theo Tuần 11
    public void themSach(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Doi tuong sach khong duoc null.");
        }
        dsSach.add(s);
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXB, int soLuong,
                        String ngayNhap, double donGia, String nxb, String tinhTrang) {
        dsSach.add(new SachGiaoKhoa(maSach, tieuDe, tacGia, namXB, soLuong, ngayNhap, donGia, nxb, tinhTrang));
    }

    public void themSach(String maSach, String tieuDe, String tacGia, int namXB, int soLuong,
                        String ngayNhap, double donGia, String nxb, double thue) {
        dsSach.add(new SachThamKhao(maSach, tieuDe, tacGia, namXB, soLuong, ngayNhap, donGia, nxb, thue));
    }

    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach tim kiem khong duoc rong.");
        }
        for (Sach s : dsSach) {
            if (maSach.trim().equalsIgnoreCase(s.getMaSach())) {
                return s;
            }
        }
        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    public void suaThongTinSach(String maSach, String tieuDeMoi, String tacGiaMoi, int namXBMoi,
                                int soLuongMoi, double donGiaMoi, String nxbMoi) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        s.setTieuDe(tieuDeMoi);
        s.setTacGia(tacGiaMoi);
        s.setNamXuatBan(namXBMoi);
        s.setSoLuong(soLuongMoi);
        s.setDonGia(donGiaMoi);
        s.setNhaXuatBan(nxbMoi);
    }

    public void xoaSach(String maSach) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        dsSach.remove(s);
    }

    public void hienThiTatCa() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        for (Sach s : dsSach) {
            s.hienThiThongTin();
        }
    }

    public double tongTienSGK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienSTK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double trungBinhDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && nxb.equalsIgnoreCase(s.getNhaXuatBan())) {
                s.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB: " + nxb);
        }
    }

    public void ghiFile(String fileName) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Sach s : dsSach) {
                bw.write(s.toDataString());
                bw.newLine();
            }
        }
    }

    public void docFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            throw new FileNotFoundException("Khong tim thay file: " + fileName);
        }

        ArrayList<Sach> dsTam = new ArrayList<>();
        int dong = 0;
        int loi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) continue;

                String[] p = line.split("\\|", -1);
                if (p.length != 10) {
                    System.out.println("Bo qua dong " + dong + " (sai so cot): " + line);
                    loi++;
                    continue;
                }

                try {
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String tieuDe = p[2].trim();
                    String tacGia = p[3].trim();
                    int namXB = Integer.parseInt(p[4].trim());
                    String ngayNhap = p[5].trim();
                    double donGia = Double.parseDouble(p[6].trim());
                    int soLuong = Integer.parseInt(p[7].trim());
                    String nxb = p[8].trim();
                    String thuocTinhRieng = p[9].trim();

                    if ("SGK".equalsIgnoreCase(loai)) {
                        dsTam.add(new SachGiaoKhoa(ma, tieuDe, tacGia, namXB, soLuong, ngayNhap, donGia, nxb, thuocTinhRieng));
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(thuocTinhRieng);
                        dsTam.add(new SachThamKhao(ma, tieuDe, tacGia, namXB, soLuong, ngayNhap, donGia, nxb, thue));
                    } else {
                        System.out.println("Bo qua dong " + dong + " (loai khong hop le): " + loai);
                        loi++;
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Bo qua dong " + dong + " (du lieu loi): " + ex.getMessage());
                    loi++;
                }
            }
        }

        dsSach.clear();
        dsSach.addAll(dsTam);
        System.out.printf("Doc xong %d dong hop le, bo qua %d dong loi.%n", dsSach.size(), loi);
    }
}