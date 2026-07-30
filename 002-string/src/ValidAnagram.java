
// leetCode # 242

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

    public static void main(String[] args) {

        System.out.println(isAnagramBruteForce("anagram","margana"));
        System.out.println(isAnagramBruteForce("anagram","markana"));

        System.out.println("---------");
        System.out.println(isAnagramFrequencyCountWithHashMapApproach("anagram","margana"));

        System.out.println("---------");
        System.out.println(isAnagramFrequencyCountWithCharacterArrayApproach("anagram","margana"));

    }

    public static boolean isAnagramBruteForce(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }

        char[] sArray = s.toLowerCase().toCharArray();
        char[] tArray = t.toLowerCase().toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray, tArray);

        //Tc: n log n   (because of the sorting steps)
        //Sc: n         (because we create characters arrays to hold characters of both strings)

    }

    public static boolean isAnagramFrequencyCountWithHashMapApproach(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> charFrequency = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character currentCharacter = s.charAt(i);
            charFrequency.put(currentCharacter,
                                charFrequency.getOrDefault(currentCharacter,0) + 1);

        }

        for (int i = 0; i < t.length(); i++) {
            Character currentCharacter = t.charAt(i);
            charFrequency.put(currentCharacter,
                    charFrequency.getOrDefault(currentCharacter,0) + -1);
        }

        for (var entry : charFrequency.entrySet()){
            Integer value = entry.getValue();
            if (value != 0){
                return false;
            }
        }

        return true;

        //Tc: n     (n is the length of the string)
        //Sc: n     (worst case is n, store all unique characters in the hashmap)
    }


    public static boolean isAnagramFrequencyCountWithCharacterArrayApproach(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);

            int sIndex = sChar - 'a';
            int tIndex = tChar - 'a';

            count[sIndex]++;
            count[tIndex]--;
        }

        for (int i = 0; i < count.length; i++) {
            if (count[i] != 0) {
                return false;
            }
        }

        return true;

        //Tc: n
        //Sc: 1 (because we used a fixed size array)
    }

}

/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/