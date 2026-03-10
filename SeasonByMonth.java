public class SeasonByMonth {
    public static String getSeason(int month) {
        if (month >= 3 && month <= 5) return "Spring";
        else if (month >= 6 && month <= 8) return "Summer";
        else if (month >= 9 && month <= 11) return "Autumn";
        else if (month == 12 || month == 1 || month == 2) return "Winter";
        else return "Invalid month";
    }

    public static void main(String[] args) {
        int month = 6;
        System.out.println("Season: " + getSeason(month));
    }
}