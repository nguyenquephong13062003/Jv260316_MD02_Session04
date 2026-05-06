package example;

import java.util.Scanner;

public class Exercise01 {
    // [Bài tập] Sắp xếp mảng giảm dần
    /*
    *
    * Mục tiêu:
    *   Nắm vững thuật toán sắp xếp nổi bọt (Bubble Sort).
    *   Thực hành sắp xếp mảng theo thứ tự giảm dần.
    *   Cải thiện khả năng lập trình và kỹ năng giải quyết vấn đề.
    *
    * Mô tả:
    *   Viết chương trình Java để sắp xếp một mảng số nguyên theo thứ tự giảm dần bằng thuật toán sắp xếp nổi bọt.
    *
    * Yêu Cầu:
    *   Khởi Tạo Mảng:
    *       Người dùng nhập kích thước của mảng
    *       Người dùng nhập từng giá trị cho mảng số nguyên
    *   Sắp Xếp:
    *       Sử dụng thuật toán sắp xếp nổi bọt để sắp xếp mảng theo thứ tự giảm dần
    *   Đầu Ra:
    *       Hiển thị mảng đã sắp xếp
    *
    * */
    public static void main(String[] args) {
        // B1: Khởi tạo mảng
        Scanner scanner = new Scanner(System.in);

        // B1.1: Người dùng nhập kích thước của mảng
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int number = Integer.parseInt(scanner.nextLine());

        // B1.2: Người dùng nhập từng giá trị cho mảng số nguyên
        System.out.println("Nhập các phần tử của mảng:");
        int[] arr = new int[number];
        for (int i = 0; i < number; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            arr[i] = Integer.parseInt(scanner.nextLine());
        }


        // B2: Sắp Xếp
        /*
        * Sử dụng thuật toán sắp xếp nổi bọt
        * Sắp xếp mảng theo thứ tự giảm dần
        * */
        boolean swapped;
        for (int i = 0; i < number - 1; i++) {
            swapped = false;
            for (int j = 0; j < number - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }


        // B3: Đầu Ra
        /* Hiển thị mảng đã sắp xếp */
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        if (number > 0) {
            System.out.print(arr[0]);
            for (int i = 1; i < number; i++) {
                System.out.printf(" %d", arr[i]);
            }
            System.out.println();
        }
    }
}
