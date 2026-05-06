package array;

import java.util.Scanner;

public class TwoDimensionsArray {
    public static void main(String[] args) {
        /*
          Khai báo mảng 2 chiều số nguyên gồm row dòng và col cột
        * ***************MENU************
        1. Nhập giá trị các phần tử
        2. Hiển thị giá trị các phần tử theo ma trận
        3. Tính tổng các phần tử nằm trên đường biên
        4. Thoát
        * */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số dòng của mảng 2 chiều:");
        int row = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào số cột của mảng 2 chiều:");
        int col = Integer.parseInt(scanner.nextLine());
        int[][] numbers = new int[row][col];
        do {
            System.out.println("**********MENU***********");
            System.out.println("1. Nhập vào giá trị các phần tử");
            System.out.println("2. In giá trị các phần tử theo ma trận");
            System.out.println("3. Tính tổng các phần tử nằm trên đường biên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    for (int i = 0; i < row; i++) {
                        for (int j = 0; j < col; j++) {
                            System.out.printf("numbers[%d][%d] =", i, j);
                            numbers[i][j] = Integer.parseInt(scanner.nextLine());
                        }
                    }
                    break;
                case 2:
                    System.out.println("Giá trị các phần tử trong mảng là:");
                    for (int i = 0; i < row; i++) {
                        for (int j = 0; j < col; j++) {
                            System.out.printf("%5d", numbers[i][j]);
                        }
                        System.out.println();
                    }
                    System.out.println();
                    break;
                case 3:
                    int sumNumbers = 0;
                    for (int i = 0; i < row; i++) {
                        for (int j = 0; j < col; j++) {
                            if (i == 0 || i == row - 1 || j == 0 || j == col - 1) {
                                sumNumbers += numbers[i][j];
                            }
                        }
                    }
                    System.out.println("Tổng giá trị các phần tử nằm trên đường biên là: " + sumNumbers);
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-4");
            }
        } while (true);
    }
}
