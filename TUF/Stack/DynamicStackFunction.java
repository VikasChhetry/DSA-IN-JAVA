package TUF.Stack;

public class DynamicStackFunction {
    int capacity = 2;
    int []stack = new int[capacity];
    int top =0;
    public void push(int data){
        if(size()==capacity) expand();

        stack[top]=data;
        top++;

    }
    private void expand(){
        int length = size();
        int []newStack=new int[capacity*2];
        System.arraycopy(stack,0,newStack,0,length);
        stack =newStack;
        capacity =capacity*2;


    }
    private void Srink(){
        int length = size();
        if(length<=(capacity/2)/2){
            capacity =capacity/2;
        }
        int []newStack = new int[capacity];
        System.arraycopy(stack,0,newStack,0,length);
        stack = newStack;
    }
    public int pop(){
        int data=0;
        if(isEmpty()) System.out.println("stack is empty");
        else{
            top--;
            data = stack[top];
            stack[top] = 0;
            Srink();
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
            /*stack is an array → int[]*/
            /*int n → ek temporary variable hai jo har element ko store kare ga one-by-one*/
        }
        System.out.println();
    }
}
