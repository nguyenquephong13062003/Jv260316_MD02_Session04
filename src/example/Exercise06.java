package example;

import java.util.Scanner;

public class Exercise06 {
    // [Bài tập] Quản lý lương nhân viên
    /*
    *
    * Mục tiêu:
    *   Thực hành sử dụng mảng 1 chiều (double[]) trong Java
    *   Làm quen với menu thao tác và các chức năng liên tục trong chương trình
    *   Thực hành thuật toán sắp xếp (Bubble Sort / Selection Sort) và tìm kiếm (Linear Search / Binary Search)
    *   Thực hành thống kê dữ liệu số thực tế: tổng, trung bình, giá trị lớn nhất/nhỏ nhất, đếm số nhân viên theo điều kiện
    *
    * Mô tả:
    *   Chương trình giúp quản lý lương nhân viên theo mảng 1 chiều
    *       Người dùng có thể nhập dữ liệu, hiển thị, sắp xếp, tìm kiếm và thống kê lương
    *       Menu được hiển thị liên tục để người dùng thao tác nhiều lần mà không cần
    *   khởi động lại chương trình.
    *
    * Yêu cầu:
    *   Nhập dữ liệu:
    *       Nhập số lượng nhân viên (n)
    *       Nhập lương từng nhân viên (double[] salaries)
    *   Hiển thị menu thao tác:
    *       Menu chính hiển thị liên tục cho đến khi người dùng chọn Thoát
    *
    * Các chức năng chi tiết:
    *   Xem danh sách lương:
    *       Hiển thị lương từng nhân viên theo thứ tự hiện tại
    *   Sắp xếp lương
    *       Lựa chọn tăng dần hoặc giảm dần
    *       Hiển thị mảng đã sắp xếp
    *   Tìm kiếm lương cụ thể
    *       Nhập giá trị lương cần tìm
    *       Sử dụng: Linear Search (tuyến tính)
    *       Hiển thị vị trí tìm thấy hoặc thông báo không tìm thấy
    *   Thống kê lương
    *       Tính tổng lương
    *       Tính lương trung bình
    *       Xác định lương cao nhất và thấp nhất
    *       Đếm số nhân viên có lương trên trung bình
    *   Thoát
    *       Kết thúc chương trình
    *
    * */
    public static void main(String[] args) {
        // B1: Nhập dữ liệu
        Scanner scanner = new Scanner(System.in);

        // B1.1: Nhập số lượng nhân viên (n)
        int n;
        do {
            System.out.print("Nhập số lượng nhân viên: ");
            n = Integer.parseInt(scanner.nextLine());
            if (n > 0) {
                break;
            }
            System.err.println("Hãy nhập một số nguyên dương");
        } while (true);

        // B1.2: Nhập điểm số của từng sinh viên (mảng float[] hoặc double[])
        double[] salaries = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập lương nhân viên %d: ", i + 1);
            salaries[i] = Double.parseDouble(scanner.nextLine());
        }
        byte order = 0;
        boolean sorted = false;


        // B.2: Menu quản lý lương nhân viên
        while (true) {
            /*
             * Các chức năng:
             *   Xem danh sách lương
             *   Sắp xếp lương
             *   Tìm kiếm lương
             *   Thống kê lương
             *   Thoát
             * */
            System.out.println("\n--- QUẢN LÝ LƯƠNG NHÂN VIÊN ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương");
            System.out.println("4. Thống kê lương");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            byte choice = Byte.parseByte(scanner.nextLine());

            switch (choice) {
                case 1:
                    // In ra toàn bộ điểm số theo thứ tự đã nhập hoặc đã sắp xếp (tùy trạng thái mảng)
                    System.out.println("Danh sách lương nhân viên:");
                    for (int i = 0; i < n; i ++ ) {
                        System.out.printf("Nhân viên %d: %.1f\n", i + 1, salaries[i]);
                    }
                    break;
                case 2:
                    // Sắp xếp lương
                    /*
                    * Lựa chọn tăng dần hoặc giảm dần
                    * Hiển thị mảng đã sắp xếp
                    * */
                    System.out.println("Chọn cách sắp xếp:");
                    System.out.println("1. Tăng dần");
                    System.out.println("2. Giảm dần");
                    do {
                        order = Byte.parseByte(scanner.nextLine());
                        if (order == 1 || order == 2) {
                            break;
                        }
                        System.err.println("Hãy nhập 1 hoặc 2.");
                        System.out.println();
                    } while (true);

                    // Bubble Sort
                    boolean swapped;
                    if (order == 1) {
                        for (int i = 0; i < n - 1; i++) {
                            swapped = false;
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (salaries[j] > salaries[j + 1]) {
                                    swapped = true;
                                    double temp = salaries[j];
                                    salaries[j] = salaries[j + 1];
                                    salaries[j + 1] = temp;
                                }
                            }
                            if (!swapped) {
                                break;
                            }
                        }
                    } else {
                        for (int i = 0; i < n - 1; i++) {
                            swapped = false;
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (salaries[j] < salaries[j + 1]) {
                                    swapped = true;
                                    double temp = salaries[j];
                                    salaries[j] = salaries[j + 1];
                                    salaries[j + 1] = temp;
                                }
                            }
                            if (!swapped) {
                                break;
                            }
                        }
                    }

