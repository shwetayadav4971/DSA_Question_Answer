public class MoveHashesToFront {
    public static String moveHashes(String s) {
        String[] parts = s.split("#");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            sb.append(part);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String s = "Move#Hash#to#Front";
        System.out.println("Result: " + moveHashes(s));
    }
}