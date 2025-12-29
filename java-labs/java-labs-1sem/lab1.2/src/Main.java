import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        boolean exit = false;
        while (!exit) {
            System.out.println("Введите номер задачи:");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: {
                    int[] arr = inputArray();

                    printArr(arr);

                    nextTask();
                    break;
                }

                case 2://10
                {
                    int[] arr = {1, 2, 5, 7, 10};
                    int[] arr2 = {-1, -2, -5, -7, -10};
                    int[] arr3 = {0, 1, 3, -1000};

                    printArr(arr);
                    System.out.println("сумма элементов массива: " + calculatingSumOfArr(arr));
                    printArr(arr2);
                    System.out.println("сумма элементов массива: " + calculatingSumOfArr(arr2));
                    printArr(arr3);
                    System.out.println("сумма элементов массива: " + calculatingSumOfArr(arr3));

                    nextTask();
                    break;
                }

                case 3://11
                {
                    int[] arr = inputArray();
                    System.out.println("количество четных чисел в массиве: " + countingEvenNumInArr(arr));

                    nextTask();
                    break;
                }

                case 4://12
                {
                    int[] arr = inputArray();

                    System.out.println("задайте начало и конец отрезка [a,b]:");
                    double a = scanner.nextDouble(), b = scanner.nextDouble();
                    if (a >= b) {
                        double tmp = a;
                        a = b;
                        b = tmp;
                    }

                    System.out.printf("кол-во элементов из отрезка [%-4.2f; %-4.2f]: ", a, b);
                    System.out.println(countNumInRange(arr, a, b));

                    nextTask();
                    break;
                }

                case 5://13
                {
                    int[] arr = inputArray();
                    System.out.println("положительны ли все элементы? " + allElemPositive(arr));

                    nextTask();
                    break;
                }

                case 6://14
                {
                    int[] arr = inputArray();

                    int[] arrRev = reverseArr(arr);

                    for (int item : arrRev) {
                        System.out.print(item + "; ");
                    }

                    nextTask();
                    break;
                }

                case 0: {
                    exit = true;
                    break;
                }

                default: {
                    System.out.println("Некорректный выбор");
                    nextTask();
                }
            }
        }
    }

    public static void nextTask() {
        System.out.println();
        for (int i = 0; i < 50; i++) {
            System.out.print("=");
        }
        System.out.println();
    }

    public static int[] inputArray() {
        System.out.println("введите размер массива: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("arr[%d]: ", i);
            arr[i] = scanner.nextInt();
        }
        return arr;
    }

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "; ");
        }
    }

    public static int calculatingSumOfArr(int[] arr) {
        int sum = 0;
        for (int item : arr) {
            sum += item;
        }
        return sum;
    }

    public static int countingEvenNumInArr(int[] arr) {
        int count = 0;
        for (int item : arr) {
            if (item % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static int countNumInRange(int[] arr, double a, double b) {
        int count = 0;
        for (int item : arr) {
            if (a <= item && item <= b) {
                count++;
            }
        }
        return count;
    }

    public static boolean allElemPositive(int[] arr) {
        for (int item : arr) {
            if (item <= 0) {
                return false;
            }
        }
        return true;
    }

    public static int[] reverseArr(int[] arr) {
        int start = 0, end = arr.length - 1, tmp;
        while (start < end) {
            tmp = arr[start];
            arr[start] = arr[end];
            arr[end] = tmp;
            start++;
            end--;
        }
        return arr;
    }
}