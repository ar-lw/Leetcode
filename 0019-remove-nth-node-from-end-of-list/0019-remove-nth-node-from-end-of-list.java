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
        int c=0;
        int count=0;
        ListNode curr=head;
        while(curr!=null){
            curr=curr.next;
            count++;
        }
        curr=head;
        n=count-n;
        ListNode node=new ListNode();
        ListNode dummy=node;
        while(c<n){
            node.next=curr;
            node=node.next;
            curr=curr.next;
            c++;

        }
        node.next=curr.next;
        return dummy.next;
    }
}