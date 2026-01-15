package Level01;

import java.util.Queue;

public class arrayImplementation {
    public static class queueA{
        int f =-1;
        int r =-1;
        int size = 0;
        int[] arr = new int[5];
        public void add(int val){
            if (r== arr.length-1){
                System.out.println("Queue is full!");
                return;
            }
            if (f==-1) f=r=0;
            else {
                arr[++r]=val;
            }
        }
        public int remove(){
            f++;
            return arr[f-1];
        }
    }
    public static void main(String[] args) {

    }
}
