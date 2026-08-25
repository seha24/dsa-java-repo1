//leetCode #57

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {

    public static void main(String[] args) {

        int[][] intervals1 = {{5,6},{7,9},{11,13},{14,20},{4,5},{15,18},{1,3},{2,4}};
        int[] newInterval1 = {10,17};
        System.out.println(Arrays.deepToString(insertBruteForce(intervals1, newInterval1)));


        int[][] intervals2 = {{1, 3}, {2, 4}, {4, 5}, {5, 6}, {7, 9}, {11, 13}, {15, 18}, {14, 20}};

        int[] newInterval2 = {10,17};
        System.out.println(Arrays.deepToString(insertGreedyLinearScanWithThreePhases(intervals2, newInterval2)));
    }

    public static int[][] insertGreedyLinearScanWithThreePhases(int[][] intervals, int[] newInterval)
    {

        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
           i++;
        }

        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int[][] insertBruteForce(int[][] intervals, int[] newInterval) {
        int[][] newIntervals = new int[intervals.length + 1][2];

        for (int i = 0; i < intervals.length; i++) {
            newIntervals[i] = intervals[i];
        }
        newIntervals[intervals.length] = newInterval;

        return MergeIntervals.mergeStandardSortAndMergeApproach(newIntervals);

        //Tc: O(n log(n))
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