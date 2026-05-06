package array;

import java.util.Scanner;

public class SingleDimensionDemo {
    /*
     * Khai báo mảng số nguyên 1 chiều gồm n phần tử (n nhập từ bàn phím)
     * ************MENU****************
     * 1. Nhập giá trị các phần tử của mảng
     * 2. Tính tổng các phần tử
     * 3. In ra các phần tử có giá trị lẻ
     * 4. In ra số lượng các phần tử chia hết cho 3
     * 5. Thoát
     * */
    public static void main(String[] args) {
        // Khai báo màng số nguyên 1 chiều gồm n chiều
        System.out.println("Chương trỉnh nhập và thao tác trên mảng 1 chiều");

        // Nhập n từ bàn phím và khai báo mảng
        Scanner scanner = new Scanner(System.in);
        System.out.print("\t Nhập vào số phần tử trong mảng: ");
        int n = Integer.parseInt(scanner.nextLine());
        int[] arr = new int[n];

        // Hiển thị MENU
        while (true) {
            System.out.println("\n==================== MENU =====================\n");
            System.out.println("1. Nhập giá trị các phần tử của mảng");
            System.out.println("2. Tính tổng các phần tử");
            System.out.println("3. In ra các phần tử có giá trị lẻ");
            System.out.println("4. Số lượng các phần tử chia hết cho 3");
            System.out.println("5. Thoát");
            System.out.print("\tLựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("\nNhập giá trị các phần tử:");
                    for (int i = 0; i < n; i++) {
                        System.out.printf("\tArray[%d] = ", i);
                        arr[i] = Integer.parseInt(scanner.nextLine());
                    }
                    break;
                case 2:
                    int sumNumbers = 0;
                    for (int i = 0; i < n; i++) {
                        sumNumbers += arr[i];
                    }
                    System.out.println("\nTổng các phần tử của mảng là: " + sumNumbers);
                    break;
                case 3:
                    System.out.println("\nCác phần tử lẻ trong mảng là:");
                    for (int i = 0; i < n; i++) {
                        if (arr[i] % 2 != 0) {
                            System.out.printf("\t%d", arr[i]);
                        }
                    }
                    System.out.println();
                    break;
                case 4:
                    int cntNumbers = 0;
                    for (int i = 0; i < n; i++) {
                        if (arr[i] % 3 == 0) {
                            cntNumbers++;
                        }
                    }
                    System.out.printf("\nCó %d phần tử chia hết cho 3\n", cntNumbers);
                    break;
                case 5:
                    System.out.println("\nKết thúc chương trình");
                    System.exit(0);
                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng nhập từ 1-5");
                    System.out.println();
            }
        }
    }
}
