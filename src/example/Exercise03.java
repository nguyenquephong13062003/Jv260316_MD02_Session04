package example;

import java.util.Scanner;

public class Exercise03 {
    // [Bài tập] Sắp Xếp Mảng Giảm Dần và Tìm Kiếm Số
    /*
    *
    * Mục tiêu:
    *   Nắm vững cách làm việc với mảng trong Java.
    *   Thực hành thuật toán sắp xếp chọn (Selection Sort) để sắp xếp mảng giảm dần.
    *   Hiểu và áp dụng thuật toán tìm kiếm nhị phân và tìm kiếm tuyến tính.
    *
    * Mô tả:
    *   Viết chương trình Java cho phép người dùng nhập một mảng số nguyên, sau đó:
    *       Sắp xếp mảng theo thứ tự giảm dần bằng thuật toán sắp xếp chọn.
    *       Cho phép người dùng nhập một số để tìm kiếm trong mảng đã sắp xếp.
    *       Sử dụng cả tìm kiếm nhị phân và tìm kiếm tuyến tính để tìm số đó.
    *
    * Yêu Cầu:
    *   Khởi Tạo Mảng:
    *       Người dùng nhập kích thước của mảng
    *       Người dùng nhập từng giá trị cho mảng số nguyên
    *   Sắp Xếp Mảng:
    *       Sử dụng thuật toán sắp xếp chọn để sắp xếp mảng theo thứ tự giảm dần
    *   Tìm Kiếm Số:
    *       Người dùng nhập số cần tìm
    *       Tìm kiếm số bằng cả tìm kiếm nhị phân và tìm kiếm tuyến tính
    *   Đầu Ra:
    *       Hiển thị mảng đã sắp xếp
    *       Hiển thị kết quả tìm kiếm từ cả hai phương pháp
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


        // B2: Sắp Xếp Mảng
        /*
        * Sử dụng thuật toán sắp xếp chọn
        * Sắp xếp mảng theo thứ tự giảm dần
        * */
        for (int i = 0; i < number - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < number; j++) {
                if(arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                int temp = arr[maxIndex];
                arr[maxIndex] = arr[i];
                arr[i] = temp;
            }
        }


        // Đầu ra 1: Hiển thị mảng đã sắp xếp
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        if (number > 0) {
            System.out.print(arr[0]);
            for (int i = 1; i < number; i++) {
                System.out.printf(" %d", arr[i]);
            }
            System.out.println();
        }


        // B3: Tìm Kiếm Số
        /* Tìm kiếm số bằng cả tìm kiếm nhị phân và tìm kiếm tuyến tính */

        // B3.1: Người dùng nhập số cần tìm
        System.out.print("Nhập số cần tìm: ");
        int key = Integer.parseInt(scanner.nextLine());

        // B3.2: Tìm kiếm tuyến tính
        int sequentialSearch = -1;
        for (int i = 0; i < number; i++) {
            if (arr[i] == key) {
                sequentialSearch = i;
                break;
            }
        }

        // B3.3: Tìm kiếm nhị phân
        int binarySearch = -1;
        int left = 0, right = number - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) {
                binarySearch = mid;
                break;
            }
            if (arr[mid] > key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }


        // Đầu ra 2: Hiển thị kết quả tìm kiếm từ cả hai phương pháp

        // Tìm kiếm tuyến tín
        if (sequentialSearch == -1) {
            System.out.printf("Tìm kiếm tuyến tính: Số %d không có trong mảng\n", key);
        } else {
            System.out.printf("Tìm kiếm tuyến tính: Số %d có tại vị trí %d\n", key, sequentialSearch);
        }

        // Tìm kiếm nhị phân
        if (binarySearch == -1) {
            System.out.printf("Tìm kiếm nhị phân: Số %d không có trong mảng\n", key);
        } else {
            System.out.printf("Tìm kiếm nhị phân: Số %d có tại vị trí %d\n", key, binarySearch);
        }
    }
}
