package Array;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        //Print all elements
        System.out.println("Print all elements");
        Scanner sc = new Scanner(System.in);
        int [] a = {12,3,4,56,76,23};
        int l=a.length;
        for(int i=0;i<l;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println("\nor");
        // or
        for(int j : a){
            System.out.print(j+" ");
        }

        //Print elements in reverse
        System.out.println("\nPrint elements in reverse");
        for(int i=l-1;i>=0;i--){
            System.out.print(a[i]+" ");
        }
        System.out.println("\nPrint sum of all elements");
        //Print sum of all elements
        int sum=0;
        for(int i=0;i<l;i++){
            sum = sum+ a[i];

        }
        System.out.println(sum);

        //
        System.out.println("Print average");
        //Print average
        int avg = sum /l;
        System.out.println(avg);

        //Day 2
        //Search an element n
        int[]b ={12,34,56,3,2,1,7};
        int lb = b.length;
        System.out.println("Enter the element you want to search: ");
        int element = sc.nextInt();
        boolean found=false;
        for(int i=0;i<lb;i++){
            if(b[i]==element){
                found=true;
                break;
            }
        }

        if(found==true){
            System.out.println("Element Found");
        }
        else{
            System.out.println("Element Not found");
        }


        //Count occurrences
        System.out.println("Count occurrences");
        int[]c={2,2,4,5,7,2,3,4,1,7,3,4,5};
        int lc = c.length;
        System.out.println("Enter the element you want to know the count: ");
        int count_element = sc.nextInt();
        int count =0;
        for(int i =0;i<lc;i++){
            if(count_element ==c[i]){
                count++;
            }

        }
        System.out.println("Count occurred for element "+count_element+" is "+count);

        //First & last occurrence
        System.out.println("First & last occurrence");
        int []d={2,45,6,7,8};
        int ld =d.length;
        for(int i=0;i<ld;i++){
            if(i==0){
                System.out.println("First occurrence is "+d[i]);
            }
            if(i==ld-1){
                System.out.println("Last occurrence is "+d[i]);
            }

        }

        //Day 3
        //Smallest element
        System.out.println("Smallest element");
        int [] e ={3,4,5,634,23};
        int le = e.length;
        int smallest_element=e[2];
        for(int i=0;i<le;i++){
            if(smallest_element>=e[i]){
                smallest_element = e[i];
            }
        }

        System.out.println(smallest_element);
        //Largest element
        System.out.println("Largest element");
        int Largest_element =e[2];
        for(int i=0;i<le;i++){
            if(Largest_element <=e[i]){
                Largest_element = e[i];
            }
        }
        System.out.println(Largest_element);

        //Second smallest
        System.out.println("Second smallest");
        int [] f ={2,4,3,5,6};
        int lf  = f.length;
        for(int i =0 ;i<lf;i++){

        }



    }
}
