import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.println("=================================== \nЗадание 15.\n-----------------------------------");

        double x = reader.nextDouble();
        Point3D point1 = new Point3D();
        point1.setXYZ(1, 2, 3);

        Point3D point2 = new Point3D(2, 3, 4);
        Point3D point3 = new Point3D(1, 2, 3);

        System.out.println("point1 == point1: " + point1.equals(point3));
        System.out.println("point1 == point2: " + point1.equals(point2));

        point1.printCoordinatesOfPoint();
        point2.printCoordinatesOfPoint();


        System.out.println("=================================== \nЗадание 16.\n-----------------------------------");

        point1.setXYZ(2, 4, 5);//задаются координаты точки p1 для v3
        point2.setXYZ(3, 6, 7);//задаются координаты точки p2 для v3

        Vector3D v1 = new Vector3D(); //задаем нулевой вектор
        Vector3D v2 = new Vector3D(1, 2, 2); //задаем вектор v2 по координатам
        Vector3D v3 = new Vector3D(point1, point2);//задаем вектор v3 по двум точкам

        System.out.printf("Длина v1: %.2f\n", v1.lengthOfVector());
        System.out.println("4)Длина v2: " + v2.lengthOfVector());
        System.out.println("5)v2 == v3: " + v2.equalityOfVectors(v3));


        System.out.println("=================================== \nЗадание 17.\n-----------------------------------");

        Vector3DProcessor processor = new Vector3DProcessor();

        System.out.print("v1 = ");
        v1.printVector();
        System.out.print("v2 = ");
        v2.printVector();


        System.out.print("1)Сумма двух векторов v1+v2:    "); //векторы v1,v2 задаются в 23-24 строке
        processor.add(v1, v2).printVector();      //визуализация результата для удобства

        System.out.print("1)Разность векторов v1-v2:      ");
        processor.subtract(v1, v2).printVector(); // разность v1-v2

        System.out.println("2)Скалярное произведение векторов: " + processor.scalarProduct(v1, v2));//a1*b1+a2*b2+a3*b3
        System.out.print("3)Векторное произведение векторов: ");//через опрееделитель ijk
        processor.vectorProduct(v1, v2).printVector();

        System.out.println("4)Коллинеарны ли векторы?: " + processor.isCollinear(v1, v2));


        System.out.println("=================================== \nЗадание 18.\n-----------------------------------");

        Vector3DArray vecArr = new Vector3DArray(3);
        System.out.println("2)Размер массива: " + vecArr.size());
        Vector3D vec1 = new Vector3D(1, 0, 0);
        Vector3D vec2 = new Vector3D(0, 2, 0);
        Vector3D vec3 = new Vector3D(0, 0, 3);

        vecArr.setVector(0, vec1);//3)
        vecArr.setVector(1, vec2);
        vecArr.setVector(2, vec3);

        System.out.println("4)Максимальная длина вектора: " + vecArr.maxVectorLength());

        int index = vecArr.findVector(vec2);
        System.out.println("5)Индекс нужного вектора: " + index);

        Vector3D sum = vecArr.sumVectors();
        System.out.println("6)Сумма векторов: ");
        sum.printVector();
        System.out.println();

        double[] nums1 = {2, 2, 2};
        Vector3D linearComb1 = vecArr.linearCombination(nums1);
        System.out.println("Линейная комбинация векторов:");
        linearComb1.printVector();
        System.out.println();

        double[] nums2 = {2, 2};
        Vector3D linearComb2 = vecArr.linearCombination(nums2);
        System.out.println("ЛК, но не хватает nums: ");
        linearComb2.printVector();
        System.out.println();

        Point3D pointStart = new Point3D(1, 1, 1);
        Point3D[] shifted = vecArr.shiftPoints(pointStart);
        System.out.println("7)Сдвинутые точки: ");
        for (int i = 0; i < shifted.length; i++) {
            System.out.print("Точка " + i + ": ");
            shifted[i].printCoordinatesOfPoint();
        }
    }
}