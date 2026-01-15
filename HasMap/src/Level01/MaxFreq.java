package Level01;

import java.util.*;

public class MaxFreq {
    public static void main(String[] args) {
   int[] arr = {1,2,5,1,4,4,6,4,4,4,6,2};
        Map<Integer,Integer> freq = new HashMap<>();
        for (int ele : arr){
            if (!freq.containsKey(ele)){
                freq.put(ele,1);
            }
            else {
                freq.put(ele,freq.get(ele)+1);
            }
        }
        System.out.println("Frequency Map");
        System.out.println(freq.entrySet());

        int maxFreq =-1;
        int ansKey = -1;
//        for (var e : freq.entrySet()){
//            if (e.getValue() > maxFreq){
//                maxFreq = e.getValue();
//                ansKey = e.getKey();
//            }
//        }
        // second method to find max frequency of element
        for (var key : freq.keySet()){
            if (freq.get(key) > maxFreq){
                maxFreq = freq.get(key);
                ansKey = key;
            }
        }
        System.out.printf("%d has max frequency and it occurs %d times",ansKey,maxFreq);
    }
}
