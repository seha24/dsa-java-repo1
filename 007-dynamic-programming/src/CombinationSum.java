//leetCode #39

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {

    public static void main(String[] args) {

        int[] candidates1 = {2,3,6,7};
        List<List<Integer>> result1 = combinationSumBacktrackingDFSDepthFirstSearchWithPruning(candidates1,7);
        System.out.println(result1);
    }

    public static List<List<Integer>> combinationSumBacktrackingDFSDepthFirstSearchWithPruning(int[] candidates,
                                                                                               int target)
    {
        List<List<Integer>> result = new ArrayList<>();

        backtrack(candidates, target, 0, new ArrayList<>(), result);

        return result;
    }

    private static void backtrack(int[] candidates,
                                  int target,
                                  int start,
                                  List<Integer> current,
                                  List<List<Integer>> result)
    {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (target < 0) {
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            current.add(candidates[i]);

            backtrack(candidates, target - candidates[i], i, current, result);

            current.remove(current.size() - 1);
        }

        //Tc: O(2^T)    T is the target value
        //Sc: O(T)       due to the recursion stack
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