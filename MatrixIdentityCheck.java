public class MatrixIdentityCheck {
    public static boolean areIdentical(int[][] mat1, int[][] mat2) {
        if (mat1.length != mat2.length || mat1[0].length != mat2[0].length) return false;
        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; j < mat1[0].length; j++) {
                if (mat1[i][j] != mat2[i][j]) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] mat1 = {{1,2},{3,4}};
        int[][] mat2 = {{1,2},{3,4}};
        System.out.println(areIdentical(mat1, mat2)); // true
        int[][] mat3 = {{1,2},{3,5}};
        System.out.println(areIdentical(mat1, mat3)); // false
    }
}