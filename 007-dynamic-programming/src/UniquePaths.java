//leetCode #62

public class UniquePaths {

    public static void main(String[] args) {

        System.out.println(uniquePathsDynamicProgrammingBottomUpTabulation(3,3));
        System.out.println(uniquePathsDynamicProgrammingBottomUpTabulation(3,2));


        System.out.println("----------");
        System.out.println(uniquePathsMathematicalCombinatoric(3,3));
        System.out.println(uniquePathsMathematicalCombinatoric(3,2));
    }

    public static int uniquePathsMathematicalCombinatoric(int m, int n) {

        int totalMoves = m + n - 2;
        int k = Math.min((m - 1), (n - 1));

        long result = 1;

        for (int i = 0; i < k; i++) {
            result = result * (totalMoves - i) / (i + 1);
        }

        return (int) result;

        //Tc: O(min(m, n))
        //Sc: O(1)
    }

    public static int uniquePathsDynamicProgrammingBottomUpTabulation(int m, int n) {

        int[][] dp = new int[m][n];

        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }

        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[m - 1][n - 1];

        //Tc: O(m * n)
        //Sc: O(m * n)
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