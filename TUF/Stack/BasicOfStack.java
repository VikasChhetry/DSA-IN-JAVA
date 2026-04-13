package TUF.Stack;

import LinkList.Basic;

import java.util.Stack;

public class BasicOfStack {
    public static void main(String[] args) {
        //Stack declaration
        Stack<Integer> st = new Stack<>();
        System.out.println(st);
        //adding the element in the stack
        st.push(23);
        st.push(43);
        st.push(21);
        st.push(98);
        st.push(232);
        System.out.println(st.size());   // printing the size of the stack
        System.out.println(st);          // printing the element present in the stack [23, 43, 21, 98]
        st.pop();    //98
        System.out.println(st.peek());   // 21
        st.pop(); //21
        System.out.println(st.size());   // 2
    }




}
