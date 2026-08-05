//leetCode #143

public class ReorderList {

    public static void main(String[] args) {

        ListNode head1 = new ListNode(1); ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3); ListNode node3 = new ListNode(4);
        ListNode node4 = new ListNode(5); ListNode node5 = new ListNode(6);
        ListNode node6 = new ListNode(7); ListNode node7 = new ListNode(8);

        head1.next = node1; node1.next = node2; node2.next = node3;
        node3.next = node4; node4.next = node5; node5.next = node6;
        node6.next = node7;

        printList(reorderListSplitRevereAndMergeApproach(head1));
    }

    public static ListNode reorderListSplitRevereAndMergeApproach(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode first  = head;
        ListNode second = slow.next;
        slow.next = null;

        second = ReverseLinkedList.reverseListRecursiveReversalApproach(second);

        while (second != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;

            first.next = second;
            second.next = temp1;

            first = temp1;
            second = temp2;
        }

         return head;

        //Tc: O(n)
        //Sc: O(1)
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