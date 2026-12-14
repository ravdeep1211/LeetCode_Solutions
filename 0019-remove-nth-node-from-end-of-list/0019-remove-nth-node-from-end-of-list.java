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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size= 0;
        ListNode tmp = head;
        while(tmp != null){
            tmp=tmp.next;
            size++;
        }
        if(n==size)return head.next;
        int op= size-n;
        ListNode o= head;
        for(int i=0;i<op-1;i++){
            o=o.next;
        }
        o.next=o.next.next;
        return head;
    }
}