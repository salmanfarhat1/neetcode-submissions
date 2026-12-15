/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode leftNode = null;
        ListNode rightNode = null; 
        int counterLeft = 0; 
        int counterRight = 0; 
        ListNode prev = null; 
        ListNode cur = head;
        ListNode prevRight = null; 
        ListNode nextLeft = null; 
        for(int i = 1; i <= right; i++){
            if(i == left){
                leftNode = prev;
                nextLeft = cur; 
            }
            if(i == right){
                prevRight = cur;
                rightNode = cur.next; 
            }
            prev = cur; 
            cur = cur.next;
        }
        prevRight.next = null;
        if(leftNode == null){
            leftNode = new ListNode(-5000);
        }
        leftNode.next = reverse(nextLeft);
        nextLeft.next = rightNode; 
        if(leftNode.val == -5000)
            return leftNode.next; 
        return head;
    }
    public ListNode reverse(ListNode head){
        ListNode cur = head; 
        ListNode next = head;
        ListNode prev = null;

        while(cur != null){
            next = cur.next;
            cur.next = prev; 
            prev = cur; 
            cur = next;
        }
        return prev; 
    }
}

