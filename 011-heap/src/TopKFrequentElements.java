//leetCode #347

import java.util.*;

public class TopKFrequentElements {

    public static void main(String[] args) {

        int[] nums1 = {1,2,1,2,1,2,1,2,3,6,6,7,7,7,7,3,1,1,1,1,2,2,2,3};
        System.out.println(Arrays.toString(topKFrequentBruteForceApproach(nums1, 3)));
        System.out.println(Arrays.toString(topKFrequentMinHeapApproach(nums1, 3)));
        System.out.println(Arrays.toString(topKFrequentBucketSortApproach(nums1, 3)));
    }

    public static int[] topKFrequentBucketSortApproach(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            frequencyMap.put(num, frequencyMap.getOrDefault(num,0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];

        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Integer,Integer> entry : frequencyMap.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();

            buckets[frequency].add(num);

        }

        int[] result = new int[k];
        int index = 0;

        for (int i = buckets.length - 1; i >= 0  && index < k; i--) {
            for (int j = 0; j < buckets[i].size(); j++) {
                result[index++] = buckets[i].get(j);
                if (index == k) {
                    break;
                }
            }
        }

        return result;

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int[] topKFrequentMinHeapApproach(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            frequencyMap.put(nums[i], frequencyMap.getOrDefault(nums[i],0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
                (a,b) -> a.getValue() - b.getValue()
        );

        for (Map.Entry<Integer,Integer> entry : frequencyMap.entrySet()) {
            minHeap.offer(entry);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll().getKey();
        }

        return result;

        //Tc: O(n  log k)       heap operation takes log k time, since the heap size is limited to k
        //Sc: O(n)
    }


    public static int[] topKFrequentBruteForceApproach(int[] nums, int k) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num,0) + 1);
        }

        List<Integer> uniqueElements = new ArrayList<>(frequencyMap.keySet());

        uniqueElements.sort((a,b) -> frequencyMap.get(b) - frequencyMap.get(a));

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = uniqueElements.get(i);
        }

        return result;

        //Tc: O(n log n)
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