import java.util.Arrays;

public class Solutions {

    /**
     * Exercise 1: Return true if the planet can destroy all asteroids
     * in some collision order; otherwise return false.
     */
    public static boolean canDestroyAll(int mass, int[] asteroids) {
        int[] sorted = asteroids.clone();
        Arrays.sort(sorted);

        long current = mass;
        for (int a : sorted) {
            if (current < a) return false;
            current += a;
        }
        return true;
    }

    /**
     * Exercise 2: Modify values in place using a modified merge sort.
     * Numbers divisible by k must come first in ascending order,
     * followed by the remaining numbers in ascending order.
     */
    public static void modifiedMergeSort(int[] values, int k) {
        if (values.length < 2) return;

        int mid = values.length / 2;
        int[] left = Arrays.copyOfRange(values, 0, mid);
        int[] right = Arrays.copyOfRange(values, mid, values.length);

        modifiedMergeSort(left, k);
        modifiedMergeSort(right, k);

        int i = 0, j = 0, t = 0;
        while (i < left.length && j < right.length) {
            boolean lDiv = left[i] % k == 0;
            boolean rDiv = right[j] % k ==0;
            boolean takeLeft = (lDiv != rDiv) ? lDiv : left[i] <= right[j];

            values[t++] = takeLeft ? left[i++] : right[j++];

        }
        while (i < left.length) values[t++] = left[i++];
        while (j < right.length) values[t++] = right[j++];
    }
              
    private static void testAsteroids(String name, int mass, int[] asteroids, boolean expected) {
        boolean actual = canDestroyAll(mass, asteroids);
        System.out.println(name);
        System.out.println("  Input:    mass=" + mass + ", asteroids=" + Arrays.toString(asteroids));
        System.out.println("  Expected: " + expected);
        System.out.println("  Actual:   " + actual);
        System.out.println("  " + (actual == expected ? "PASS" : "FAIL"));
        System.out.println();
    }

    private static void testSort(String name, int[] in, int k, int[] expected) {
        String input = Arrays.toString(in);   // save before sorting changes it
        modifiedMergeSort(in, k);
        System.out.println(name);
        System.out.println("  Input:    values=" + input + ", k=" + k);
        System.out.println("  Expected: " + Arrays.toString(expected));
        System.out.println("  Actual:   " + Arrays.toString(in));
        System.out.println("  " + (Arrays.equals(in, expected) ? "PASS" : "FAIL"));
        System.out.println();
    }

    public static void main(String[] args) {
        // Exercise 1
        testAsteroids("Ex1 example 1", 10, new int[]{3, 9, 19, 5, 21}, true);
        testAsteroids("Ex1 example 2", 5, new int[]{4, 9, 23, 4}, false);
        testAsteroids("Ex1 destroys every asteroid immediately", 10, new int[]{1, 2, 3}, true);
        testAsteroids("Ex1 equal mass", 7, new int[]{7}, true);
        testAsteroids("Ex1 too big", 6, new int[]{7}, false);
        testAsteroids("Ex1 mass smaller than every asteroid", 2, new int[]{5, 6, 7}, false);
        testAsteroids("Ex1 mass becomes exactly equal to an asteroid", 3, new int[]{3, 6, 12}, true);
        testAsteroids("Ex1 duplicate asteroid masses", 4, new int[]{4, 4, 4, 8}, true);

        // Overflow test (total mass reaches about 10^10, so it needs a long)
        int[] big = new int[100000];
        Arrays.fill(big, 100000);
        boolean bigResult = canDestroyAll(100000, big);
        System.out.println("Ex1 overflow");
        System.out.println("  Input:    mass=100000, 100000 asteroids of mass 100000");
        System.out.println("  Expected: true");
        System.out.println("  Actual:   " + bigResult);
        System.out.println("  " + (bigResult ? "PASS" : "FAIL"));
        System.out.println();

        // Exercise 2
        testSort("Ex2 example 1", new int[]{10, 3, 25, 8, 6}, 5, new int[]{10, 25, 3, 6, 8});
        testSort("Ex2 example 2", new int[]{30, 45, 22, 9, 18, 39, 6, 12}, 6,
                new int[]{6, 12, 18, 30, 9, 22, 39, 45});
        testSort("Ex2 none divisible", new int[]{3, 1, 2}, 5, new int[]{1, 2, 3});
        testSort("Ex2 all divisible", new int[]{9, 3, 6}, 3, new int[]{3, 6, 9});
        testSort("Ex2 duplicates", new int[]{5, 2, 5, 2}, 5, new int[]{5, 5, 2, 2});
        testSort("Ex2 already sorted", new int[]{2, 4, 6, 1, 3, 5}, 2, new int[]{2, 4, 6, 1, 3, 5});
        testSort("Ex2 negatives", new int[]{-10, 3, -5, 4}, 5, new int[]{-10, -5, 3, 4});
        testSort("Ex2 empty", new int[]{}, 3, new int[]{});
    }
}