//leetCode #21

public class MergeTwoSortedLists {

    public static void main(String[] args) {

        ListNode head1 = new ListNode(1,
                        new ListNode(2,
                        new ListNode(3,
                        new ListNode(4))));


        ListNode head2 = new ListNode(1,
                        new ListNode(3,
                        new ListNode(4,
                        new ListNode(6))));

        //printList(mergeTwoListsTwoPointersMergeIterativeApproach(head1,head2));
        printList(mergeTwoRecursiveMergeApproach(head1,head2));
    }

    public static ListNode mergeTwoListsTwoPointersMergeIterativeApproach(ListNode list1,
                                                                          ListNode list2) {

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val < list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;

        //Tc: O(n + m) n is number of nodes in list1 and m is number of nodes in list2
        //Sc: O(1) no extra space is used, just a fixed numbers of pointers are being used
    }


    public static ListNode mergeTwoRecursiveMergeApproach(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        if (list1.val <= list2.val) {
            list1.next = mergeTwoRecursiveMergeApproach(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoRecursiveMergeApproach(list1, list2.next);
            return list2;
        }

        //Tc: O(n + m)
        //Sc: O(n + m) due to the callstack created by the recursive calls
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