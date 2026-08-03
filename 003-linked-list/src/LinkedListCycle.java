//leetCode #141

import java.util.HashSet;
import java.util.Set;

public class LinkedListCycle {


    public static void main(String[] args) {

        ListNode head1 = new ListNode(1,
                            new ListNode(2,
                            new ListNode(3,
                            new ListNode(4,
                            new ListNode(5)))));

        ListNode head2 = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        ListNode node5 = new ListNode(5);

        head2.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node2;

        System.out.println(hasCycleBruteForceUsingHashSetApproach(head1));
        System.out.println(hasCycleBruteForceUsingHashSetApproach(head2));

        System.out.println("-------------------------------------------");
        System.out.println(hasCycleTortoiseAndHareFloydCycleDetectionAlgo(head1));
        System.out.println(hasCycleTortoiseAndHareFloydCycleDetectionAlgo(head2));

    }

    public static boolean hasCycleBruteForceUsingHashSetApproach(ListNode head) {
        Set<ListNode> visitedNodes = new HashSet<>();
        ListNode current = head;

        while (current != null) {

            if (visitedNodes.contains(current)){
                return true;
            }

            visitedNodes.add(current);

            current = current.next;
        }

        return false;

        //Tc: O(n) n is the number of nodes in the linkedList
        //Sc: O(n) we store each visited node in the HashSet
    }

    public static boolean hasCycleTortoiseAndHareFloydCycleDetectionAlgo(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;

        //Tc: O(n); n: number of nodes before the cycle begins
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