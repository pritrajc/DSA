import java.util.Scanner;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class balanceBrackets {
    public static boolean isBalanced(String s){
        Stack<Character> st = new Stack<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '('){
                st.push(ch);
            }
            else {
                if (st.size() == 0) return false;
                if (ch == ')') st.pop();
            }
        }
        if (st.size() > 0) return false;
        else return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre bracket: ");
        String str = sc.nextLine();
        System.out.println(isBalanced(str));
    }
}