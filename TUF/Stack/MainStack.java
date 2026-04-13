package TUF.Stack;

public class MainStack {
    public static void main(String[] args) {
        //MY own function for  //PUSH //POP // TOP==peek //SHOW
        StackFunction nums= new StackFunction();
        System.out.println(nums.isEmpty());
        nums.push(12);
        nums.push(90);
        nums.push(14);
        nums.push(45);
        nums.push(87);
        System.out.println(nums.isEmpty());
        nums.show();
        System.out.println("Element that has pop: "+ nums.pop());
        nums.show();
        System.out.println("Peek element is : "+nums.peek());
        nums.show();
        nums.push(76);
        nums.push(4);
        System.out.println(nums.isEmpty());
        System.out.println("Peek element is : "+nums.peek());
        nums.show();
    }
}
