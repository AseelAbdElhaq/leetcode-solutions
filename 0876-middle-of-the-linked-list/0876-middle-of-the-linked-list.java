class Solution {

    public ListNode middleNode(ListNode head) {

        int n = size(head);
        double half = 0.0;

        if (n % 2 == 0) {
            half = Math.round(n / 2.0) + 1;
        } else {
            half = Math.round(n / 2.0);
        }

        int c = 1;

        while (half != c) {
            head = head.next;
            ++c;
        }

        ListNode middle = head;

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }

        return middle;
    }

    public int size(ListNode head) {

        if (head == null) {
            return 0;
        }

        int c = 1;

        while (head.next != null) {
            ++c;
            head = head.next;
        }

        return c;
    }
}