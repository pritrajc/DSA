public class basic {
    public static void display(node head){
        while (head != null){
            System.out.print(head.data+" ");
            head = head.next;
        }
    }
    public static void displayr(node head){
        if (head == null) return;
        System.out.print(head.data+" ");
        displayr(head.next);
    }
    public static class node{
        int data;
        node next;

        public node(int data){
           this.data= data;
       }
    }
    public static void main(String[] args) {
         node a = new node(2);
         node b = new node(3);
         node c = new node(4);
         node d= new node(7);
         node e = new node(9);
         // 2 3 4 7 9
         a.next =b;  // 2->3 4 7 9
         b.next =c;   // 2->3->4 7 9
         c.next =d;   // 2->3->4->7 9
         d.next=e;    // 2->3->4->7-> 9
        display(a);
        System.out.println();
        displayr(a);
    }
}
