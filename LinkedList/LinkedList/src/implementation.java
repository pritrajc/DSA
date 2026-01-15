public class implementation {

    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
        }
    }

    public static class linkedList{
        Node head = null;
        Node tail = null;
        int size =0;
        void insertAtEnd(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;

            } else {
                tail.next = temp;

            }
            tail = temp;
            size++;
        }
        void insertAtHead(int val){
            Node temp = new Node(val);
            if (head == null){
                head=tail=temp;
            }else {
                temp.next = head;
                head = temp;
            }
            size++;
        }
        void insertAt(int index,int val){
            Node t = new Node(val);
            Node temp = head;
            if (index == size) {
                insertAtEnd(val);
                return;
            } else if (index == 0) {
                insertAtHead(val);
                return;
            }else if (index>size || index<0) {
                System.out.println("Wrong Index");
            }
            for (int i =1; i <= index-1; i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            size++;
        }
        int getAt(int idx){
            Node temp = head;
            for (int i = 1; i <=idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }
        void deleteAt(int idx){
            if (idx==0) head=head.next;
            Node temp = head;
            for (int i = 1; i<=idx-1;i++){
                temp=temp.next;
            }
            temp.next = temp.next.next;
            tail=temp;
            size--;
        }
        void display(){
            Node temp = head;
            while (temp!= null){
                System.out.print(temp.data+ " ");
                temp = temp.next;
            }
        }
//        int size(){
//            Node temp = head;
//            int count = 0;
//            while (temp!= null){
//                count++;
//                temp = temp.next;
//            }
//            return count;
//        }

    }
    public static void main(String[] args) {
        linkedList ll = new linkedList();

        ll.insertAtEnd(5);
        ll.insertAtEnd(6);
        ll.insertAtEnd(9);
        ll.insertAtHead(8);
       // ll.display();
        ll.insertAt(4,10);
        System.out.println();
       // ll.display();
        System.out.println();
        //System.out.println(ll.tail.data);
        ll.insertAt(0,100);
        ll.display();
        System.out.println();
        ll.deleteAt(4);
        ll.display();

    }
}
