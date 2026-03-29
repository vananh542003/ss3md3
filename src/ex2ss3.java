import java.util.Scanner;

public class ex2ss3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tongHV = 0;
        double tongDiem = 0;
        double max = -1;
        double min = 11;

        while (true) {
            // MENU
            System.out.println("\n***************MENU NHẬP ĐIỂM***************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    while (true) {
                        System.out.print("Nhập điểm (-1 để kết thúc): ");
                        double diem = sc.nextDouble();

                        // Kết thúc nhập
                        if (diem == -1) break;

                        // Kiểm tra hợp lệ
                        if (diem < 0 || diem > 10) {
                            System.out.println("⚠️ Điểm không hợp lệ! Nhập lại.");
                            continue;
                        }

                        // Xếp loại
                        if (diem < 5) {
                            System.out.println("=> Xếp loại: Yếu");
                        } else if (diem < 7) {
                            System.out.println("=> Xếp loại: Trung Bình");
                        } else if (diem < 8) {
                            System.out.println("=> Xếp loại: Khá");
                        } else if (diem < 9) {
                            System.out.println("=> Xếp loại: Giỏi");
                        } else {
                            System.out.println("=> Xếp loại: Xuất sắc");
                        }

                        // Cập nhật thống kê
                        tongHV++;
                        tongDiem += diem;

                        if (diem > max) max = diem;
                        if (diem < min) min = diem;
                    }
                    break;

                case 2:
                    if (tongHV == 0) {
                        System.out.println("❌ Chưa có dữ liệu");
                    } else {
                        double trungBinh = tongDiem / tongHV;

                        System.out.println("\n===== THỐNG KÊ =====");
                        System.out.println("Số học viên: " + tongHV);
                        System.out.println("Điểm trung bình: " + trungBinh);
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 3:
                    System.out.println("👋 Kết thúc chương trình!");
                    System.exit(0);

                default:
                    System.out.println("⚠️ Lựa chọn không hợp lệ!");
            }
        }
    }
}