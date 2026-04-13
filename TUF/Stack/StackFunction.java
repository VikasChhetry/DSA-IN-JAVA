package TUF.Stack;

//LIFO //PUSH //POP  // TOP
public class StackFunction {
    int []stack = new int[5];
    int top =0;
    public void push(int data){
        //how to check the stack is full
        if(top>=stack.length) System.out.println("Stack is Full");
        else{
            stack[top]=data;
            top++;
        }
    }
    public int pop(){
        int data=0;
        if(isEmpty()) System.out.println("stack is empty");
        else{
            top--;
            data = stack[top];
            stack[top] = 0;
        }
        return data;
    }
    public int peek(){
        int data;
        data = stack[top-1];
        return data;
    }
    public int size(){
        return top;
    }
    public boolean isEmpty(){
        boolean data;
        data = top<=0;

        return data;
    }
    //Print the stack
    public void show(){
        for(int n : stack){         /*for (int n : stack) is called an enhanced for loop (also known as a for-each loop) in Java.*/
        System.out.print(n+ " ");   /*🔍 What it means -> for(int i =0 ; i <stack.length;i++)*/
        }                           /*stack is an array → int[]*/
        System.out.println();         /*int n → ek temporary variable hai jo har element ko store kare ga one-by-one*/
    }

}
