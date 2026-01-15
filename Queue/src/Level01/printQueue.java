package Level01;

import java.util.LinkedList;
import java.util.Queue;

public class printQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        Queue<Integer> qh = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        while (q.size()>0){
            System.out.print(q.peek()+" ");
            qh.add(q.remove());
        }
        while (qh.size()>0){
            q.add(qh.remove());
        }
    }
}
