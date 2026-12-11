package Tuan10;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySachTuan10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> danhSachThuVien = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n================ QUẢN LÝ THƯ VIỆN - TUẦN 10 ================");
            System.out.println("1. Thêm Sách giáo khoa");
            System.out.println("2. Thêm Sách tham khảo");
            System.out.println("3. Hiển thị tất cả sách trong thư viện");
            System.out.println("4. Tính tổng tiền tất cả sách trong thư viện");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- NHẬP SÁCH GIÁO KHOA ---");
                    System.out.print("Mã sách: ");
                    String maSGK = scanner.nextLine();
                    System.out.print("Ngày nhập (dd/mm/yyyy): ");
                    String ngaySGK = scanner.nextLine();
                    System.out.print("Đơn giá: ");
                    double giaSGK = scanner.nextDouble();
                    System.out.print("Số lượng: ");
                    int slSGK = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nhà xuất bản: ");
                    String nxbSGK = scanner.nextLine();
                    System.out.print("Tình trạng (moi/cu): ");
                    String tinhTrang = scanner.nextLine();

                    danhSachThuVien.add(new SachGiaoKhoa(maSGK, ngaySGK, giaSGK, slSGK, nxbSGK, tinhTrang));
                    System.out.println("-> Đã thêm sách giáo khoa vào thư viện!");
                    break;

                case 2:
                    System.out.println("\n--- NHẬP SÁCH THAM KHẢO ---");
                    System.out.print("Mã sách: ");
                    String maSTK = scanner.nextLine();
                    System.out.print("Ngày nhập (dd/mm/yyyy): ");
                    String ngaySTK = scanner.nextLine();
                    System.out.print("Đơn giá: ");
                    double giaSTK = scanner.nextDouble();
                    System.out.print("Số lượng: ");
                    int slSTK = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nhà xuất bản: ");
                    String nxbSTK = scanner.nextLine();
                    System.out.print("Thuế: ");
                    double thue = scanner.nextDouble();
                    scanner.nextLine();

                    danhSachThuVien.add(new SachThamKhao(maSTK, ngaySTK, giaSTK, slSTK, nxbSTK, thue));System.out.println("-> Đã thêm sách tham khảo vào thư viện!");
                    break;

                case 3:
                    System.out.println("\n================ DANH SÁCH SÁCH TRONG THƯ VIỆN ================");
                    if (danhSachThuVien.isEmpty()) {
                        System.out.println("Thư viện chưa có sách nào.");
                    } else {
                        for (int i = 0; i < danhSachThuVien.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            danhSachThuVien.get(i).hienThiThongTin();
                        }
                    }
                    break;

                case 4:
                    double tongTienThuVien = 0;
                    for (Sach s : danhSachThuVien) {
                        tongTienThuVien += s.tinhThanhTien();
                    }
                    System.out.printf("-> Tổng tiền của tất cả cuốn sách trong thư viện: %.1f%n", tongTienThuVien);
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        scanner.close();
    }
}