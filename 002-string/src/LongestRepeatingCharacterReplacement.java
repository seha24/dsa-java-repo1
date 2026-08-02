// leetCode #424

public class LongestRepeatingCharacterReplacement {

    public static void main(String[] args) {

        String str1 = "AABABBABBA";
        String str2 = "AAABBAAAAABAAB";

        System.out.println(characterReplacementSlidingWindowWithFrequencyArray(str1, 2));
        System.out.println(characterReplacementSlidingWindowWithFrequencyArray(str2, 2));

    }

    public static int characterReplacementSlidingWindowWithFrequencyArray(String s, int k) {

        int[] charFrequency = new int[26];
        int left = 0;
        int maxFrequency = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            int charIndex = currentChar - 'A';
            charFrequency[charIndex]++;

            maxFrequency = Math.max(maxFrequency, charFrequency[charIndex]);

            int windowLength = right - left + 1;
            int charToChange = windowLength - maxFrequency;

            while (charToChange > k) {
                char leftChar = s.charAt(left);
                int leftCharIndex = leftChar - 'A';
                charFrequency[leftCharIndex]--;

                left++;

                windowLength = right - left + 1;
                charToChange = windowLength - maxFrequency;
            }

            maxLength = Math.max(maxLength, windowLength);

        }

        return maxLength;

        //Tc: O(n)  n is the length of the string (each character is processed at most twice)
        //Sc: O(1)  we only use a fixed-size array of 26 elements regardless of the input size

    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc: O()
    //Sc: O()
*/
