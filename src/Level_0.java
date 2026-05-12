import java.util.Scanner;

public class Level_0 {
    public static void main(String[] args) {
        int a, b;

        System.out.println();
        System.out.println("ASTON: Задание №1");
        System.out.println();
        System.out.println("Введите целое число (a):");

        java.util.Scanner integer = new Scanner(System.in);
        a = integer.nextInt();

        System.out.println("Введите целое число (b):");
        b = integer.nextInt();

        System.out.println();

        if (a > b) {
            System.out.println("a > b");
        } else if (a == b) {
            System.out.println("a = b");
        } else {
            System.out.println("a < b");
        }

        System.out.println();
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));

        if (b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b));
        } else {
            System.out.println(a + " / " + b + " = " + "Делить на ноль нельзя");
        }

        System.out.println(a + " * " + b + " = " + (a * b));
    }
}