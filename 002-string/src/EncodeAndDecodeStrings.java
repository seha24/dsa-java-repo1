//leetCode #271

import java.util.ArrayList;
import java.util.List;

public class EncodeAndDecodeStrings {

    public static void main(String[] args) {

        List<String> strs = List.of("Do","leetCode","DSA","this","month");

        String str1 = encodeLengthPrefixWithDelimiterApproach(strs);
        System.out.println(str1);


        System.out.println("------------------");
        System.out.println(decodeLengthPrefixWithDelimiterApproach(str1));
    }

    public static String encodeLengthPrefixWithDelimiterApproach(List<String> strs) {

        StringBuilder encodedStr = new StringBuilder();
        for(String s : strs){
            encodedStr.append(s.length()).append('#').append(s);
        }
        return encodedStr.toString();

        //Tc: O(n)
        //Sc: O(n)
    }

    public static List<String> decodeLengthPrefixWithDelimiterApproach(String str) {

        List<String> decodedStrs = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = i;

            while (str.charAt(j) != '#') {
                j++;
            }

            int length = Integer.parseInt(str.substring(i,j));

            String word = str.substring((j + 1), (j + length + 1));

            decodedStrs.add(word);

            i = j + length + 1;
        }

        return decodedStrs;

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