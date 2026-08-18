
//leetCode #198

public class HouseRobberI {

    public static void main(String[] args) {

        int[] houses = {1,2,3,1};
        System.out.println(robBruteForceRecursionApproach(houses));

        System.out.println();
        System.out.println(robDynamicProgrammingTopDownMemoization(houses));

        System.out.println();
        System.out.println(robDynamicProgrammingBottomUpTabulation(houses));

        System.out.println();
        System.out.println(robDynamicProgrammingBottomUpTabulationSpaceOptimised(houses));

    }

    public static int robDynamicProgrammingBottomUpTabulationSpaceOptimised(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return nums[0];
        }

        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;

        //Tc: O(n)
        //Sc: O(1)
    }

    public static int robDynamicProgrammingBottomUpTabulation(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return nums[0];
        }

        int[] dp = new int[nums.length];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        return dp[nums.length - 1];

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int robDynamicProgrammingTopDownMemoization(int[] nums) {
        Integer[] memo = new Integer[nums.length];
        return robFrom(nums,0, memo);

        //Tc: O(n)
        //Sc: O(n)
    }

    private static int robFrom(int[] nums, int i, Integer[] memo) {
        if (i >= nums.length) {
            return 0;
        }

        if (memo[i] != null) {
            return memo[i];
        }

        int rob = nums[i] + robFrom(nums, i + 2);
        int skip = robFrom(nums, i + 1);

        return memo[i] = Math.max(rob, skip);
    }

    public static int robBruteForceRecursionApproach(int[] nums) {
        return robFrom(nums, 0);

        //Tc: O(2^n)
        //Sc: O(n)
    }

    private static int robFrom(int[] nums, int i) {

        if (i >= nums.length) {
            return 0;
        }

        int rob = nums[i] + robFrom(nums, i + 2);

        int skip = robFrom(nums, i + 1);

        return Math.max(rob, skip);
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