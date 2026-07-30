// leetCode #152

public class MaximumProductSubArray {

    public static void main(String[] args) {

        int[] array1 = {1, 9, 3, -4, 7, 1, 0, 6};
        System.out.println(maxProductBruteForceApproach(array1));

        System.out.println("------------");
        System.out.println(maxProductKadaneAlgoDynamicProgTrackMinMaxProducts(array1));

    }

    public static int maxProductBruteForceApproach(int[] nums) {
        int n = nums.length;
        int maxProduct = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            int currentProduct = 1;

            for (int j = i; j < n; j++) {
                currentProduct = currentProduct * nums[j];

                maxProduct = Math.max(maxProduct, currentProduct);
            }
        }
        return maxProduct;

        //Tc: n * n
        //Sc: 1
    }

    public static int maxProductKadaneAlgoDynamicProgTrackMinMaxProducts(int[] nums) {
        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];

            int tempMax = Math.max(current,
                                    Math.max(maxEndingHere * current, minEndingHere * current));

            int tempMin = Math.min(current,
                    Math.min(maxEndingHere * current, minEndingHere * current));

            maxEndingHere = tempMax;
            minEndingHere = tempMin;

            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;

        //Tc: n
        //Sc: 1
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/