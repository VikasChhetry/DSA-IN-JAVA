package Array;

import java.sql.SQLOutput;
import java.util.Scanner;
// Finding the X ELEMENT in THE ARRAY........
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array: ");
        int s = sc.nextInt();
        int arr[] = new int[s];
        System.out.println("Enter the value of the ARRAY: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();

        }
        /*
        System.out.println("Enter the Element that you have to find: ");
        int n= sc.nextInt();
        boolean found=false;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==n){
                found=true;

            }

        }
        if(found==false){
            System.out.println("Nahi Mila: ");
        }
        else{
            System.out.println("Mil gaya");
        }
        */
// Count the number of elements in given array greater than a given number x.
        System.out.println("PASS the element: ");
        int x =sc.nextInt();
        int count=0;
        for(int i=0;i<arr.length;i++){

            if(arr[i]>x){
                count++;
            }
        }
        System.out.println(count);

    }
}
