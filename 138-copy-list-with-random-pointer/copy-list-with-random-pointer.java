/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node temp=head;
        while(temp!=null){
            Node copyN=new Node(temp.val);
            copyN.next=temp.next;
            temp.next=copyN;
            temp=temp.next.next;
        }
        temp=head;
        while(temp!=null){
             Node copyN=temp.next;
            if(temp.random!=null){
            copyN.random=temp.random.next;}
            else{
                copyN.random=null;
            }
            temp=temp.next.next;
        }
        Node dummy=new Node(-1);
        Node tempD=dummy;
        temp=head;
        while(temp!=null){
            tempD.next=temp.next;
            temp.next=temp.next.next;
            tempD=tempD.next;
            temp=temp.next;
        }
        
        return dummy.next;
    }
}
    