                    // Hiển thị mảng đã sắp xếp
                    if (order == 1) {
                        System.out.println("Đã sắp xếp lương tăng dần.");
                    } else {
                        System.out.println("Đã sắp xếp lương giảm dần.");
                    }
                    sorted = true;
                    break;
                case 3:
                    // B1: Nhập giá trị lương cần tìm
                    System.out.print("Nhập lương cần tìm: ");
                    double key = Double.parseDouble(scanner.nextLine());

                    // B2: Tìm kiếm tuyến tính (Linear Search): tìm tuần tự từ đầu đến cuối
                    int sequentialSearch = -1;
                    for (int i = 0; i < n; i++) {
                        if (salaries[i] == key) {
                            sequentialSearch = i;
                            break;
                        }
                    }
                    if (sequentialSearch == -1) {
                        System.out.println("Tìm kiếm tuyến tính: Không tìm thấy");
                    } else {
                        System.out.printf("Tìm kiếm tuyến tính: Tìm thấy tại vị trí %d\n", sequentialSearch);
                    }

                    // B3: (Optional) Tìm kiếm nhị phân (Binary Search): nếu mảng đã được sắp xếp
                    if (sorted) {
                        int binarySearch = -1;
                        int left = 0, right = n - 1;
                        if (order == 1) {
                            while (left <= right) {
                                int mid = left + (right - left) / 2;
                                if (salaries[mid] == key) {
                                    binarySearch = mid;
                                    break;
                                }
                                if (salaries[mid] < key) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            if (binarySearch == -1) {
                                System.out.println("Tìm kiếm nhị phân (mảng tăng dần): Không tìm thấy");
                            } else {
                                System.out.printf("Tìm kiếm nhị phân (mảng tăng dần): Tìm thấy tại vị trí %d\n", binarySearch);
                            }
                        } else {
                            while (left <= right) {
                                int mid = left + (right - left) / 2;
                                if (salaries[mid] == key) {
                                    binarySearch = mid;
                                    break;
                                }
                                if (salaries[mid] > key) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            if (binarySearch == -1) {
                                System.out.println("Tìm kiếm nhị phân (mảng giảm dần): Không tìm thấy");
                            } else {
                                System.out.printf("Tìm kiếm nhị phân (mảng giảm dần): Tìm thấy tại vị trí %d\n", binarySearch);
                            }
                        }
                    }
                    break;
                case 4:
                    // Thống kê lương
                    /*
                    * Tính tổng lương
                    * Tính lương trung bình
                    * Xác định lương cao nhất và thấp nhất
                    * Đếm số nhân viên có lương trên trung bình
                    * */
                    int minIndex = 0, maxInex = 0, countAboveAvgSalaries = 0;
                    double sumSalary =  salaries[0];
                    for (int i = 1; i < n; i++) {
                        sumSalary += salaries[i];
                        if (salaries[i] > salaries[maxInex]) {
                            maxInex = i;
                        }
                        if (salaries[i] < salaries[minIndex]) {
                            minIndex = i;
                        }
                    }
                    double avgSalary = sumSalary / n;
                    for (int i = 1; i < n; i++) {
                        if (salaries[i] > avgSalary) {
                            countAboveAvgSalaries += 1;
                        }
                    }
                    System.out.printf("Tổng lương: %.1f\n", sumSalary);
                    System.out.printf("Lương trung bình: %f\n", avgSalary);
                    System.out.printf("Lương cao nhất: %.1f\n", salaries[maxInex]);
                    System.out.printf("Lương thấp nhất: %.1f\n", salaries[minIndex]);
                    System.out.printf("Số nhân viên có lương trên trung bình: %d\n", countAboveAvgSalaries);
                    break;
                case 5:
                    // Kết thúc chương trình
                    System.out.println("Thoát chương trình.");
                    System.exit(0);
                default:
                    System.err.println("Hãy nhập từ 1 đến 5.");
                    System.out.println();
            }
        }
    }
}
