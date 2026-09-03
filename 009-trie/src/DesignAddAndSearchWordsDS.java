//leetCode #211

public class DesignAddAndSearchWordsDS {

    public static void main(String[] args) {

        WordDictionary wordDictionary = new WordDictionary();

        wordDictionary.addWord("kate");
        wordDictionary.addWord("john");
        wordDictionary.addWord("joker");
        wordDictionary.addWord("hello");

        System.out.println(wordDictionary.search("john"));
        System.out.println(wordDictionary.search(".a"));
        System.out.println(wordDictionary.search(".."));
        System.out.println(wordDictionary.search("..ker"));
        System.out.println(wordDictionary.search("he..o"));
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