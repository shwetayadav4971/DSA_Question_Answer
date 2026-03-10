public class MaximumMarks {
    public static void main(String[] args) {
        int[][] semesters = {
            {80, 90, 85},
            {70, 75, 80, 85},
            {95, 88}
        };
        for (int i = 0; i < semesters.length; i++) {
            int max = Integer.MIN_VALUE;
            boolean valid = true;
            for (int mark : semesters[i]) {
                if (mark < 0 || mark > 100) valid = false;
                if (mark > max) max = mark;
            }
            if (valid) {
                System.out.println("Semester " + (i + 1) + " max: " + max);
            } else {
                System.out.println("Invalid marks in semester " + (i + 1));
            }
        }
    }
}