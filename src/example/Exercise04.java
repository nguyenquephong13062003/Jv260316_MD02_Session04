package example;

import java.util.Scanner;

public class Exercise04 {
    // [Bài tập] Sắp xếp mảng cho các số chẵn đứng trước, số lẻ đứng sau (Giữ nguyên thứ tự trong từng nhóm)
    /*
    *
    * Mục tiêu:
    *   Nâng cao kỹ năng xử lý dữ liệu mảng trong Java
    *   Rèn luyện khả năng sắp xếp dữ liệu theo điều kiện cụ thể mà không phá vỡ thứ tự ban đầu của từng nhóm phần tử
    *
    * Mô tả:
    *   Viết chương trình trong Java để sắp xếp một mảng số nguyên sao cho:
    *       Các phần tử chẵn nằm ở đầu mảng, các phần tử lẻ nằm ở cuối mảng
    *       Thứ tự ban đầu của các phần tử trong nhóm chẵn và nhóm lẻ phải được giữ nguyên
    *
    * Yêu cầu:
    *   Người dùng nhập số phần tử của mảng và giá trị của các phần tử
    *   Chương trình thực hiện sắp xếp mảng sao cho các số chẵn đứng trước, các số lẻ đứng sau, giữ nguyên thứ tự trong từng nhóm
    *   Kết quả phải được in ra mảng sau khi sắp xếp
    *   Nếu mảng không hợp lệ (có kích thước bằng 0), chương trình phải hiển thị thông báo lỗi “Mảng không có phần tử”
    *
    * */
    public static void main(String[] args) {
        // B1: Khởi tạo mảng: Người dùng nhập số phần tử của mảng và giá trị của các phần tử
        Scanner scanner = new Scanner(System.in);

        // B1.1: Người dùng nhập kích thước của mảng
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int number = Integer.parseInt(scanner.nextLine());

        // B1.2: Kiểm tra mảng
        /*
        * Nếu mảng không hợp lệ (có kích thước bằng 0), chương trình phải hiển thị thông báo lỗi “Mảng không có phần tử”
        * */
        if (number == 0) {
            System.err.println("Mảng không có phần tử");
            System.exit(1);
        }

        // B1.3: Người dùng nhập từng giá trị cho mảng số nguyên
        System.out.println("Nhập các phần tử của mảng:");
        int[] arr = new int[number];
        for (int i = 0; i < number; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            arr[i] = Integer.parseInt(scanner.nextLine());
        }


        // B2: Sắp Xếp
        /*
        * Sắp xếp mảng sao cho các số chẵn đứng trước, các số lẻ đứng sau
        *   -> Sắp xếp chèn, chọn, nổi bọt (đổi chỗ)
        * Giữ nguyên thứ tự trong từng nhóm
        *   -> Không thể sắp xếp chọn vì nó làm thay đổi thứ tự
        * => Chọn sử dụng sắp xếp nổi bọt
        * */
        boolean swapped;
        for (int i = 0; i < number - 1; i++) {
            swapped = false;
            for (int j = 0; j < number - 1 - i; j++) {
                if (arr[j] % 2 == 1 && arr[j + 1] % 2 == 0) {
                    swapped = true;
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            if (!swapped) {
                break;
            }
        }


        // B3: Đầu Ra
        /*
        * Hiển thị mảng đã sắp xếp
        * */
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        System.out.print(arr[0]);
        for (int i = 1; i < number; i++) {
            System.out.printf(" %d", arr[i]);
        }
        System.out.println();
    }
}
