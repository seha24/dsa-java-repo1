//leetCode #252

import java.util.Arrays;

public class MeetingRoomI {

    public static void main(String[] args) {

        int[][] intervals1= {{5,10},{10,15},{9,20},{25,30}};
        int[][] intervals2= {{5,10},{10,15},{15,20},{25,30}};

        System.out.println(canAttendMeetingsSortingWithLinearScan(intervals1));
        System.out.println(canAttendMeetingsSortingWithLinearScan(intervals2));

    }

    public static boolean canAttendMeetingsSortingWithLinearScan(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        System.out.println(Arrays.deepToString(intervals));

        for (int i = 0; i < intervals.length - 1; i++) {
            if (intervals[i][1] > intervals[i + 1][0]) {
                return false;
            }
        }

        return true;

        //Tc: O(N logN) because the sorting take that time
        //Sc: O(1)      constant amount of extra space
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