// leetCode #49

import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args) {

        String[] strs1 = {"java","avaj","typescript","typesrcipt","a","","","typescritp"};

        System.out.println(Arrays.toString(new List[]{groupAnagramsHashMapWithSortedStringKeyApproach(strs1)}));
        System.out.println(Arrays.toString(new List[]{groupAnagramsHashMapWithFrequencyStringKeyApproach(strs1)}));
    }

    public static List<List<String>> groupAnagramsHashMapWithSortedStringKeyApproach(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String word = strs[i];

            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            String key = new String(chars);

            if (!anagramGroups.containsKey(key)) {
                anagramGroups.put(key,new ArrayList<>());
            }

            anagramGroups.get(key).add(word);
        }

        return new ArrayList<>(anagramGroups.values());

        //Tc: n * K logK (n is the number of strings and k logK is because sorting the strings)
        //Sc: n * k
    }

    public static List<List<String>> groupAnagramsHashMapWithFrequencyStringKeyApproach(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String str = strs[i];

            String key = getFrequencyString(str);

            if (!anagramGroups.containsKey(key)){
                anagramGroups.put(key, new ArrayList<>());
            }

            anagramGroups.get(key).add(str);
        }

        return new ArrayList<>(anagramGroups.values());

        //Tc:
        //Sc:
    }

    private static String getFrequencyString(String str) {
        int[] charFrequency = new int[26];

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int index = c - 'a';
            charFrequency[index]++;
        }

        StringBuilder frequencyStr = new StringBuilder();

        for (int i = 0; i < charFrequency.length; i++) {
            if (charFrequency[i] > 0){
                frequencyStr.append((char) ('a' + i)).append(charFrequency[i]);
            }
        }

        return frequencyStr.toString();
    }

}

/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc: n * K
    //Sc: n * K
*/
