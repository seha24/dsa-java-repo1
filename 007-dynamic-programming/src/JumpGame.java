//leetCode #55

public class JumpGame {

    public static void main(String[] args) {
        int[] nums1 = {3,1,4,2,1,1,1,0,5};
        int[] nums2 = {3,1,4,0,5};

        System.out.println(canJumpDynamicProgrammingBottomUpTabulation(nums1));
        System.out.println(canJumpDynamicProgrammingBottomUpTabulation(nums2));
        System.out.println("------------------------------------------------");
        System.out.println(canJumpBackwardGreedyApproach(nums1));
        System.out.println(canJumpBackwardGreedyApproach(nums2));
    }

    public static boolean canJumpBackwardGreedyApproach(int[] nums) {
        int goal = nums.length - 1;

        for (int i = nums.length - 2; i >= 0 ; i--) {
            if (i + nums[i] >= goal) {
                goal = i;
            }
        }

        return goal == 0;

        //Tc: O(n)
        //Sc: O(1)
    }

    public static boolean canJumpDynamicProgrammingBottomUpTabulation(int[] nums) {
        int n = nums.length;
        boolean[] dp = new boolean[n];

        dp[0] = true;

        for (int i = 0; i < n; i++) {
            if (!dp[i]) {
                return false;
            }

            if(i + nums[i] >= n - 1) {
                return true;
            }

            for (int j = 1; j <= nums[i]; j++) {
                if ((i + j) < n) {
                    dp[i + j] = true;
                }
            }
        }

        return dp[n - 1];

        //Tc: O(n^2)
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