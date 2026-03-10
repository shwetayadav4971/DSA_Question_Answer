public class FindMiddleNode {
    // ListNode class
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Find middle node using two-pointer approach
    // If two middle nodes, return second middle node
    public static ListNode findMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Find middle and return entire list from middle onwards
    public static ListNode findMiddleNode(ListNode head) {
        return findMiddle(head);
    }

    // Alternative: Find first middle if two middle nodes exist
    public static ListNode findFirstMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Get length of linked list
    public static int getLength(ListNode head) {
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        return length;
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

    // Print entire list up to length specified
    public static void printListFromLength(ListNode head, int length) {
        System.out.print("[");
        int count = 0;
        while (head != null && count < length) {
            System.out.print(head.val);
            if (head.next != null && count < length - 1)
                System.out.print(", ");
            head = head.next;
            count++;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        // Test Case 1: [1,2,3,4,5] -> Middle is [3,4,5]
        System.out.println("--- Test Case 1: Odd length [1,2,3,4,5] ---");
        int[] arr1 = { 1, 2, 3, 4, 5 };
        ListNode head1 = createList(arr1);
        System.out.print("Original list: ");
        printList(head1);

        ListNode middle1 = findMiddle(head1);
        System.out.print("Middle node onwards: ");
        printList(middle1);
        System.out.println("Middle node value: " + middle1.val);

        // Test Case 2: [1,2,3,4] -> Middle is [3,4] (even length)
        System.out.println("\n--- Test Case 2: Even length [1,2,3,4] ---");
        int[] arr2 = { 1, 2, 3, 4 };
        ListNode head2 = createList(arr2);
        System.out.print("Original list: ");
        printList(head2);

        ListNode middle2 = findMiddle(head2);
        System.out.print("Middle node onwards: ");
        printList(middle2);
        System.out.println("Middle node value: " + middle2.val);

        // Test Case 3: [1,2,3,4] -> First middle is [2,3,4]
        System.out.println("\n--- Test Case 3: Even length first middle [1,2,3,4] ---");
        int[] arr3 = { 1, 2, 3, 4 };
        ListNode head3 = createList(arr3);
        System.out.print("Original list: ");
        printList(head3);

        ListNode firstMiddle3 = findFirstMiddle(head3);
        System.out.print("First middle node onwards: ");
        printList(firstMiddle3);
        System.out.println("First middle node value: " + firstMiddle3.val);

        // Test Case 4: Single element
        System.out.println("\n--- Test Case 4: Single element [5] ---");
        int[] arr4 = { 5 };
        ListNode head4 = createList(arr4);
        System.out.print("Original list: ");
        printList(head4);

        ListNode middle4 = findMiddle(head4);
        System.out.print("Middle node onwards: ");
        printList(middle4);
        System.out.println("Middle node value: " + middle4.val);

        // Test Case 5: Two elements
        System.out.println("\n--- Test Case 5: Two elements [1,2] ---");
        int[] arr5 = { 1, 2 };
        ListNode head5 = createList(arr5);
        System.out.print("Original list: ");
        printList(head5);

        ListNode middle5 = findMiddle(head5);
        System.out.print("Middle node onwards: ");
        printList(middle5);
        System.out.println("Middle node value: " + middle5.val);

        // Test Case 6: Larger odd list [1,2,3,4,5,6,7]
        System.out.println("\n--- Test Case 6: Larger odd list [1,2,3,4,5,6,7] ---");
        int[] arr6 = { 1, 2, 3, 4, 5, 6, 7 };
        ListNode head6 = createList(arr6);
        System.out.print("Original list: ");
        printList(head6);

        ListNode middle6 = findMiddle(head6);
        System.out.print("Middle node onwards: ");
        printList(middle6);
        System.out.println("Middle node value: " + middle6.val);

        // Test Case 7: Larger even list [1,2,3,4,5,6]
        System.out.println("\n--- Test Case 7: Larger even list [1,2,3,4,5,6] ---");
        int[] arr7 = { 1, 2, 3, 4, 5, 6 };
        ListNode head7 = createList(arr7);
        System.out.print("Original list: ");
        printList(head7);

        ListNode middle7 = findMiddle(head7);
        System.out.print("Middle node onwards: ");
        printList(middle7);
        System.out.println("Middle node value: " + middle7.val);
    }
}
