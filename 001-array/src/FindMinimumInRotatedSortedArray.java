import java.util.Arrays;


/*

153. Find Minimum in Rotated Sorted Array
55.0%
Med.

704. Binary Search
61.2%
Easy

*/
public class FindMinimumInRotatedSortedArray {

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 6, 7};
        int[] array2 = {1, 2, 3, 4, -7, -6, 0};

        System.out.println(findMinLinearScanBruteForceApproach1(array1));

        System.out.println("------------------------------------------");
        System.out.println(findMinLinearScanBruteForceApproach2(array1));

        System.out.println("------------------------------------------");
        System.out.println(findMinBinarySearchApproach(array2));

    }

    public static int findMinLinearScanBruteForceApproach1(int[] nums) {
        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < minValue){
                minValue = nums[i];
            }
        }

        return minValue;
    }

    public static int findMinLinearScanBruteForceApproach2(int[] nums) {
        if (nums.length == 1) return nums[0];

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]){
                return nums[i + 1];
            }
        }

        return nums[0];
    }

    public static int findMinBinarySearchApproach(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right){

            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]){
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        //return nums[left];
        return nums[right];
    }
}
