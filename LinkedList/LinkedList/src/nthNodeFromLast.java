public class nthNodeFromLast {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }
    // more the one traversal
        public static Node nthNode(Node head, int n){
            int size =0;
            Node temp = head;
            while (temp!= null){
                size++;
                temp = temp.next;
            }
            int m = size-n+1;
            temp = head;
            for (int i = 1; i <=m-1 ; i++) {
                temp=temp.next;
            }
            return temp;
        }
//  in this method one traversal should to get the answer (time complexicity is less)
        public static Node nthNode2(Node head, int n){
            Node slow = head;
            Node fast = head;
            for (int i = 1; i <= n ; i++) {
                fast = fast.next;
            }
            while (fast != null){
                fast = fast.next;
                slow = slow.next;
            }
            return slow;
        }
        public static void display(Node head){
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        public static Node deleteNthFromEnd(Node head, int n){
            Node slow = head;
            Node fast = head;
            for (int i = 1; i <= n ; i++) {
                fast=fast.next;
            }
            if (fast == null){
                head = head.next;
                return head;
            }
            while (fast.next!=null){
                slow=slow.next;
                fast=fast.next;
            }
            slow.next=slow.next.next;
            return head;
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
//        100 12 13 4 5 10
        Node q = nthNode(a,3);
        System.out.println(q.data);

        Node q2 = nthNode2(a,3);
        System.out.println(q2.data);

//        display(a);
//        a = deleteNthFromEnd(a,3);
        display(a);
        a = deleteNthFromEnd(a,6); // this is delete the head o0f the linkedlist
        display(a);
    }
}
