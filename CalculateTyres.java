public class CalculateTyres {
    public static void main(String[] args) {
        int[][] dealerships = {
            {4, 2},
            {4, 0},
            {1, 2}
        };
        for (int[] d : dealerships) {
            int tyres = 4 * d[0] + 2 * d[1];
            System.out.println(tyres);
        }
    }
}