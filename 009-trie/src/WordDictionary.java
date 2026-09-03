public class WordDictionary {
    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int index, TrieNode current) {
        if (current == null) {
            return false;
        }

        if (index == word.length()) {
            return current.isEndOfWord;
        }

        char ch = word.charAt(index);

        if (ch != '.') {
            return dfs(word, index + 1, current.children[ch - 'a']);
        }

        for (TrieNode child : current.children) {
            if (child != null && dfs(word, index + 1, child)) {
                return true;
            }
        }

        return false;

        //Tc: O(L)
        //Sc: O(L)

        //----------------

        //Tc: O(26^W * L)   W is the the number of wildcards, L is the word length
        //Sc: O(L)          recursion callstack
    }

    public void addWord(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEndOfWord = true;

        //Tc: O(L)  L: length
        //Sc: O(L)
    }

}
