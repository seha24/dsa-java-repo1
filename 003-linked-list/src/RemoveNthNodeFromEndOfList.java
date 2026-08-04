//leetCode #19

public class RemoveNthNodeFromEndOfList {

    public static void main(String[] args) {

        ListNode head1 = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        ListNode node3 = new ListNode(4);
        ListNode node4 = new ListNode(5);

        head1.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;

        printList(removeNthFromEndBruteForceApproach(head1,2));

        printList(removeNthFromEndTwoPointerFastSlowPointers(head1,3));

    }

    public static ListNode removeNthFromEndBruteForceApproach(ListNode head, int n) {

        int length = 0;
        ListNode current = head;

        while (current != null) {
            length++;
            current = current.next;
        }

        int positionFromStart = length - n;

        if (positionFromStart == 0) {
            return head.next;
        }

        current = head;
        for (int i = 0; i < positionFromStart - 1; i++) {
            current = current.next;
        }

        current.next = current.next.next;

        return head;

        //Tc: O(n)
        //Sc: O(1)
    }


    public static ListNode removeNthFromEndTwoPointerFastSlowPointers(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return dummy.next;

        //Tc: O(n) n numbers of nodes
        //Sc: O(1) only extra fixed space for the pointers and the dummy node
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