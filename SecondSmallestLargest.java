import java.util.*;

public class SecondSmallestLargest {
    public static void findSecondSmallestLargest(int[] arr) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int num : arr) {
            set.add(num);
        }
        Integer[] sorted = set.toArray(new Integer[0]);
        int secondSmallest = sorted[1];
        int secondLargest = sorted[sorted.length - 2];
        System.out.println("Second Smallest: " + secondSmallest);
        System.out.println("Second Largest: " + secondLargest);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,4,7,7,5};
        findSecondSmallestLargest(arr);
    }
}