public class PythagoreanTriplets {
    public static void main(String[] args) {
        int limit = 20;
        for (int c = 1; c < limit; c++) {
            for (int b = 1; b < c; b++) {
                for (int a = 1; a < b; a++) {
                    if (a * a + b * b == c * c) {
                        System.out.println(a + "," + b + "," + c);
                    }
                }
            }
        }
    }
}