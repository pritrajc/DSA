import java.util.Stack;

public class ReverseStack {
    public static void pushAtBottom(Stack<Integer> st, int x){

        if (st.size()==0){
            st.push(x);
            return;
        }
        int top = st.pop();
        pushAtBottom(st,x);
        st.push(top);
    }
    public static void reverse(Stack<Integer> stack){
        if (stack.size()==1) return;
        int top = stack.pop();
        reverse(stack);

        pushAtBottom(stack,top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
//        Stack<Integer> rt = new Stack<>();
//        while (st.size()>0){
//            rt.push(st.pop());
//        }
//        Stack<Integer> temp = new Stack<>();
//        while (rt.size()>0){
//            temp.push(rt.pop());
//        }
//        while (temp.size()>0){
//            st.push(temp.pop());
//        }
//        System.out.println(st);
    }
}
