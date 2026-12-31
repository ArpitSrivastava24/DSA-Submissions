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
    public void reorderList(ListNode head) {
        ListNode temp=head;
        ListNode fast=head;
        ListNode slow=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        //reverse the second half
        ListNode curr=slow.next;
        ListNode prev=null;
        
        while(curr!=null){
            ListNode temp3=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp3;
        }

        while(prev!=null){
            ListNode temp1=temp.next;
            temp.next=prev;
            ListNode temp2=prev.next;
            prev.next=temp1;
            temp=temp1;
            prev=temp2;
        }

        slow.next=null;

        
    }
}
