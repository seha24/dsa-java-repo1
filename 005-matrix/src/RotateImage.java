//leetCode #48

import java.util.Arrays;

public class RotateImage {

    public static void main(String[] args) {

        int[][] matrix1 = {{1,2,3}, {4,5,6}, {7,8,9}};

        //rotateBruteForceApproach(matrix1);
        rotateTransposeAndReverseApproach(matrix1);

        System.out.println(Arrays.deepToString(matrix1));

    }

    public static void rotateBruteForceApproach(int[][] matrix) {
        int n = matrix.length;
        int[][] tempMatrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tempMatrix[j][n - i - 1] = matrix[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = tempMatrix[i][j];
            }
        }

        //Tc: O(n * n)
        //Sc: O(n * n)
    }

    public static void rotateTransposeAndReverseApproach(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;

            }
        }

        for (int i = 0; i < n; i++) {
            int left  = 0;
            int right = n - 1;

            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

            left++;
            right--;
            }
        }

        //Tc: O(n * n)
        //Sc: O(1)
    }

}


/*
    //leetCode #

    public static void main(String[] args) {

    }

    public static void method1() {

    }

    //Tc: O()
    //Sc: O()
*/