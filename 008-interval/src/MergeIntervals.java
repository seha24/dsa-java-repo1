//leetCode #56

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {

        int[][] intervals1 = {{5,6},{7,9},{8,10},{11,13},{14,20},{4,5},{15,18},{1,3},{2,4}};
        System.out.println(Arrays.deepToString((intervals1)));
        System.out.println(Arrays.deepToString(mergeInPlaceMergeWithNullMarking(intervals1)));


        int[][] intervals2 = {{5,6},{7,9},{8,10},{11,13},{14,20},{4,5},{15,18},{1,3},{2,4}};
        System.out.println(Arrays.deepToString(mergeStandardSortAndMergeApproach(intervals2)));
    }

    public static int[][] mergeStandardSortAndMergeApproach(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][];
        }

        Arrays.sort(intervals, (a,b ) -> Integer.compare(a[0], b[0]));
        //System.out.println("---- " + Arrays.deepToString(intervals) + " ----");

        List<int[]> mergedList = new ArrayList<>();
        mergedList.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {
            int[] currentInterval = intervals[i];

            //int prevEnd = mergedList.getLast()[1];
            int prevEnd = mergedList.get(mergedList.size() - 1)[1];

            int currentStart = currentInterval[0];
            int currentEnd = currentInterval[1];

            if (prevEnd >= currentStart) {
                mergedList.get(mergedList.size() - 1)[1] = Math.max(prevEnd, currentEnd);
            } else {
                mergedList.add(currentInterval);
            }
        }

        return mergedList.toArray(new int[mergedList.size()][]);

        //Tc: O(n log(n))
        //Sc: O(n)
    }

    public static int[][] mergeInPlaceMergeWithNullMarking(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][];
        }

        Arrays.sort(intervals, (a,b ) -> Integer.compare(a[0], b[0]));

        for (int i = 0; i < intervals.length - 1; i++) {
            if (intervals[i][1] >= intervals[i + 1][0]) {
                intervals[i + 1][0] = intervals[i][0];
                intervals[i + 1][1] = Math.max(intervals[i][1], intervals[i + 1][1]);
                intervals[i] = null;
            }
        }

        List<int[]> output = new ArrayList<>();
        for (var interval : intervals) {
            if (interval != null) {
                output.add(interval);
            }
        }

        return output.toArray(new int[output.size()][]);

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