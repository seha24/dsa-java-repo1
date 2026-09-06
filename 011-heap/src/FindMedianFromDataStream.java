//leetCode #295

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class FindMedianFromDataStream {

    public static void main(String[] args) {

        MedianFinder finder = new MedianFinder();
        int[] dataStream = {5, 15, 1, 3, 2, 8};

        Arrays.stream(dataStream).forEach(num -> {
            finder.addNum(num);
            System.out.println("Added: " + num + " | Current Median: " + finder.findMedianTwoHeaps());
        });

        //Tc: O(log n)
        //Sc: O(n)
    }

    static class MedianFinder{
        private PriorityQueue<Integer> smallHalf;
        private PriorityQueue<Integer> largeHalf;

        public MedianFinder() {
            smallHalf = new PriorityQueue<>(Collections.reverseOrder());
            largeHalf = new PriorityQueue<>();
        }

        public void addNum(int num){
            if (smallHalf.isEmpty() || num <= smallHalf.peek()) {
                smallHalf.offer(num);
            } else {
                largeHalf.offer(num);
            }

            if (smallHalf.size() > largeHalf.size() + 1) {
                largeHalf.offer(smallHalf.poll());
            } else if (largeHalf.size() > smallHalf.size()) {
                smallHalf.offer(largeHalf.poll());
            }

            //Tc: O(log n)
            //Sc: O(n)
        }

        public double findMedianTwoHeaps(){
            if (smallHalf.size() > largeHalf.size()) {
                return smallHalf.peek();
            } else {
                return (smallHalf.peek() + largeHalf.peek()) /2.0;
            }

            //Tc: O(1)
            //Sc: O(n)
        }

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