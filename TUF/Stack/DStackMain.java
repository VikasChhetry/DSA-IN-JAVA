package TUF.Stack;

public class DStackMain {
    public static void main(String[] args) {
        DynamicStackFunction nums = new DynamicStackFunction();
        nums.push(12);
        nums.show();
        nums.push(90);
        nums.show();
        nums.push(14);
        nums.show();
        nums.push(45);
        nums.show();
        nums.push(87);
        nums.show();
        //POP
        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
    }
}
