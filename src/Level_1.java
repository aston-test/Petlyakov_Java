import java.util.Scanner;

public class Level_1 {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("ASTON: Задание №2");
        System.out.println();
        System.out.println("Введите значение (a):");

        java.util.Scanner integer = new Scanner(System.in);
        String a = integer.nextLine();

        System.out.println("Введите значение (b):");
        String b = integer.nextLine();

        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }
}
