import java.util.Scanner;

public class TwoDimensionArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true){
            try {
                System.out.print("Nhập số hàng của mảng: ");
                int rows = Integer.parseInt(input.nextLine());
                System.out.print("Nhập số cột của mảng: ");
                int cols = Integer.parseInt(input.nextLine());

                if (rows <= 0 || cols <= 0){
                    System.out.println("Số cột hoặc số hàng phải lớn hơn 0. Nhập lại.");
                    continue;
                }

                int[][] arr = new int[rows][cols];
                System.out.println("Nhập các phần tử của mảng: ");
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        while (true) {
                            try {
                                System.out.print("Phần tử [" + i + "][" + j + "] = ");
                                arr[i][j] = Integer.parseInt(input.nextLine());
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Giá trị phải là số nguyên. Nhập lại.");
                            }
                        }
                    }
                }

                System.out.println("Tổng các số chẳn: " + sumOfEvenNumbers(arr));
                System.out.println("Tổng các số lẻ: " + sumOfOddNumbers(arr));

                break;
            } catch (NumberFormatException e) {
                System.out.println("Giá trị nhập vào phải là số nguyên. Nhập lại.");
            }
        }

        input.close();
    }

    public static int sumOfEvenNumbers(int[][] arr) {
        int sum = 0;
        for (int[] ints : arr) {
            for (int anInt : ints) {
                if (anInt % 2 == 0) {
                    sum += anInt;
                }
            }
        }
        return sum;
    }

    public  static int sumOfOddNumbers(int[][] arr) {
        int sum = 0;
        for (int[] ints : arr) {
            for (int anInt : ints) {
                if (anInt % 2 != 0) {
                    sum += anInt;
                }
            }
        }
        return sum;
    }
}
