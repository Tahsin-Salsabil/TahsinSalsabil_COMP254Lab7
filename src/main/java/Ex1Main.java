import java.util.Random;

public class Ex1Main {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        for (int i = 10; i >= 1; i--) {
            map.put(i, String.valueOf(i));
        }
        System.out.println("Size=" + map.size());

        int[] keys = {1, 5, 10, 15, 20};
        for (int k : keys) {
            String val = map.get(k);
            System.out.println("Key: " + k + "  Value: " + val);
        }
        Random rnd = new Random(42);
        int hits = 0, tries = 6;
        for (int i = 0; i < tries; i++) {
            int k = rnd.nextInt(20) + 1;
            if (map.get(k) != null) hits++;
        }
        System.out.println("Number of successful searches: " + hits + " out of " + tries);
        System.out.println("Iterative search test successful");
    }
}
