package algorithm;

import java.util.Scanner;

public class BinarySearchDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 6, 8, 10, 16};
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào giá trị cần tìm:");
        int searchValue = Integer.parseInt(scanner.nextLine());
        int left = 0, right = numbers.length - 1;
        int mid;
        do {
            //mid  = (left + right) / 2; left + right = 2^32
            mid = left + (right - left) / 2;
            if (searchValue == numbers[mid]) {
                break;
            }
            if (searchValue > numbers[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        } while (left <= right);
        if (searchValue == numbers[mid]) {
            System.out.printf("Tìm thấy phần tử chỉ số %d có giá trị là %d\n",
                    mid, searchValue);
        } else {
            System.out.println("Không tìm thấy phần tử nào có giá trị bằng " + searchValue);
        }
    }
}