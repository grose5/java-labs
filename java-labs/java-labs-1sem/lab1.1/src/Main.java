import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;
        boolean exit = false;
        while (!exit) {
            System.out.println("Введите номер задачи:");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: {
                    String words = "Hello, World!";
                    printWords(words);
                    nextTask();
                    break;
                }

                case 2: {
                    System.out.println("Введите 3 вещ числа: ");
                    double a = scanner.nextDouble(), b = scanner.nextDouble(), c = scanner.nextDouble();
                    double arrDouble[] = {a, b, c};

                    System.out.println("произведение: " + calculateThreeMultipliedNum(a, b, c));
                    System.out.println("среднее ариф: " + calculateAverValOfThreeNum(a, b, c));

                    sortNumIncrease(arrDouble);

                    System.out.print("числа по возрастанию: ");
                    for (double item : arrDouble) {
                        System.out.print(item + "; ");
                    }
                    nextTask();
                    break;
                }

                case 3: {
                    System.out.println("Введите 3 целых числа: ");
                    int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt();
                    int arrInt[] = {a, b, c};

                    System.out.println("произведение: " + calculateThreeMultipliedNum(a, b, c));
                    System.out.println("среднее ариф: " + calculateAverValOfThreeNum(a, b, c));

                    sortNumIncrease(arrInt);

                    System.out.print("числа по возрастанию: ");
                    for (int item : arrInt) {
                        System.out.print(item + "; ");
                    }
                    nextTask();
                    break;
                }

                case 4: {
                    System.out.println("Введите 3 вещ числа: ");
                    double A = scanner.nextDouble(), B = scanner.nextDouble(), C = scanner.nextDouble();
                    solveQuadroEquation(A, B, C);
                    nextTask();
                    break;
                }

                case 5: {
                    System.out.println("введите начальное значение угла, конечное значение, также шаг: ");
                    double startDeg = scanner.nextDouble(), endDeg = scanner.nextDouble(), stepDeg = scanner.nextDouble();//принимаем углы в градусах
                    tabulateSin(startDeg, endDeg, stepDeg);
                    nextTask();
                    break;
                }

                case 6: {
                    System.out.println("введите x1,y1,c1:");
                    double x1 = scanner.nextDouble(), y1 = scanner.nextDouble(), c1 = scanner.nextDouble();
                    System.out.println("введите x2,y2,c2:");
                    double x2 = scanner.nextDouble(), y2 = scanner.nextDouble(), c2 = scanner.nextDouble();
                    double[][] mat = {
                            {x1, y1, c1},
                            {x2, y2, c2}
                    };

                    solveLinSystem(mat);
                    nextTask();
                    break;
                }

                case 7: {
                    System.out.println("введите x:");//e^x
                    double x = scanner.nextDouble();
                    System.out.println("введите дельта-точность(близкое к 0// с запятой, а не точкой)");
                    double delta = scanner.nextDouble();
                    double answer = calculatingExpWithTaylorRow(x, delta);
                    System.out.println(answer);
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

    static public void printWords(String words) {
        System.out.println(words);
    }

    static public double calculateThreeMultipliedNum(double a, double b, double c) {
        return a * b * c;
    }

    static public int calculateThreeMultipliedNum(int a, int b, int c) {
        return a * b * c;
    }

    static public double calculateAverValOfThreeNum(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    static public int calculateAverValOfThreeNum(int a, int b, int c) {
        return (int) Math.ceil((double) (a + b + c) / 3);
    }

    static public double[] sortNumIncrease(double[] arr) {
        double tmp;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
        return arr;
    }

    static public int[] sortNumIncrease(int[] arr) {
        int tmp;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
        return arr;
    }

    public static void solveQuadroEquation(double A, double B, double C) {
        double x1, x2;
        if (A == 0) {
            if (B == 0) {
                if (C == 0) {
                    System.out.println("бесконечно много решений");
                } else {
                    System.out.println("решений нет");
                }
            } else {
                x1 = -C / B;
                System.out.println("x= " + x1);
            }
        } else {
            double d = B * B - 4 * A * C;

            if (d < 0) {
                System.out.println("нет вещ корней");
            } else if (d == 0) {
                x1 = -B / (2 * A);
                System.out.println("x= " + x1);
            } else {
                x1 = (-B + Math.sqrt(d)) / (2 * A);
                x2 = (-B - Math.sqrt(d)) / (2 * A);
                System.out.println("x1= " + x1 + "\n" + "x2= " + x2);
            }
        }
    }

    public static void tabulateSin(double startDeg, double endDeg, double stepDeg) {
        double start = Math.toRadians(startDeg);
        double end = Math.toRadians(endDeg);
        double step = Math.toRadians(stepDeg);
        if (end < start) {
            double tmp = start;
            start = end;
            end = tmp;
        }
        if (step <= 0) {
            System.out.println("шаг должен быть положительным");
            return;
        }

        System.out.println("Угол       Значение sin");
        for (double xRad = start; xRad <= (end + step / 2); xRad = xRad + step) {
            double xDeg = Math.toDegrees(xRad);
            double s = Math.sin(xRad);
            System.out.printf("%-10.2f %-10.4f\n", xDeg, s);
        }

    }

    public static void solveLinSystem(double[][] mat) {
        int firstRow = 0, secondRow = 1;
        double x, y;

        if (mat[0][0] == 0)//вырожденный ли x (0*x)
        {
            if (mat[1][0] == 0) {
                if (mat[0][1] == 0 && mat[1][1] == 0) {
                    if (mat[0][2] == 0 && mat[1][2] == 0)// 0 = 0
                    {
                        System.out.println("бесконечно много решений");
                    } else {
                        System.out.println("решений нет");// 0 = не 0
                    }
                } else {
                    if (mat[0][1] != 0) {
                        y = mat[0][2] / mat[0][1];
                        if (y == mat[1][2] / mat[1][1]) {
                            System.out.println("Решение: x - любое, y = " + y);
                        } else {
                            System.out.println("решений нет");
                        }
                    } else if (mat[1][1] != 0) {
                        y = mat[1][2] / mat[1][1];
                        if (y == mat[0][2] / mat[0][1]) {
                            System.out.println("Решение: x - любое, y = " + y);
                        } else {
                            System.out.println("решений нет");
                        }
                    } else {
                        System.out.println("решений нет");
                    }
                }
                return;
            } else {
                firstRow = 1;
                secondRow = 0;
            }
        }
        //метод гаусса
        double delta = mat[firstRow][0];
        for (int i = 0; i < 3; i++) {
            mat[firstRow][i] /= delta;
        }

        double gamma = mat[secondRow][0];
        for (int i = 0; i < 3; i++) {
            mat[secondRow][i] -= gamma * mat[firstRow][i];
        }

        if (mat[secondRow][1] == 0) {
            if (mat[secondRow][2] == 0) {
                System.out.println("бесконечно много решений"); //0*y = 0
            } else {
                System.out.println("решений нет");//0*y = не 0
            }
            return;
        }

        delta = mat[secondRow][1];
        for (int i = 0; i < 3; i++) {
            mat[secondRow][i] /= delta;
        }

        gamma = mat[firstRow][1];
        for (int i = 0; i < 3; i++) {
            mat[firstRow][i] -= gamma * mat[secondRow][i];
        }
        if (firstRow == 0) {
            x = mat[0][2];
            y = mat[1][2];
        } else {
            x = mat[1][2];
            y = mat[0][2];
        }

        System.out.println("Решение: x = " + x + "; y = " + y);
    }

    public static double calculatingExpWithTaylorRow(double x, double delta) {
        double summa = 0; // e^x = 1 + S(x^n / n!)// в S от n-1 до беск, n от 1 // e^x = 1 + num + (num^2 / 2!) +...
        double num = 1; // первое число в сумме
        int fact = 0; // 0! = 1


        while (Math.abs(num) >= delta) {
            summa += num;
            fact++;
            num = num * (x / fact); // 1 -> 1*x/1= x; x-> x*x/2; x^2/2 - > (x^3/2*3)

        }
        return summa;
    }

}