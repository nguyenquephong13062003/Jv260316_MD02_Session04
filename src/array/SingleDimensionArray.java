package array;

import java.util.Scanner;

public class SingleDimensionArray {
    public static void main(String[] args) {
        //1. Khai báo mảng tên sinh viên gồm 3 phần tử
        String[] studentNames = new String[3];
        //2. Khai báo và khởi tạo mảng điểm sinh viên gồm 5 phần tử với giá trị: 1,3,5,7,9
        float[] grades = {1, 3, 5, 7, 9};
        //3. KHởi tạo giá trị cho các phần tử mảng sinh viên (nhập giá trị từ bàn phím)
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < studentNames.length; i++) {
            System.out.printf("Nhập vào tên sinh viên thứ %d: ",i+1);
            studentNames[i] = scanner.nextLine();
        }
        //4. In giá trị các phần tử của mảng tên sinh viên
        System.out.println("Tên các sinh viên là:");
        for (int i = 0; i < studentNames.length; i++) {
            System.out.printf("%s\t", studentNames[i]);
        }

    }
}
