//leetCode #70

public class ClimbingStairs {

    public static void main(String[] args) {

        System.out.println(climbStairsDynamicProgrammingBottomUpTabulationApproach(3));
        System.out.println(climbStairsDynamicProgrammingBottomUpTabulationApproach(4));

        System.out.println("------------------------");
        System.out.println(climbStairsDynamicProgrammingBottomUpTabulationSpaceOptimizedApproach(3));
        System.out.println(climbStairsDynamicProgrammingBottomUpTabulationSpaceOptimizedApproach(4));

        System.out.println("------------------------");
        System.out.println(climbStairsDynamicProgrammingTopDownUsingMemoization(3));
        System.out.println(climbStairsDynamicProgrammingTopDownUsingMemoization(4));
    }

    public static int climbStairsDynamicProgrammingTopDownUsingMemoization(int n) {
        int[] memo = new int[n + 1];

        return climb(n, memo);
    }

    private static int climb(int n, int[] memo) {
        if (n <= 1) {
            return 1;
        }

        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = climb(n - 1, memo) + climb(n - 2, memo);

        return memo[n];

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int climbStairsBruteForceRecursionApproach(int n) {
        if (n <= 1) {
            return 1;
        }

        return climbStairsBruteForceRecursionApproach(n - 1) + climbStairsBruteForceRecursionApproach(n - 2);

        //Tc: O(2^n)
        //Sc: O(n)
    }


    public static int climbStairsDynamicProgrammingBottomUpTabulationSpaceOptimizedApproach(int n)
    {
        if (n <= 1) {
            return 1;
        }

        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;

        //Tc: O(n)
        //Sc: O(1)
    }

    public static int climbStairsDynamicProgrammingBottomUpTabulationApproach(int n) {
        if (n <= 1) {
            return 1;
        }

        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];

        //Tc: O(n)
        //Sc: O(n)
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