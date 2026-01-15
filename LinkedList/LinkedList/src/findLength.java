public class findLength {

    static int length(node a){
        int count = 0;
        while (a!=null){
            count++;
            a = a.next;
        }
        return count;
    }

    public static class node{
        int data;
        node next;

        public node(int data) {
            this.data = data;
        }
    }



    public static void main(String[] args) {
        node a = new node(2);
        node b = new node(3);
        node c = new node(4);
        node d= new node(7);
        node e = new node(9);
        node f = new node(10);
        // 2 3 4 7 9
        a.next =b;  // 2->3 4 7 9
        b.next =c;   // 2->3->4 7 9
        c.next =d;   // 2->3->4->7 9
        d.next=e;
        e.next=f;
        System.out.println(length(a));
    }
}
