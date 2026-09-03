//leetCode #435

import java.util.Arrays;

public class NonOverlappingIntervals {

    public static void main(String[] args) {

        int[][] intervals1= {{1,3},{2,8},{3,5},{1,6}};
        int[][] intervals2= {{1,3},{3,6},{6,9},{10,15}};
        System.out.println(eraseOverlapIntervals(intervals1));
        System.out.println(eraseOverlapIntervals(intervals2));
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return 0;
        }

        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int removals = 0;
        int prevEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            int currStart = intervals[i][0];
            int currEnd = intervals[i][1];

            if (prevEnd <= currStart) {
                prevEnd = currEnd;
            } else {
                removals++;
            }
        }

        return removals;

        //Tc: O(N logN)
        //Sc: O(1)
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