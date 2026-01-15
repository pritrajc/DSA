import java.util.Stack;

public class PushAtBottom {
//    insert stack at bottom using recursion
    public static void InsertBottom(Stack<Integer> stack, int item){
        if (stack.isEmpty()){
            stack.push(item);
            return;
        }
        int top = stack.pop();
        InsertBottom(stack,item);
        stack.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        InsertBottom(st,10);
        System.out.println(st);

    }
}
