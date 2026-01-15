import java.util.Stack;

public class displayStack {
    public static void display(Stack<Integer> s){
        if (s.size()==0) return;
        int top = s.pop();
        System.out.print(top+" ");
        display(s);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        display(st);

//        System.out.println(st);

//        print the stack element by first bsic method
//        Stack<Integer> rt = new Stack<>();
//        while (st.size()>0){
//            rt.push(st.pop());
//        }
//        while (rt.size()>0){
//            int x = rt.pop();
//            System.out.print(x+" ");
//            st.push(x);
//        }
//        System.out.println(st);

//        this is the array method to print the element
        int n = st.size();
        int[] arr = new int[n];
        for (int i=n-1; i>=0; i--){
            arr[i]= st.pop();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
            st.push(arr[i]);
        }
    }
}
