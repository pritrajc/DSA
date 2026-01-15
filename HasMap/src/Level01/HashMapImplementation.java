package Level01;

import java.util.HashMap;
import java.util.Map;

public class HashMapImplementation {
    static void HashMapMethod(){
        Map<String,Integer> mp = new HashMap<>();

        mp.put("Akash", 21);
        mp.put("Yash", 16);
        mp.put("Lav", 17);
        mp.put("Rishika", 19);
        mp.put("Harry", 18);

        System.out.println(mp.get("Yash")); // 16
        System.out.println(mp.get("Rahul")); // null
        mp.put("Akash",25);
        System.out.println(mp.get("Akash")); // 25
        // removing
        System.out.println(mp.remove("Akash")); // 25
        System.out.println(mp.remove("Riya")); // null
        // cheaking if a key is in the HashMap
        System.out.println(mp.containsKey("Akash")); // false
        System.out.println(mp.containsKey("Yash")); // true
        // Adding a new entry only if a key doesn't exist already
        mp.putIfAbsent("Yashika",30); // will entre
        mp.putIfAbsent("Yash",33); // will not entre

        // get all the key in the hashmap
        System.out.println(mp.keySet());

        // get all the value in the hashmap
        System.out.println(mp.values());

        // get all the entries in the hashmap
        System.out.println(mp.entrySet());
        //  Traversing all entries of hashmap - multiple methods
        for (String key : mp.keySet()){
            System.out.printf("Age of %s is %d\n",key,mp.get(key));
        }
        System.out.println();
        // second method to print the key with value
        for (Map.Entry<String,Integer> e : mp.entrySet()){
            System.out.printf("Age od %s is %d\n", e.getKey(),e.getValue());
        }
        System.out.println();
        // thied method no required the data type that i previously mention (use var)
        for (var e : mp.entrySet()){
            System.out.printf("Age od %s is %d\n", e.getKey(),e.getValue());
        }
    }
    public static void main(String[] args) {
        HashMapMethod();
    }
}
