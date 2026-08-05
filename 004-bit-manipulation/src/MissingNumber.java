//leetCode #268

public class MissingNumber {

    public static void main(String[] args) {

        int[] nums1 = {0,9,5,7,6,4,2,3,1};

        System.out.println(missingNumberBruteForceLinearSearch(nums1));
        System.out.println(missingNumberGaussianSummationFormula(nums1));
        System.out.println(missingNumberXORMethod(nums1));
    }

    public static int missingNumberBruteForceLinearSearch(int[] nums ) {

        int n  = nums.length;

        for (int i = 0; i <= n; i++) {
            boolean found = false;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return i;
            }
        }

        return -1;

        //Tc: O(n * n)
        //Sc: O(1)
    }

    public static int missingNumberGaussianSummationFormula(int[] nums ) {
        int n = nums.length;

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int i = 0; i < n; i++) {
            actualSum = actualSum + nums[i];
        }

        return expectedSum - actualSum;

        //Tc: O(n)
        //Sc: O(1)
    }

    public static int missingNumberXORMethod(int[] nums ) {
        int n = nums.length;

        int xorExpected = 0;
        for (int i = 0; i <= n; i++) {
            xorExpected = xorExpected ^ i;
        }

        int xorActual = 0;
        for (int i = 0; i < n; i++) {
            xorActual = xorActual ^ nums[i];
        }

        return xorExpected ^ xorActual;

        //Tc: O(n)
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
