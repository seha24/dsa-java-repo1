//leetCode #73

import java.util.Arrays;

public class SetMatrixZeroes {

    public static void main(String[] args) {

        int[][] matrix1 = {{123,45,67}, {12,0,567}, {15,67,89}};
        System.out.println(Arrays.deepToString(matrix1));

        System.out.println("-------------------------------------------");
        setZeroesBruteForce(matrix1);
        System.out.println(Arrays.deepToString(matrix1));

        System.out.println();
        System.out.println();

        int[][] matrix2 = {{123,45,67}, {12,0,567}, {15,67,89}};
        System.out.println(Arrays.deepToString(matrix1));

        System.out.println("-------------------------------------------");
        setZeroesMarkerArrayUsingAuxiliaryRowAndColumnArrays(matrix2);
        System.out.println(Arrays.deepToString(matrix2));


        System.out.println();
        System.out.println();

        int[][] matrix3 = {{123,45,67}, {12,0,567}, {15,67,89}};
        System.out.println(Arrays.deepToString(matrix3));

        System.out.println("-------------------------------------------");
        setZeroesInPlaceMarkerUsingFirstRowAndColumnAsFlags(matrix3);
        System.out.println(Arrays.deepToString(matrix2));
    }

    public static void setZeroesBruteForce(int[][] matrix) {

        int m = matrix.length;      // ---- total rows
        int n = matrix[0].length;   // ---- total columns

        int[][] matrixCopy = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrixCopy[i][j] = matrix[i][j];
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 0) {
                    for (int k = 0; k < n; k++) {
                        matrixCopy[i][k] = 0;
                    }

                    for (int k = 0; k < m; k++) {
                        matrixCopy[k][j] = 0;
                    }
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = matrixCopy[i][j];
            }
        }

        //Tc: O(m * n * (m + n))
        //Sc: O(m * n)
    }

    public static void setZeroesMarkerArrayUsingAuxiliaryRowAndColumnArrays(int[][] matrix) {
        int m = matrix.length;      // ---- total rows
        int n = matrix[0].length;   // ---- total columns

        boolean[] zeroRows = new boolean[m];
        boolean[] zeroCols = new boolean[n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    zeroRows[i] = true;
                    zeroCols[j] = true;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (zeroRows[i] == true  || zeroCols[j] == true) {
                    matrix[i][j] = 0;
                }
            }
        }

        //Tc: O(m * n)
        //Sc: O(m + n)
    }

    public static void setZeroesInPlaceMarkerUsingFirstRowAndColumnAsFlags(int[][] matrix) {
        int m = matrix.length;      // ---- total rows
        int n = matrix[0].length;   // ---- total columns

        boolean firstRowZero = false;
        boolean firstColZero = false;

        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }

            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (firstRowZero){
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        if (firstColZero){
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }

        //Tc: O(m * n)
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