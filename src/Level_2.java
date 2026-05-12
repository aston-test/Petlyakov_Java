import java.util.Arrays;

public class Level_2 {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("ASTON: Задание №3");
        System.out.println();

        int [] arrays = {1, 2, 3, 4, 5, 6, 7, 8, 9,10};

        System.out.println("Задан массив целых чисел:");
        System.out.println(Arrays.toString(arrays));

        System.out.println();

        System.out.println("Всё чётные числа из массива:");
        System.out.println("----");

        for (int array : arrays) {
            if (array % 2 == 0) {
                System.out.println(array);
            }
        }

        System.out.println("----");
    }
}
