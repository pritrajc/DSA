import java.util.Stack;

public class BasicOfStack {

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(23);
        st.push(90);
        st.push(5);
        st.push(39);
        st.pop();
        System.out.println(st.peek());
        System.out.println(st);
    }
}
