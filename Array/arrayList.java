package Array;
import java.util.*;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list= new ArrayList<Integer>();
        Scanner sc = new Scanner(System.in);
        //add the element
        list.add(2);
        list.add(3);
        list.add(6);
        System.out.println(list);//[2, 3, 6]
        //get element
        int index = list.get(0);
        System.out.println(index); //2
        //insert element at the middle
        list.add(1,78);
        System.out.println(list); //[2, 78, 3, 6]
        //delete element
        list.remove(2);
        System.out.println(list);//[2, 78, 6]
        //size of the array
        int size=list.size();
        System.out.println(size);//3
        //loop input
        System.out.println("Enter the no. of element you want to add: ");
        int n= sc.nextInt();
        int []arr= new int[n];
        System.out.println("Enter the element: ");
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
            list.add(i);

        }
        System.out.println("ArraySize: "+list.size());
        System.out.println(list); //[2, 78, 6, 48, 45, 75, 86, 59]
        //sorting
        Collections.sort(list);
        System.out.println(list); //[2, 6, 15, 42, 68, 78]
        Collections.reverse(list);
        System.out.println(list); //[78, 68, 42, 15, 6, 2]


    }
}
