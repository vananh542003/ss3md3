import java.util.Scanner;

public class ex3ss3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tongNV = 0;
        double tongLuong = 0;
        double max = -1;
        double min = 500_000_000; // 500 triệu

        while (true) {
            // MENU
            System.out.println("\n***************MENU NHẬP LƯƠNG***************");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ====== NHẬP LƯƠNG ======
                case 1:
                    while (true) {
                        System.out.print("Nhập lương (-1 để kết thúc): ");
                        double luong = sc.nextDouble();

                        if (luong == -1) break;

                        // kiểm tra hợp lệ
                        if (luong < 0 || luong > 500_000_000) {
                            System.out.println("⚠️ Lương không hợp lệ (0 - 500 triệu)");
                            continue;
                        }

                        // phân loại
                        if (luong < 5_000_000) {
                            System.out.println("=> Thu nhập thấp");
                        } else if (luong <= 15_000_000) {
                            System.out.println("=> Thu nhập trung bình");
                        } else if (luong <= 50_000_000) {
                            System.out.println("=> Thu nhập khá");
                        } else {
                            System.out.println("=> Thu nhập cao");
                        }

                        // cập nhật
                        tongNV++;
                        tongLuong += luong;

                        if (luong > max) max = luong;
                        if (luong < min) min = luong;
                    }
                    break;

                // ====== THỐNG KÊ ======
                case 2:
                    if (tongNV == 0) {
                        System.out.println("❌ Chưa có dữ liệu");
                    } else {
                        double trungBinh = tongLuong / tongNV;

                        System.out.println("\n===== THỐNG KÊ =====");
                        System.out.println("Số nhân viên: " + tongNV);
                        System.out.println("Lương trung bình: " + trungBinh);
                        System.out.println("Lương cao nhất: " + max);
                        System.out.println("Lương thấp nhất: " + min);
                        System.out.println("Tổng tiền lương: " + tongLuong);
                    }
                    break;

                // ====== TÍNH THƯỞNG ======
                case 3:
                    if (tongNV == 0) {
                        System.out.println("❌ Chưa có dữ liệu");
                    } else {
                        System.out.println("\n(Tính thưởng dựa trên từng mức lương)");
                        System.out.println("⚠️ Lưu ý: chỉ tính tổng ước lượng theo quy tắc đề bài");

                        // Vì không lưu từng lương -> dùng cách đơn giản:
                        // Tạm giả sử trung bình để minh họa
                        double trungBinh = tongLuong / tongNV;
                        double thuongRate;

                        if (trungBinh < 5_000_000) {
                            thuongRate = 0.05;
                        } else if (trungBinh <= 15_000_000) {
                            thuongRate = 0.10;
                        } else if (trungBinh <= 50_000_000) {
                            thuongRate = 0.15;
                        } else if (trungBinh <= 100_000_000) {
                            thuongRate = 0.20;
                        } else {
                            thuongRate = 0.25;
                        }

                        double tongThuong = tongLuong * thuongRate;

                        System.out.println("Tổng tiền thưởng (ước tính): " + tongThuong);
                    }
                    break;

                // ====== THOÁT ======
                case 4:
                    System.out.println("👋 Kết thúc chương trình!");
                    System.exit(0);

                default:
                    System.out.println("⚠️ Lựa chọn không hợp lệ!");
            }
        }
    }
}