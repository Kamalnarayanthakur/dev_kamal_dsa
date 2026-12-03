import java.util.Arrays;
import java.util.List;

public class LinkedListSplit {
    
      public List<ListNode> linkedListSplit(ListNode head) {
        ListNode oddDummy = new ListNode(0);
        ListNode evenDummy = new ListNode(0);

        ListNode oddTail = oddDummy;
        ListNode evenTail = evenDummy;

        ListNode curr = head;
        while (curr != null) {
            if (curr.val % 2 != 0) {
                oddTail.next = curr;
                oddTail = oddTail.next;
            } else {
                evenTail.next = curr;
                evenTail = evenTail.next;
            }
            curr = curr.next;
        }

        evenTail.next = null;
        oddTail.next = null;

        return Arrays.asList(oddDummy.next, evenDummy.next);
    }
}
}
