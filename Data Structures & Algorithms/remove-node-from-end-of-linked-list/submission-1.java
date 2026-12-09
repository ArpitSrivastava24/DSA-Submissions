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
        ListNode temp=head;
        int size=0;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        if(size==1) return null;
        temp=head;
        size=size-n+1;
        if(size==1){
            head=head.next;
        }
        while(size-->2){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}
