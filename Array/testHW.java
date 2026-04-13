package Array;

import java.util.Scanner;
import java.util.Arrays;
public class testHW {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the size of the Array: ");
//        int s = sc.nextInt();
//        int arr[] = new int[s];
//        System.out.println("Enter the value of the ARRAY: ");
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//
//        }
        int [] s = {3,7,3,-7,8};
        int x= s.length;
        for (int i = 0; i < s.length; i++){
            System.out.print(s[i]+" ");
        }
        System.out.println();
        for (int i = 0; i < s.length; i++){
            if(i%2!=0) System.out.println(s[i]*2);
            if(i %2 == 0&i>1||i==0) System.out.println(s[i]+10);

        }
        System.out.println();
        Arrays.sort(s);
        print(s);
//        int arr[] = new int[s];
    }
    public static void print(int[]s){
        for (int i = 0; i < s.length; i++){
            System.out.print(s[i]+" ");
        }
    }
}
