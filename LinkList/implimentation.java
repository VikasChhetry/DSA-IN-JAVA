package LinkList;

import Array.LinearSearch;

import java.util.LinkedList;

public class implimentation {
    public static class Node{
        int data;
        Node next;
        Node (int data){
            this.data=data;

        }
    }
    public static class LinkList{
        Node head = null;
        Node tail = null;
        int size=0;
        void insertAtEnd(int val){
            Node temp= new Node(val); //taking the head value
            if(head==null){
                head=temp;
            }
            else{
                tail.next=temp;

            }
            tail=temp;
            size++;


        }
        void insertAtBeginning(int val){
            Node temp = new Node(val);
            if(head==null){
                head=temp;


            }
            else{
                temp.next=head;
                head=temp;
            }
            tail=temp;
            size++;
        }
        void insertAtAnyPlace(int index,int val){
            Node P =new Node(val);
            Node temp =head;
            for(int i=0;i<index-1;i++){
                temp=temp.next;
            }
            P.next=temp.next;
            temp.next=P;
            size++;


        }
        void deleteAt(int idx){
            Node temp = head;
            for(int i =0;i<=idx-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            tail=temp;
            size--;

        }
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }

        }
        // for calculating size of the linklistx

//        int size(){
//            Node temp=head;
//            int count=0;
//            while(temp!=null){
//                count++;
//                temp=temp.next;
//            }
//            return count;
//
//
//
//        }
    }
    public static void main(String[] args) {
        LinkList ll= new LinkList();
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.display();
        System.out.println();
        System.out.println(ll.size);
        System.out.println("INSERT At Beginning");
        ll.insertAtBeginning(7);
        ll.display();
        ll.insertAtAnyPlace(1,86);
        ll.display();
        System.out.println("Deleting the node");
        ll.deleteAt(1);
        ll.display();


    }
}
