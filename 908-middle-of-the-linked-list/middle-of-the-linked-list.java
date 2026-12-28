
class Solution {
    public ListNode middleNode(ListNode head) {
      ListNode fast=head;
      ListNode slow=head;
      while(fast != null && fast.next!= null){
        slow=slow.next;
        fast=fast.next.next;
      }
      return slow;
    //    int size=0; 
    //    ListNode temp=head;
    //    while(temp!=null){
    //     temp=temp.next;
    //     size++;
    //    }
    //    temp=head;
    //    for(int i=0;i<size/2;i++){
    //     temp=temp.next;
    //    }
    //  return  temp;
    }
}