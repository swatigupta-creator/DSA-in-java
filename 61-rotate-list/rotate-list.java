
class Solution {
    public int length(ListNode head){
         int len=0;
        ListNode t=head;
        while(t !=null){
            t=t.next;
            len++;
        }
        return len;
    }
    public ListNode rotateRight(ListNode head, int k) {
       
        if(head == null || head.next == null ) return head;
      int n=length(head);
      k%=n;
 if(k==0) return head;
      ListNode slow=head;
      ListNode fast=head;  
      for(int i=0;i<k;i++){
        fast=fast.next;
      }
      while(fast.next != null){
        slow=slow.next;
        fast=fast.next;
      }
  ListNode a= slow.next;
      slow.next=null;
      ListNode temp=a;
      while(temp.next != null){
         temp=temp.next;
      }
        temp.next=head;
        return a;
    }
}