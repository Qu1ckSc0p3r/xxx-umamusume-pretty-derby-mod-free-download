import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("размер списка n: ");
        int n =  scanner.nextInt();
        List<Integer> nums = new ArrayList<>();

        System.out.print("введи список(через пробел): ");
        for (int i = 0; i < n; i++) {
            nums.add(scanner.nextInt()); //как это дерьмо учитывает и переносы строки пробелы, какого черта понимает это дерьмо
        }

        Sorting<Integer> sorter = new InsertionSort();
        sorter.sort(nums);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < nums.size(); i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(nums.get(i));
        }

        System.out.println( "рeзyльтaт:  " + result);
        scanner.close();
    }
}
