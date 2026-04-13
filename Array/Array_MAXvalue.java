package Array;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Array_MAXvalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s= sc.nextInt();
        int arr[]=new int[s];
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();

        }
        //seeing the result
//        for(int i=0;i< arr.length;i++){
//            System.out.println(arr[i]+" ");
//
//        }
        //int arr[]={1,2,3,4,5}
        // int max=arr[0]  OR int max =0;
/*        int max=Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("First Largest Element: ");
        System.out.println(max);
        //second max
            //logic is take the minimum element for printing the largest element
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>smax && arr[i]!=max){  //means the arr[i] should not be same as the size of the first max
                smax=arr[i];
            }
        }
        System.out.println("Second Largest Element: ");
        System.out.println(smax);

        //FOR SMALLEST ELEMENT IN THE ARRAY
        System.out.println("Smallest Element in the Array: ");
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){  //means the arr[i] should not be same as the size of the first max
                min=arr[i];
            }
        }
        System.out.println(min);

    */
    boolean flag =false;
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            flag=true;
            max=arr[i];

        }
    }
    if(flag==false){
        System.out.println("Element not forud"+max);
    }
    else {
        System.out.println(max);
    }

    }
}
