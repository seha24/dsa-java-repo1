//leetCode #206

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class ReverseLinkedList {
    public static void main(String[] args) {

        ListNode head1 = new ListNode(1,
                        new ListNode(2,
                        new ListNode(3,
                        new ListNode(4,
                        new ListNode(5)))));

        System.out.print("Original: ");
        printList(head1);

        ListNode reversedHead1 = reverseListPointerManipulationIterativeApproach(head1);


        System.out.print("Reversed: ");
        printList(reversedHead1);


        System.out.println("--------------------------------------");

        ListNode head2 = new ListNode(1,
                        new ListNode(2,
                        new ListNode(3,
                        new ListNode(4))));

        System.out.print("Original: ");
        printList(head2);

        ListNode reversedHead2 = reverseListPointerManipulationIterativeApproach(head2);


        System.out.print("Reversed: ");
        printList(reversedHead2);
    }

    private static ListNode reverseListRecursiveReversalApproach(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }

        return prev;

        //Tc: O(n)  : n is the number of nodes in the linkedList (because we visit the node once during the reversal process)
        //Sc: O(1)  : 1; because we are using a fix number of pointers
    }

    private static ListNode reverseListPointerManipulationIterativeApproach(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode reversedHead = reverseListRecursiveReversalApproach(head.next);

        head.next.next = head;
        head.next = null;

        return reversedHead;

        //Tc: O(n)
        //Sc: O(n); due to recursion stack; n recursive calls before the base case is reached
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