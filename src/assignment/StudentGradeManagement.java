package assignment;

import java.util.Scanner;

public class StudentGradeManagement {
    // [Tsubasa - MD2 - S06] - BT01 – Quản lý điểm SV
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float[] arr = new float[0];
        int number = 0;
        boolean isSorted = false;
        while (true) {
            System.out.println("\n******************QUẢN LÝ ĐIỂM SV****************\n");
            System.out.println("\t1. Nhập danh sách điểm sinh viên");
            System.out.println("\t2. In danh sách điểm");
            System.out.println("\t3. Tính điểm trung bình của các sinh viên");
            System.out.println("\t4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("\t5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("\t6. Sắp xếp điểm tăng dần");
            System.out.println("\t7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("\t8. Thoát");
            System.out.print("\t\tLựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("\nNhập danh sách điểm sinh viên:");
                    System.out.print("\tSố lượng sinh viên: ");
                    number = Integer.parseInt(scanner.nextLine());
                    arr = new float[number];
                    System.out.println("\tNhập điễm:");
                    for (int i = 0; i < number; i++) {
                        System.out.printf("\t\tSinh viên thứ %d: ", i + 1);
                        arr[i] = Float.parseFloat(scanner.nextLine());
                    }
                    isSorted = false;
                    break;
                case 2:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else {
                        System.out.println("\nDanh sách điểm:");
                        for (int i = 0; i < number; i++) {
                            System.out.printf("\tSinh viên thứ %d: %.2f\n", i + 1, arr[i]);
                        }
                    }
                    break;
                case 3:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else {
                        float sumScore = 0;
                        for (int i = 0; i < number; i++) {
                            sumScore += arr[i];
                        }
                        System.out.printf("\n Điễm trung bình là: %.2f\n", sumScore / number);
                    }
                    break;
                case 4:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else {
                        if (isSorted) {
                            System.out.println("\nĐiểm cao nhất và thấp nhất (mảng đã được sắp xếp): ");
                            System.out.printf("\tCao nhất: %.2f\n", arr[number-1]);
                            System.out.printf("\tThấp nhất: %.2f\n", arr[0]);
                        } else {
                            System.out.println("\nĐiểm cao nhất và thấp nhất (mảng chưa được sắp xếp): ");
                            float maxScore = arr[0], minScore = arr[0];
                            for (int i = 1; i < number; i++){
                                if (arr[i] > maxScore) {
                                    maxScore = arr[i];
                                }
                                if (arr[i] < minScore) {
                                    minScore = arr[i];
                                }
                            }
                            System.out.printf("\tCao nhất: %.2f\n", maxScore);
                            System.out.printf("\tThấp nhất: %.2f\n", minScore);
                        }
                    }
                    break;
                case 5:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else {
                        float avgScore = 5.0F;
                        int countPass, countFail;
                        if (isSorted) {
                            countPass = -1;
                            countFail = -1;
                            if (arr[0] >= avgScore) {
                                countPass = number;
                                countFail = 0;
                            } else if (arr[number-1] < avgScore) {
                                countPass = 0;
                                countFail = number;
                            } else {
                                int left = 1, right = number-1;
                                int mid;
                                do {
                                    mid = left + (right-left)/2;
                                    if (arr[mid] >= avgScore && arr[mid-1] < avgScore) {
                                        countPass = number - mid;
                                        countFail = mid;
                                        break;
                                    }
                                    if (arr[mid] < avgScore) {
                                        left = mid + 1;
                                    } else {
                                        right = mid - 1;
                                    }
                                } while (left <= right);
                            }
                            if (countPass == -1) {
                                System.err.println("Hàm tính đếm số lượng sinh viên đạt và trượt của mảng đã được sắp xếp bị lỗi");
                                System.exit(1);
                            } else {
                                System.out.printf("\nSố lượng sinh viên đạt và trượt (mảng đã được sắp xếp) lần lượt là: %d và %d\n", countPass, countFail);
                            }
                        } else {
                            countPass = 0;
                            countFail = 0;
                            for (int i = 0; i < number; i++) {
                                if (arr[i] < avgScore) {
                                    countFail += 1;
                                } else {
                                    countPass += 1;
                                }
                            }
                            System.out.printf("\nSố lượng sinh viên đạt và trượt (mảng chưa được sắp xếp) lần lượt là: %d và %d\n", countPass, countFail);
                        }
                    }
                    break;
                case 6:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else if (isSorted) {
                        System.out.println("\nMảng đã được sắp xếp.");
                    } else {
                        int sortChoice;
                        isSorted = true;
                        do {
                            System.out.println("\n******************Sắp Xếp****************\n");
                            System.out.println("\t1. Sắp xếp nổi bọt (Bubble Sort)");
                            System.out.println("\t2. Sắp xếp chèn (Insertion Sort)");
                            System.out.println("\t3. Sắp xếp chọn (Selection Sort)");
                            System.out.println("\t4. Sắp xếp đổi chỗ (Exchange Sort)");
                            System.out.println("\t5. Hủy");
                            System.out.print("\t\tLựa chọn của bạn: ");
                            sortChoice = Integer.parseInt(scanner.nextLine());
                            int countSwapped = 0;
                            switch (sortChoice) {
                                case 1:
                                    boolean swapped;
                                    for (int i=0; i < number - 1;i++) {
                                        swapped = false;
                                        for (int j = 0; j < number - 1 - i; j++) {
                                            if (arr[j] > arr[j + 1]) {
                                                float temp = arr[j];
                                                arr[j] = arr[j + 1];
                                                arr[j + 1] = temp;
                                                swapped = true;
                                                countSwapped += 1;
                                            }
                                        }
                                        if (!swapped) {
                                            break;
                                        }
                                    }
                                    System.out.printf("\nĐã sắp xếp mảng điểm bằng thuật toán nổi bọt với %d lần hoán đổi\n", countSwapped);
                                    break;
                                case 2:
                                    for (int i = 1; i < number; i++) {
                                        float key = arr[i];
                                        int j = i - 1;
                                        while (j >= 0 && arr[j] > key) {
                                            arr[j+1] = arr[j];
                                            j -= 1;
                                            countSwapped += 1;
                                        }
                                        arr[j+1] = key;
                                    }
                                    System.out.printf("\nĐã sắp xếp mảng điểm bằng thuật toán chèn với %d lần hoán đổi\n", countSwapped);
                                    break;
                                case 3:
                                    for (int i = 0; i < number - 1; i++) {
                                        int minIndex = i;
                                        for (int j = i + 1; j < number; j++) {
                                            if (arr[j] < arr[minIndex]) {
                                                minIndex = j;
                                            }
                                        }
                                        if (minIndex != i) {
                                            float temp = arr[minIndex];
                                            arr[minIndex] = arr[i];
                                            arr[i] = temp;
                                            countSwapped += 1;
                                        }
                                    }
                                    System.out.printf("\nĐã sắp xếp mảng điểm bằng thuật toán chọn với %d lần hoán đổi\n", countSwapped);
                                    break;
                                case 4:
                                    for (int i = 0; i < number - 1; i++) {
                                        for (int j = i + 1; j < number; j++) {
                                            if (arr[i] > arr[j]) {
                                                float temp = arr[i];
                                                arr[i] = arr[j];
                                                arr[j] = temp;
                                                countSwapped += 1;
                                            }
                                        }
                                    }
                                    System.out.printf("\nĐã sắp xếp mảng điểm bằng thuật toán đổi chỗ với %d lần hoán đổi\n", countSwapped);
                                    break;
                                case 5:
                                    System.out.println("\nĐã hủy thao tác sắp xếp");
                                    isSorted = false;
                                    break;
                                default:
                                    System.err.println("Lựa chọn sắp xếp không hợp lệ (phài nhập từ 1 đến 5)");
                                    System.out.println();
                            }
                        } while (sortChoice < 1 || sortChoice > 5);

                    }
                    break;
                case 7:
                    if (number <= 0) {
                        System.out.println("\nKhông có dữ liệu");
                    } else {
                        float goodScore = 8.0F;
                        int countGood;
                        if (isSorted) {
                            countGood = -1;
                            if (arr[0] >= goodScore) {
                                countGood = number;
                            } else if (arr[number-1] < goodScore) {
                                countGood = 0;
                            } else {
                                int left = 1, right = number-1;
                                int mid;
                                do {
                                    mid = left + (right-left)/2;
                                    if (arr[mid] >= goodScore && arr[mid-1] < goodScore) {
                                        countGood = number - mid;
                                        break;
                                    }
                                    if (arr[mid] < goodScore) {
                                        left = mid + 1;
                                    } else {
                                        right = mid - 1;
                                    }
                                } while (left <= right);
                            }
                            if (countGood == -1) {
                                System.err.println("Hàm tính Số lượng sinh viên giỏi và xuất sắc của mảng đã được sắp xếp bị lỗi");
                                System.exit(1);
                            } else {
                                System.out.printf("\nSố lượng sinh viên giỏi và xuất sắc (mảng đã được sắp xếp): %d\n", countGood);
                            }
                        } else {
                            countGood = 0;
                            for (int i = 0; i < number; i++) {
                                if (arr[i] >= goodScore) {
                                    countGood += 1;
                                }
                            }
                            System.out.printf("\nSố lượng sinh viên giỏi và xuất sắc (mảng chưa được sắp xếp): %d\n", countGood);
                        }
                    }
                    break;
                case 8:
                    System.out.println("\nKết thúc chương trình!");
                    System.exit(0);
                default:
                    System.err.println("Lựa chọn không hợp lệ (phài nhập từ 1 đến 8)");
                    System.out.println();
            }
        }
    }
}
