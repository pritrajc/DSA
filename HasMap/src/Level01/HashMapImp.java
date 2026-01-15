package Level01;

import java.util.LinkedList;

public class HashMapImp {

    static class MyHashMap<K, V>{
        public static final int DEFAULT_CAPACITY = 4;
        public static final float DEFAULT_LOAD_FACTOR = 0.75f;


        private class Node{
            K key;
            V value;
            Node(K key, V value){
                this.key=key;
                this.value=value;
            }
        }
        private int n;
        private LinkedList<Node> [] buckets;

        public int size(){ // return the number of entries in map
            return n;
        }
        public void put(K key, V value){ // insert update

        }
        public V get(K key){

        }

    }

    public static void main(String[] args) {

    }
}
