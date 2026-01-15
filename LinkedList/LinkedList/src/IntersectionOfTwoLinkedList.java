public class IntersectionOfTwoLinkedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static Node Intersect(Node head1, Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        int s1= size(head1);
        int s2 = size(head2);
        if (s1 > s2){
            for (int i = 1; i <=(s1-s2) ; i++) {
                temp1=temp1.next;
            }
        }else {
            for (int i = 1; i <=(s2-s1) ; i++) {
                temp2=temp2.next;
            }
        }
        while (temp1!= temp2){
            temp1=temp1.next;
            temp2=temp2.next;
        }
        return temp1;
    }

    public static int size(Node head){
        Node temp = head;
        int count =0;
        while (temp!=null){
            count++;
            temp=temp.next;
        }
        count;
    }
    public static void main(String[] args) {

        Node a = new Node(100);
        Node b = new Node(12);
        Node c = new Node(13);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(10);
        a.next = b;
        b.next = c;
        c.next =d;
        d.next = e;
        e.next = f;
    }
}
