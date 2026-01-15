import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetInterfaceExample {

    public static void main(String[] args) {
       // HashSet<Integer> st = new HashSet<>(); // not be in order but unique element
      //  LinkedHashSet<Integer> st = new LinkedHashSet<>(); // in order and unique
        TreeSet<Integer> st = new TreeSet<>(); // shorted order and in unique form
        st.add(1);
        st.add(2);
        st.add(3);
        st.add(88);
        st.add(48);
        System.out.println(st); // 1 2 3
        st.add(1);
        st.add(2);
        System.out.println(st);
        st.remove(2);
        System.out.println(st.contains(2)); // false
        System.out.println(st.size()); // 2
    }
}
