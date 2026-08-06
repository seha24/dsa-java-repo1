//leetCode #54

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SpiralMatrix {

    public static void main(String[] args) {

        int[][] matrix1 = {{1,2,3}, {4,5,6}, {7,8,9}};
        System.out.println(spiralOrderLayerByLayerTraversalUsingFourPointers(matrix1));

    }

    public static List<Integer> spiralOrderLayerByLayerTraversalUsingFourPointers(int[][] matrix) {
        List<Integer> output = new ArrayList<>();

        int rowBegin = 0;
        int rowEnd   = matrix.length - 1;
        int colBegin = 0;
        int colEnd   = matrix[0].length - 1;

        while (rowBegin <= rowEnd && colBegin <= colEnd) {

            for (int k = colBegin; k <= colEnd; k++) {
                output.add(matrix[rowBegin][k]);
            }
            rowBegin++;

            for (int k = rowBegin; k <= rowEnd; k++) {
                output.add(matrix[k][colEnd]);
            }
            colEnd--;

            if (rowBegin <= rowEnd) {
                for (int k = colEnd; k >= colBegin; k--) {
                    output.add(matrix[rowEnd][k]);
                }

                rowEnd--;
            }

            if (colBegin <= colEnd) {
                for (int k = rowEnd; k >= rowBegin; k--) {
                    output.add(matrix[k][colBegin]);
                }
                colBegin++;
            }
        }

        return output;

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