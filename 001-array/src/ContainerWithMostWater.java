// leetCode #11

public class ContainerWithMostWater {

    public static void main(String[] args) {

        int[] array1 = {1, 9, 3, 4, 7, 4, 2, 6};
        System.out.println(maxAreaBruteForceApproach(array1));

        System.out.println("-------------------------------");
        System.out.println(maxAreaOptimizedTwoPointersApproach(array1));
    }

    public static int maxAreaBruteForceApproach(int[] height) {

        int maxWater = 0;

        int n = height.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int width = j - i;

                int minHeight = Math.min(height[i], height[j]);

                int currentArea = minHeight * width;

                maxWater = Math.max(maxWater, currentArea);
            }
        }

        return maxWater;
    }

    public static int maxAreaOptimizedTwoPointersApproach(int[] height) {
        int left = 0;
        int right = height.length - 1;

        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int currentArea = width * minHeight;

            maxWater = Math.max(maxWater, currentArea);

            if (height[left] < height[right]){
                left++;
            } else {
                right--;
            }
       }

        return maxWater;
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}
*/
