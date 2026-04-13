package LinkList;

public class Basic {
    //Using recursion
    public  static void displayr(Node head){
        if(head==null) return;
        displayr(head.next);
        System.out.print(head.data+" ");
    }
    //Using Simple form for displaying the Node LinkList
    public static void display(Node head){
        Node temp =head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    //length
    public static int length(Node head){
        int count =0;
        while (head!=null){
            count++;
            head=head.next;

        }
        return count;
    }
    public static class Node{
        int data;
        Node next;
        Node (int data){
            this.data=data;
        }


    }
    public static void main(String[] args) {
        Node a= new Node(5);
        Node b= new Node(4);
        Node c= new Node(3);
        Node d= new Node(2);
        Node e= new Node(1);
        Node f=new Node(10);
        //I want to link the data
            //lie: 5->4->3->2->1
        a.next=b;  //5->4 3 2 1  //storing the address of the b in a
        // lets connect the whole linklist
        b.next=c;
        c.next=d;
        d.next=e;
        System.out.println(a.next);  //LinkList.Basic$Node@8efb846
        System.out.println(b);       //LinkList.Basic$Node@8efb846
        System.out.println(a.next.data); // 4
        System.out.println(b.data);   // 4
        //Insertion
        a.next=f;
        f.next=b;
        System.out.println(a.next.data); // 10

        //Printing the Linklist
        /*System.out.println(a.next.data);
        System.out.println(f.next.data);
        System.out.println(e.next);
        System.out.println(a.data);
        System.out.println(a.next.data);
        System.out.println(a.next.next.data);
        System.out.println(a.next.next.next.data);
        System.out.println(a.next.next.next.next.data);
        System.out.println(a.next.next.next.next.next.data);*/

        //Using FOR Loop............
        Node temp=a;
//        for(int i=0;i<6;i++){
//            System.out.print(temp.data+" ");
//            temp=temp.next;
//        }
        System.out.println("// ");
        //Using While Loop
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;

        }
        System.out.println();

        display(a);
        System.out.println();
        displayr(a);
        System.out.println();

        // Printing the Lnegth Of the LinkList
        System.out.println(length(a));









    }
}
