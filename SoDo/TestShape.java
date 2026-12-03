package SoDo;

import java.util.ArrayList;
import java.util.Scanner;

public class TestShape {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Shape> danhSachHinh = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n================ QUẢN LÝ HÌNH HỌC (ABSTRACT & INHERITANCE) ================");
            System.out.println("1. Thêm hình chữ nhật (Rectangle)");
            System.out.println("2. Thêm hình tam giác (Triangle)");
            System.out.println("3. Hiển thị danh sách hình và diện tích");
            System.out.println("4. Thoát chương trình");
            System.out.print("Nhập lựa chọn (1-4): ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập màu sắc: ");
                    String colorRect = scanner.nextLine();
                    System.out.print("Nhập chiều dài (int): ");
                    int length = scanner.nextInt();
                    System.out.print("Nhập chiều rộng (int): ");
                    int width = scanner.nextInt();
                    scanner.nextLine();

                    danhSachHinh.add(new Rectangle(colorRect, length, width));
                    System.out.println("-> Đã thêm Rectangle!");
                    break;

                case 2:
                    System.out.print("Nhập màu sắc: ");
                    String colorTri = scanner.nextLine();
                    System.out.print("Nhập cạnh đáy (int): ");
                    int base = scanner.nextInt();
                    System.out.print("Nhập chiều cao (int): ");
                    int height = scanner.nextInt();
                    scanner.nextLine();

                    danhSachHinh.add(new Triangle(colorTri, base, height));
                    System.out.println("-> Đã thêm Triangle!");
                    break;

                case 3:
                    System.out.println("\n================ DANH SÁCH CÁC HÌNH ================");
                    if (danhSachHinh.isEmpty()) {
                        System.out.println("Chưa có hình nào trong danh sách!");
                    } else {
                        for (int i = 0; i < danhSachHinh.size(); i++) {
                            Shape s = danhSachHinh.get(i);
                            System.out.printf("%d. %s | Area = %.2f%n", (i + 1), s.toString(), s.getArea());
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 4);

        scanner.close();
    }
}