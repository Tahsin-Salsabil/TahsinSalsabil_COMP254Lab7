import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Ex2Main {
    public static void main(String[] args) {
        List<Integer> data = new ArrayList<Integer>();
        Random rnd = new Random(7);
        for (int i = 0; i < 20; i++) data.add(rnd.nextInt(100));
        System.out.println("Original integer: " + data);
        System.out.println("Sorted integer  : " + BottomUpMergeSort.sort(data));

        List<String> words = Arrays.asList("ant", "cat", "tiger", "cat", "mouse", "lion", "fox");
        System.out.println("Original list: " + words);
        System.out.println("Sorted list  : " + BottomUpMergeSort.sort(words));

        List<Integer> sorted = Arrays.asList(5, 1, 6, 4, 3);
        System.out.println("Original list: " + sorted);
        System.out.println("Sorted List     : " + BottomUpMergeSort.sort(sorted));

        System.out.println("Task Completed!");
    }
}
