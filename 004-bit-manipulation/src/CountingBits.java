//leetCode #338

import java.util.Arrays;

public class CountingBits {

    public static void main(String[] args) {

        System.out.println(Arrays.toString(countBitsBruteForce(3)));
        System.out.println(Arrays.toString(countBitsBruteForce(10)));

        System.out.println("------------------");
        System.out.println(Arrays.toString(countBitsDynamicProgrammingWithBitManipulationVersion1(3)));
        System.out.println(Arrays.toString(countBitsDynamicProgrammingWithBitManipulationVersion1(10)));

        System.out.println("------------------");
        System.out.println(Arrays.toString(countBitsDynamicProgrammingWithBitManipulationVersion2(3)));
        System.out.println(Arrays.toString(countBitsDynamicProgrammingWithBitManipulationVersion2(10)));
    }

    public static int[] countBitsBruteForce(int n) {

        int[] ans = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            ans[i] = NumberOf1Bits.hammingWeightBrianKernighanAlgorithm(i);
        }

        return  ans;

        //Tc: O(n log n) -> O(n) ; because n <= 10^5
        //Sc: O(n)
    }

    public static int[] countBitsDynamicProgrammingWithBitManipulationVersion1(int n) {

        int[] ans = new int[n + 1];
        ans[0] = 0;

        for (int i = 1; i <= n; i++) {
            //f(i) = f(i / 2)               if i is even
            //f(i) = f(i / 2) + 1           if i is odd

            if (i % 2 == 0) {
                ans[i] = ans[i / 2];
            } else {
                ans[i] = ans[i / 2] + 1;
            }

        }

        return ans;
    }

    public static int[] countBitsDynamicProgrammingWithBitManipulationVersion2(int n) {

        int[] ans = new int[n + 1];
        ans[0] = 0;

        for (int i = 1; i <= n; i++) {
            //f(i) = f(i / 2)               if i is even
            //f(i) = f(i / 2) + 1           if i is odd

            if ((i & 1) == 0 ){
                ans[i] = ans[i >> 1];
            } else {
                ans[i] = ans[i >> 1] + 1;
            }
        }

        return ans;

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