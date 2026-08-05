//leetCode #191

public class NumberOf1Bits {

    public static void main(String[] args) {

        System.out.println(hammingWeightBruteForce(127));
        System.out.println(hammingWeightBruteForce(128));

        System.out.println("-----------------");
        System.out.println(hammingWeightAlternativeBruteForce(254));
        System.out.println(hammingWeightAlternativeBruteForce(987));

        System.out.println("-----------------");
        System.out.println(hammingWeightBrianKernighanAlgorithm(1537));
        System.out.println(hammingWeightBrianKernighanAlgorithm(444));
    }

    public static int hammingWeightBruteForce(int n) {

        System.out.println(Integer.toBinaryString(n));
        String binaryStr = String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');

        int count = 0;

        for (int i = 0; i < 32; i++) {
            if (binaryStr.charAt(i) == '1') {
                count++;
            }
        }

        return count;

        //Tc: O(1) because we are always iterating 32 times
        //Sc: O(1)
    }

    public static int hammingWeightAlternativeBruteForce(int n) {
        int count = 0;

        while (n != 0) {

            if ((n & 1) == 1) {
                count++;
            }

            n = n >>> 1;
        }

        return count;

        //Tc: O(1)
        //Sc: O(1)
    }

    public static int hammingWeightBrianKernighanAlgorithm(int n) {

        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;

        //Tc: O(1)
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