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
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<ListNode> st=new Stack<>();

        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        ListNode tem=head;

        while(head!=null){
            st.push(head);
            head=head.next;
            if(st.size()==k){
                while(!st.isEmpty()){
                    temp.next=st.pop();
                    temp=temp.next;
                }
                tem=head;
            }
                
            
        }
        if(!st.isEmpty()){
          temp.next=tem;
        }
        else temp.next=null;
        return dummy.next;

        
    }
}