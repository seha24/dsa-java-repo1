//leetCode #253

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomsII {

    public static void main(String[] args) {

        int[][] intervals1= {{1,3},{2,8},{3,5},{1,6}};
        int[][] intervals2= {{1,3},{3,6},{6,9},{10,15}};

        System.out.println(minMeetingRoomsMinHeap(intervals1));
        System.out.println(minMeetingRoomsMinHeap(intervals2));
    }

    public static int minMeetingRoomsMinHeap(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < intervals.length; i++) {

            if (pq.size() == 0) {
                pq.add(intervals[i][1]);
            } else {
                if (pq.peek() > intervals[i][0]) {
                    pq.add(intervals[i][1]);
                } else {
                    pq.remove();
                    pq.add(intervals[i][1]);
                }
            }
        }

        return pq.size();

        //Tc: O(N LogN)
        //Sc: O(N)  worst case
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