/*
    leetCode #33
*/

public class SearchInRotatedSortedArray {

    public static void main(String[] args) {

        int[] array1 = {6,7,8,9,0,1,2,3,4,5};
        System.out.println(searchBruteForceApproachSolution(array1,5));
        System.out.println("-------------");
        System.out.println(searchBruteForceApproachSolution(array1,10));

        System.out.println("-------------------------------------------------");
        System.out.println(searchModifiedBinarySearchSolution(array1,5));
        System.out.println("-------------");
        System.out.println(searchModifiedBinarySearchSolution(array1,10));

    }

    public static int searchBruteForceApproachSolution(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (target == nums[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int searchModifiedBinarySearchSolution(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right){

            int mid = left + (right - left) / 2;

            if (nums[mid] == target){
                return mid;
            }

            if (nums[left] <= nums[mid]){
                //left side is sorted
                if (nums[left] <= target && target < nums[mid]){
                    right = mid - 1;    //narrow the search to the left side
                } else {
                    // target is not on the left side
                    left = mid + 1; //narrow the search to the right side
                }
            } else {
                //left side is not sorted, right side is sorted,
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }


}


/*
    public static void main(String[] args) {}
    public static void method1() {}
*/