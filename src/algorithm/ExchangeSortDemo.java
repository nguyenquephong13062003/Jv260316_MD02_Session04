package algorithm;

public class ExchangeSortDemo {
    public static void main(String[] args) {
        int[] numbers = {8, 5, 3, 9, 10, 2, 1};
        //Sắp xếp mảng number tăng dần
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    //Đổi chỗ 2 phần tử i và j
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        System.out.println("Mảng sau khi sắp xếp là:");
        for (int element : numbers) {
            System.out.printf("%d\t", element);
        }
    }
}