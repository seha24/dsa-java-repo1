//leetCode #208

public class ImplementTriePrefixTree {

    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("kate");
        trie.insert("john");
        trie.insert("joker");
        trie.insert("hello");

        System.out.println(trie.search("john"));
        System.out.println(trie.search("ka"));
        System.out.println(trie.startsWith("ka"));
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