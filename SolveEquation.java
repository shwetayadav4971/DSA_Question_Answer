public class SolveEquation {
    public static void main(String[] args) {
        int a = 2, b = 3, c = 5; // c not used
        long result = (long) a * a * a + 3L * a * a * b + 3L * a * b * b + (long) b * b * b;
        System.out.println(result);
    }
}