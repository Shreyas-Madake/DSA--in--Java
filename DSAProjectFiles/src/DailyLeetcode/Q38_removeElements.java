package DailyLeetcode;

public class Q38_removeElements {
    public ListNode removeElements(ListNode head, int val) {
        if(head==null) return null;
        ListNode temp=head;

        // if(head==null) return null;
        while(temp.next!=null){
            if(temp.next.val==val){
                temp.next=temp.next.next;
            }
            else{
                temp=temp.next;
            }
        }
        return (head.val == val) ? head.next : head;
    }
}
