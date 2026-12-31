
class Solution {
    public ListNode sortList(ListNode head) {
        if( head == null || head.next == null) return head;
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next !=null && fast.next.next !=null){
            slow=slow.next;
            fast=fast.next.next;
        }
       ListNode a= slow.next;
       slow.next=null;
       head= sortList(head);
       a= sortList(a);
    return   mergeTwoLists(head,a);
   }
    public ListNode mergeTwoLists(ListNode head, ListNode a) {
       ListNode i= head;
       ListNode j=a;
       ListNode dummy =new ListNode (-1);
       ListNode k=dummy;
       while(i != null && j!= null){
        if(i.val<=j.val){
            k.next=i;
            i=i.next;
              }
        else{
            k.next=j;
             j=j.next;
        }
   k=k.next;
       }
       if(i ==null) k.next=j;
       else {
        k.next=i;
       }
        return dummy.next;
    }
}
 
