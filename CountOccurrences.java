public class CountOccurrences {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 4, 1, 4, 5, 1, 2};
        int[] count = new int[6]; // assuming 1-5
        for (int num : arr) {
            count[num]++;
        }
        for (int i = 1; i < count.length; i++) {
            if (count[i] > 0) {
                System.out.println(i + ": " + count[i]);
            }
        }
    }
}