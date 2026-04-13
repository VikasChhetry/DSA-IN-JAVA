package OOPS;

public class Student{
    String Name;
    String Location;
    String Post;
    String Comments;
    int age;
    int roll_no;
    private double percent;
    private char ERP;


    public Student(int age,String Name,String Location){
        this.Name =Name;
        this.age =age;
        this.Location =Location;
    }
    public Student(){

    }

    public char getERP() {
        return ERP;
    }
    public  double getPercent(){
        return percent;
    }
}
