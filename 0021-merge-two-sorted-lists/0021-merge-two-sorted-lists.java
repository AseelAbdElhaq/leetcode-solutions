class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        if (list1 == null && list2 == null) {
            return list1;
        }
        else if (list1 == null) {
            return list2;
        }
        else if (list2 == null) {
            return list1;
        }
        else {
            ListNode newList = null;
            ListNode tail = null;
            ListNode h1 = list1;
            ListNode h2 = list2;

            while (h1 != null && h2 != null) {

                if (h1.val < h2.val) {

                    if (newList == null) {
                        newList = new ListNode(h1.val);
                        tail = newList;
                        h1 = h1.next;
                    }
                    else {
                        tail.next = new ListNode(h1.val);
                        tail = tail.next;
                        h1 = h1.next;
                    }
                }

                else if (h2.val < h1.val) {

                    if (newList == null) {
                        newList = new ListNode(h2.val);
                        tail = newList;
                        h2 = h2.next;
                    }
                    else {
                        tail.next = new ListNode(h2.val);
                        tail = tail.next;
                        h2 = h2.next;
                    }
                }

                else {

                    if (newList == null) {
                        newList = new ListNode(h2.val);
                        tail = newList;

                        tail.next = new ListNode(h1.val);
                        tail = tail.next;

                        h1 = h1.next;
                        h2 = h2.next;
                    }
                    else {
                        tail.next = new ListNode(h2.val);
                        tail = tail.next;

                        tail.next = new ListNode(h1.val);
                        tail = tail.next;

                        h1 = h1.next;
                        h2 = h2.next;
                    }
                }
            }

            // Add remaining nodes from list2
            if (h1 == null) {
                while (h2 != null) {
                    tail.next = new ListNode(h2.val);
                    tail = tail.next;
                    h2 = h2.next;
                }
            }

            // Add remaining nodes from list1
            else if (h2 == null) {
                while (h1 != null) {
                    tail.next = new ListNode(h1.val);
                    tail = tail.next;
                    h1 = h1.next;
                }
            }

            return newList;
        }
    }
}