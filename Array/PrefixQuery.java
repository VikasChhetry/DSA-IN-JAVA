package Array;

import java.util.Scanner;

public class PrefixQuery {
    //Permanently The Array Value will be changed
    //Without Using any Extra Array
    public static int[] MaxPrefixSum(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n+1; i++) {                               //2 6 11 14 21 22
            arr[i] = arr[i - 1] + arr[i];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size");
        int n = sc.nextInt();
        int []arr= new int[n+1];
        int l = arr.length+1;
        for(int i =1;i<l;i++){
            arr[i]= sc.nextInt();
        }
        //PrintArray(arr);            //2 4 5 3 7 1
        //Prefix Sum Will be Printed
        int[] prefixSum = MaxPrefixSum(arr);
        int q = sc.nextInt();
        while (q-- >0) {
            System.out.println("Enter Range ");
            int s = sc.nextInt();
            int e = sc.nextInt();
            int ans = prefixSum[e] - prefixSum[s - 1];
            System.out.println(ans + " ");

        }

    }
}
