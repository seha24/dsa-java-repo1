//leetCode #23

import java.util.PriorityQueue;

public class MergeKSortedlists {

    public static void main(String[] args) {

        ListNode head1 = new ListNode(1, new ListNode(2,new ListNode(3,new ListNode(14))));
        ListNode head2 = new ListNode(1,new ListNode(3,new ListNode(4,new ListNode(12))));
        ListNode head3 = new ListNode(4,new ListNode(8,new ListNode(9,new ListNode(10))));
        ListNode head4 = new ListNode(2,new ListNode(3,new ListNode(11,new ListNode(11))));

        ListNode[] listNodes = {head1,head2,head3,head4};
        printList(mergeKListsMinHeapPriorityQueueApproach(listNodes));

    }

    public static ListNode mergeKListsMinHeapPriorityQueueApproach(ListNode[] lists) {
        if(lists == null || lists.length == 0) {
            return null;
        }

        // ---- keep track of the smallest node among all list heads
        // (smallest value always at the root to efficiently retrieve it)
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b)-> a.val - b.val);

        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                minHeap.add(lists[i]);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (!minHeap.isEmpty()){
            ListNode minNode = minHeap.poll();

            current.next = minNode;
            current = current.next;

            if (minNode.next != null) {
                minHeap.offer(minNode.next);
            }
        }

        return dummy.next;

        //Tc: O(n log k)
        //Sc: O(k)
    }

    private static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");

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
