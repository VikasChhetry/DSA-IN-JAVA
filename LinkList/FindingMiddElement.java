package LinkList;

import java.util.Scanner;

public class FindingMiddElement {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static class linkList{
        Node head =null;
        Node tail=null;
        int size=0;
        void insearting_Node(int val){
            Node num = new Node(val);
            if(head==null){
                head=num;
                tail=num;
            }
            else{
                tail.next=num;
                tail=num;
            }
            size++;
        }
        // deleting the node from the LinkList
//        Node temp=head;
//        void deleting_Node(int val){
//            Node temp=head;
//            for(int i=0;i<val-1;i++){
//                temp=temp.next;
//            }
//            temp.next=temp.next.next;
//            tail=temp;
//            size--;
//
//
//
//        }

        //Another Method
       /* public void deleteNode(Node node) {
            node.data= node.next.data;
            node.next=node.next.next;
        }

        // Deleting the Middile Element in the LinkList
        Node temp = head;*/

        /*void DeleteMiddleElement(){
            Node start =head;
            Node end=head;
            Node temp=head;
            int size=0;
            //Even
            //1>2>3>4>5>6 take the right value as the middle value
            while(temp!=null){
                size++;
                temp=temp.next;
            }
            int s = size;
            if(s%2==0){
                int place = s/2 +1;

                for(int i=0;i<place;i++){
                    start=start.next;

                }
                start.next=start.next.next;


            }

        }*/

        // Find the Nth Node From the LinkList
        int getAt(int nn){
            Node temp=head;

            for(int i=0;i<nn-1;i++){
                temp=temp.next;
            }
            return  temp.data;
        }
        // Find the Nth Node From the LinkList from the last
        int getAtLast(int mm){
            Node temp=head;
            int m = size-mm+1;

            for(int i=0;i<m-1;i++){
                temp=temp.next;
            }
            return  temp.data;

        }

        void display(){
            Node temp =head;
            while(temp!=null){
                System.out.println(temp.data+" ");
                temp=temp.next;
            }
        }


    }

    public static void main(String[] args) {
        linkList ll =new linkList();
//        Node a = new Node(2);
//        Node b =new Node(3);
//        Node c = new Node(5);
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the No. of Node Value you want to add: ");
        int n=sc.nextInt();
        System.out.print("Enter the Node Values: ");
        for(int i =0;i<n;i++){
            int val = sc.nextInt();
            ll.insearting_Node(val);
        }
        System.out.print("The Value is : ");
        ll.display();

        System.out.print("Deleting the Node Value: ");
//        ll.deleting_Node(3);
//        ll.deleteNode(ll.head.next.next);
//        ll.display();
//        System.out.println();
//        ll.DeleteMiddleElement();
//        ll.display();
        System.out.println("Enter the node Position you want :");
        int nn= sc.nextInt();
        int j =ll.getAt(nn);
        System.out.println("the ans is :"+ j);

        System.out.println("enter");
        int m=sc.nextInt();
        int f =ll.getAtLast(m);
        System.out.println("value : "+f);






    }
}
