public class ReverseLinkedList {
    // ListNode class
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Reverse linked list using iterative approach
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }

        return prev;
    }

    // Reverse linked list using recursive approach
    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;
    }

    // Helper function to create linked list from array
    public static ListNode createList(int[] arr) {
        if (arr.length == 0)
            return null;
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    // Helper function to print linked list
    public static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null)
                System.out.print(", ");
            head = head.next;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        // Test Case 1: [1,2,3,4,5] -> [5,4,3,2,1]
        int[] arr1 = { 1, 2, 3, 4, 5 };
        ListNode head1 = createList(arr1);
        System.out.print("Original list: ");
        printList(head1);

        head1 = reverseList(head1);
        System.out.print("Reversed list: ");
        printList(head1);

        // Test Case 2: Single element
        System.out.println("\n--- Single Element ---");
        int[] arr2 = { 10 };
        ListNode head2 = createList(arr2);
        System.out.print("Original list: ");
        printList(head2);
        head2 = reverseList(head2);
        System.out.print("Reversed list: ");
        printList(head2);

        // Test Case 3: Two elements
        System.out.println("\n--- Two Elements ---");
        int[] arr3 = { 7, 9 };
        ListNode head3 = createList(arr3);
        System.out.print("Original list: ");
        printList(head3);
        head3 = reverseList(head3);
        System.out.print("Reversed list: ");
        printList(head3);

        // Test Case 4: Recursive reverse
        System.out.println("\n--- Recursive Reverse ---");
        int[] arr4 = { 1, 2, 3 };
        ListNode head4 = createList(arr4);
        System.out.print("Original list: ");
        printList(head4);
        head4 = reverseListRecursive(head4);
        System.out.print("Reversed list (recursive): ");
        printList(head4);
    }
}
