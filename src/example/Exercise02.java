package example;

import java.util.Scanner;

public class Exercise02 {
    // [Bài tập] Tính Tổng Các Số Chẵn và Tổng Các Số Lẻ Trong Mảng 2 Chiều
    /*
    *
    * Mục tiêu:
    *   Thực hành làm việc với mảng 2 chiều trong Java.
    *   Cải thiện kỹ năng xử lý dữ liệu và tính toán với các điều kiện.
    *
    * Mô tả:
    *   Viết chương trình Java cho phép người dùng nhập một mảng 2 chiều số nguyên và tính tổng các số chẵn và tổng các số lẻ trong mảng.
    *
    * Yêu Cầu:
    *   Khởi Tạo Mảng:
    *       Người dùng nhập kích thước của mảng (số hàng và số cột)
    *       Người dùng nhập từng giá trị cho mảng theo từng hàng
    *   Tính Tổng:
    *       Duyệt qua từng phần tử trong mảng để tính tổng các số chẵn và số lẻ
    *   Đầu Ra:
    *       Hiển thị tổng các số chẵn và tổng các số lẻ
    *
    * */
    public static void main(String[] args) {
        // B1: Khởi tạo mảng
        Scanner scanner = new Scanner(System.in);

        // B1.1: Người dùng nhập kích thước của mảng (số hàng và số cột)
        System.out.print("Nhập số hàng của mảng: ");
        int row = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập số cột của mảng: ");
        int column = Integer.parseInt(scanner.nextLine());

        // B1.2: Người dùng nhập từng giá trị cho mảng theo từng hàng
        System.out.println("Nhập các phần tử của mảng:");
        int[][] arr = new int[row][column];
        for (int i = 0;  i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.printf("Phần tử [%d][%d]: ", i, j);
                arr[i][j] = Integer.parseInt(scanner.nextLine());
            }
        }

        // B2: Tính Tổng
        /* Duyệt qua từng phần tử trong mảng để tính tổng các số chẵn và số lẻ */
        int sumEven = 0, sumOdd = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                if (arr[i][j] % 2 == 0) {
                    sumEven += arr[i][j];
                } else {
                    sumOdd += arr[i][j];
                }
            }
        }

        // B3: Đầu Ra
        /* Hiển thị tổng các số chẵn và tổng các số lẻ */
        System.out.printf("Tổng các số chẵn: %d\n", sumEven);
        System.out.printf("Tổng các số lẻ: %d\n", sumOdd);
    }
}
