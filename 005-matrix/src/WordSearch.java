//leetCode #79

public class WordSearch {

    public static void main(String[] args) {

        char[][] matrix1 = {{'h','z','e'}, {'k','l','m'}, {'o','p','q'}};
        System.out.println(existBruteForceDepthFirstSearchDFSWithBacktrackingApproach(matrix1,"zlo"));
        System.out.println(existBruteForceDepthFirstSearchDFSWithBacktrackingApproach(matrix1,"zlpo"));
    }

    public static boolean existBruteForceDepthFirstSearchDFSWithBacktrackingApproach(char[][] board,
                                                                                     String word) {
        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, i, j, word, 0)){
                        return true;
                    }
                }
            }
        }
        return false;

        //Tc: O(m * n * 4^L)    L is the length oft the word and 4 is the possible search directions
        //Sc: O(L)              because of the recursion stack
    }

    private static boolean dfs(char[][] board, int i, int j, String word, int index) {
        if (index == word.length()) {
            return true;
        }

        if (i < 0   || j < 0
                    || i >= board.length
                    || j >= board[0].length
                    || board[i][j] != word.charAt(index))
        {
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        boolean found = dfs(board, i + 1, j, word, index + 1) ||
                        dfs(board,  i, j + 1, word, index + 1) ||
                        dfs(board, i - 1, j, word, index + 1) ||
                        dfs(board, i, j - 1, word, index + 1);

        board[i][j] = temp;

        return found;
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
