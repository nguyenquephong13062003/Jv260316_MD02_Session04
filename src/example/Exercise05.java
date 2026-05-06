package example;

import java.util.Scanner;

public class Exercise05 {
    // [Bài tập] Quản lý điểm số sinh viên
    /*
    *
    * Mục tiêu:
    *   Thực hành sử dụng mảng 1 chiều trong Java
    *   Thực hành các thao tác với mảng: nhập, xuất, sắp xếp, tìm kiếm, thống kê
    *   Làm quen với các thuật toán cơ bản: Bubble Sort, Selection Sort, Linear Search, Binary Search
    *   Rèn luyện tư duy lập trình theo menu và xử lý dữ liệu thực tế
    *
    * Mô tả:
    *   Một lớp học có n sinh viên. Mỗi sinh viên có một điểm số (0–10 hoặc 0–100 tùy yêu cầu). Chương trình cần cho phép người dùng:
    *
    * Yêu cầu:
    *   Nhập dữ liệu:
    *       Nhập số lượng sinh viên (n)
    *       Nhập điểm số của từng sinh viên (mảng float[] hoặc double[])
    *   Hiển thị menu thao tác:
    *       Menu chính hiển thị liên tục cho đến khi người dùng chọn Thoát
    *   Các chức năng chi tiết:
    *       Xem tất cả điểm:
    *           In ra toàn bộ điểm số theo thứ tự đã nhập hoặc đã sắp xếp (tùy trạng thái mảng)
    *       Sắp xếp điểm:
    *           Yêu cầu chọn tăng dần hoặc giảm dần
    *           Sử dụng Bubble Sort hoặc Selection Sort
    *           Sau khi sắp xếp, hiển thị mảng đã sắp xếp
    *       Tìm kiếm điểm:
    *           Nhập giá trị điểm cần tìm
    *           Sử dụng:
    *               Tìm kiếm tuyến tính (Linear Search): tìm tuần tự từ đầu đến cuối
    *               Tìm kiếm nhị phân (Binary Search): nếu mảng đã được sắp xếp
    *           Hiển thị vị trí hoặc thông báo không tìm thấy
    *       Thống kê điểm:
    *           Tính điểm trung bình của lớp
    *           Tìm điểm cao nhất và điểm thấp nhất
    *           Có thể hiển thị cả số lượng sinh viên đạt điểm trên trung bình
    *       Thoát:
    *           Kết thúc chương trình
    *
    * */
    public static void main(String[] args) {
        // B1: Nhập dữ liệu
        Scanner scanner = new Scanner(System.in);

        // B1.1: Nhập số lượng sinh viên (n)
        int studentNumber;
        do {
            System.out.print("Nhập số lượng sinh viên: ");
            studentNumber = Integer.parseInt(scanner.nextLine());
            if (studentNumber > 0) {
                break;
            }
            System.err.println("Hãy nhập một số nguyên dương");
        } while (true);

        // B1.2: Nhập điểm số của từng sinh viên (mảng float[] hoặc double[])
        double[] studentScoreArray = new double[studentNumber];
        for (int i = 0; i < studentNumber; i++) {
            System.out.printf("Nhập điểm sinh viên thứ %d: ", i + 1);
            studentScoreArray[i] = Double.parseDouble(scanner.nextLine());
        }
        boolean sorted = false; // Biến theo dõi mảng đã sắp xếp chưa
        byte order = 0;


        // B.2: Menu quản lý điểm sinh viên
        while (true) {
            /*
            * Các chức năng:
            *   Xem tất cả điểm
            *   Sắp xếp điểm
            *   Tìm kiếm điểm
            *   Thống kê điểm
            *   Thoát
            * */
            System.out.println("\n--- QUẢN LÝ ĐIỂM SINH VIÊN ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            byte choice = Byte.parseByte(scanner.nextLine());

            switch (choice) {
                case 1:
                    // In ra toàn bộ điểm số theo thứ tự đã nhập hoặc đã sắp xếp (tùy trạng thái mảng)
                    System.out.println("Danh sách điểm:");
                    for (int i = 0; i < studentNumber; i ++ ) {
                        System.out.printf("Sinh viên %d: %.1f\n", i + 1, studentScoreArray[i]);
                    }
                    break;
                case 2:
                    /*
                    * Yêu cầu chọn tăng dần hoặc giảm dần
                    * Sử dụng Bubble Sort hoặc Selection Sort
                    * Sau khi sắp xếp, hiển thị mảng đã sắp xếp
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

//                    // Bubble Sort
//                    boolean swapped;
//                    if (order == 1) {
//                        for (int i = 0; i < studentNumber - 1; i++) {
//                            swapped = false;
//                            for (int j = 0; j < studentNumber - 1 - i; j++) {
//                                if (studentScoreArray[j] > studentScoreArray[j + 1]) {
//                                    swapped = true;
//                                    double temp = studentScoreArray[j];
//                                    studentScoreArray[j] = studentScoreArray[j + 1];
//                                    studentScoreArray[j + 1] = temp;
//                                }
//                            }
//                            if (!swapped) {
//                                break;
//                            }
//                        }
//                    } else {
//                        for (int i = 0; i < studentNumber - 1; i++) {
//                            swapped = false;
//                            for (int j = 0; j < studentNumber - 1 - i; j++) {
//                                if (studentScoreArray[j] < studentScoreArray[j + 1]) {
//                                    swapped = true;
//                                    double temp = studentScoreArray[j];
//                                    studentScoreArray[j] = studentScoreArray[j + 1];
//                                    studentScoreArray[j + 1] = temp;
//                                }
//                            }
//                            if (!swapped) {
//                                break;
//                            }
//                        }
//                    }

                    // Selection Sort
                    if (order == 1) {
                        for (int i = 0; i < studentNumber - 1; i++) {
                            int minIndex = i;
                            for (int j = i + 1; j < studentNumber; j++) {
                                if (studentScoreArray[j] < studentScoreArray[minIndex]) {
                                    minIndex = j;
                                }
                            }
                            if (minIndex != i) {
                                double temp = studentScoreArray[minIndex];
                                studentScoreArray[minIndex] = studentScoreArray[i];
                                studentScoreArray[i] = temp;
                            }
                        }
                    } else {
                        for (int i = 0; i < studentNumber - 1; i++) {
                            int maxIndex = i;
                            for (int j = i + 1; j < studentNumber; j++) {
                                if (studentScoreArray[j] > studentScoreArray[maxIndex]) {
                                    maxIndex = j;
                                }
                            }
                            if (maxIndex != i) {
                                double temp = studentScoreArray[maxIndex];
                                studentScoreArray[maxIndex] = studentScoreArray[i];
                                studentScoreArray[i] = temp;
                            }
                        }
                    }

                    // Hiển thị mảng đã sắp xếp
                    if (order == 1) {
                        System.out.println("Đã sắp xếp tăng dần.");
                    } else {
                        System.out.println("Đã sắp xếp giảm dần.");
                    }
                    sorted = true;
                    break;
                case 3:
                    // B1: Nhập giá trị điểm cần tìm
                    System.out.print("Nhập điểm cần tìm: ");
                    double key = Double.parseDouble(scanner.nextLine());

                    // B2: Tìm kiếm tuyến tính (Linear Search): tìm tuần tự từ đầu đến cuối
                    int sequentialSearch = -1;
                    for (int i = 0; i < studentNumber; i++) {
                        if (studentScoreArray[i] == key) {
                            sequentialSearch = i;
                            break;
                        }
                    }
                    if (sequentialSearch == -1) {
                        System.out.println("Tìm kiếm tuyến tính: Không tìm thấy điểm");
                    } else {
                        System.out.printf("Tìm kiếm tuyến tính: Tìm thấy tại vị trí %d\n", sequentialSearch);
                    }

                    // B3: (Optional) Tìm kiếm nhị phân (Binary Search): nếu mảng đã được sắp xếp
                    if (sorted) {
                        int binarySearch = -1;
                        int left = 0, right = studentNumber - 1;
                        if (order == 1) {
                            while (left <= right) {
                                int mid = left + (right - left) / 2;
                                if (studentScoreArray[mid] == key) {
                                    binarySearch = mid;
                                    break;
                                }
                                if (studentScoreArray[mid] < key) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            if (binarySearch == -1) {
                                System.out.println("Tìm kiếm nhị phân (mảng tăng dần): Không tìm thấy điểm");
                            } else {
                                System.out.printf("Tìm kiếm nhị phân (mảng tăng dần): Tìm thấy tại vị trí %d\n", binarySearch);
                            }
                        } else {
                            while (left <= right) {
                                int mid = left + (right - left) / 2;
                                if (studentScoreArray[mid] == key) {
                                    binarySearch = mid;
                                    break;
                                }
                                if (studentScoreArray[mid] > key) {
                                    left = mid + 1;
                                } else {
                                    right = mid - 1;
                                }
                            }
                            if (binarySearch == -1) {
                                System.out.println("Tìm kiếm nhị phân (mảng giảm dần): Không tìm thấy điểm");
                            } else {
                                System.out.printf("Tìm kiếm nhị phân (mảng giảm dần): Tìm thấy tại vị trí %d\n", binarySearch);
                            }
                        }
                    }
                    break;
                case 4:
                    /*
                    * Tính điểm trung bình của lớp
                    * Tìm điểm cao nhất và điểm thấp nhất
                    * Có thể hiển thị cả số lượng sinh viên đạt điểm trên trung bình
                    * */
                    int minIndex = 0, maxInex = 0, countAboveAvgScore = 0;
                    double avgScore =  studentScoreArray[0] / studentNumber;
                    for (int i = 1; i < studentNumber; i++) {
                        avgScore += studentScoreArray[i] / studentNumber;
                        if (studentScoreArray[i] > studentScoreArray[maxInex]) {
                            maxInex = i;
                        }
                        if (studentScoreArray[i] < studentScoreArray[minIndex]) {
                            minIndex = i;
                        }
                    }
                    for (int i = 1; i < studentNumber; i++) {
                        if (studentScoreArray[i] > avgScore) {
                            countAboveAvgScore += 1;
                        }
                    }
                    System.out.printf("Điểm trung bình: %.1f\n", avgScore);
                    System.out.printf("Điểm cao nhất: %.1f\n", studentScoreArray[maxInex]);
                    System.out.printf("Điểm thấp nhất: %.1f\n", studentScoreArray[minIndex]);
                    System.out.printf("Số sinh viên có điểm trên trung bình: %d\n", countAboveAvgScore);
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
