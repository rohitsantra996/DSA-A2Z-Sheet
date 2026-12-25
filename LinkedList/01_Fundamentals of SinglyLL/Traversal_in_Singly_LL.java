import java.util.*;

class ListNode {
    int data;
    ListNode next;

    ListNode() {
        data = 0;
        next = null;
    }

    ListNode(int x) {
        data = x;
        next = null;
    }

    ListNode(int x, ListNode next) {
        data = x;
        this.next = next;
    }
}

public class Traversal_in_Singly_LL {

    public static List<Integer> LLTraversal(ListNode head) {

        List<Integer> ans = new ArrayList<>();
        ListNode temp = head;

        while (temp != null) {
            ans.add(temp.data);
            temp = temp.next;
        }

        return ans;
    }

    public static void main(String[] args) {

        // Create Linked List: 5 → 4 → 3 → 1 → 0 → null
        ListNode head = new ListNode(5);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(1);
        head.next.next.next.next = new ListNode(0);

        System.out.println(LLTraversal(head));

        // Output: [5, 4, 3, 1, 0]
    }
}

// TC: O(N)
// SC: O(N)
// Auxiliary Space: O(1)