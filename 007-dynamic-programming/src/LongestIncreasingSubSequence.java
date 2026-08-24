//leetCode #300

public class LongestIncreasingSubSequence {

    public static void main(String[] args) {
        int[] nums1 = {3,1,4,2,5};
        System.out.println(lengthOfLISBruteForceRecursion(nums1));
        System.out.println(lengthOfLISDynamicProgrammingTopDownMemoization(nums1));
        System.out.println(lengthOfLISDynamicProgrammingBottomUpTabulation(nums1));
    }

    public static int lengthOfLISDynamicProgrammingBottomUpTabulation(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }

        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        return maxLen;

        //Tc: O(n^2)
        //Sc: O(n)
    }

    public static int lengthOfLISDynamicProgrammingTopDownMemoization(int[] nums) {
        int[][] memo = new int[nums.length][nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j <= nums.length; j++) {
                memo[i][j] = -1;
            }
        }

        return helper(nums,0, -1, memo);

        //Tc: O(n^2)
        //Sc: O(n^2)
    }

    private static int helper(int[] nums, int index, int prevIndex, int[][] memo) {
        if (index == nums.length) {
            return 0;
        }

        if (memo[index][prevIndex + 1] != -1) {
            return memo[index][prevIndex + 1];
        }

        int skip = helper(nums, index + 1, prevIndex, memo);

        int include = 0;
        if (prevIndex == -1 || nums[index] > nums[prevIndex]) {
            include = 1 + helper(nums, index + 1, index, memo);
        }

        memo[index][prevIndex + 1] = Math.max(skip, include);

        return memo[index][prevIndex + 1];
    }

    public static int lengthOfLISBruteForceRecursion(int[] nums) {
        return helper(nums, 0, -1);

        //Tc: O(2^n)
        //Sc: O(n)
    }

    private static int helper(int[] nums, int index, int prevIndex) {
        if (index == nums.length) {
            return 0;
        }

        int skip = helper(nums, index + 1, prevIndex);

        int include = 0;
        if (prevIndex == -1 || nums[index] > nums[prevIndex]) {
            include = 1 + helper(nums, index + 1, index);
        }

        return Math.max(skip, include);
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