package Array;


public class PrefixSum {
    public static void PrintArray(int[]arr){
        for(int n:arr){
            System.out.print(n+" ");
        }
        System.out.println();
    }
    //Permanently The Array Value will be changed
    public static int[] PrefixSum(int []arr){
        int n = arr.length;
        int[]pref = new int[n];
        pref[0]=arr[0];                                     //2 6 11 14 21 22
        for(int i=1;i<n;i++){
            pref[i]=pref[i-1]+arr[i];
        }
        return pref;
    }
    //Permanently The Array Value will be changed
    //Without Using any Extra Array
    public static int[] MaxPrefixSum(int []arr){
        int n = arr.length;
        for(int i=1;i<n;i++){                               //2 6 11 14 21 22
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }
    public static void main(String[] args) {
        int []arr ={2,4,5,3,7,1};
        PrintArray(arr);            //2 4 5 3 7 1
        //Prefix Sum Will be Printed
        PrintArray(PrefixSum(arr));     //2 6 11 14 21 22
        System.out.println("Sum without making any extra array");
        PrintArray(MaxPrefixSum(arr));     //2 6 11 14 21 22
        System.out.println("Original Array Changed Permanently ->>PrintArray(arr);== 2 6 11 14 21 22");
        PrintArray(arr);        //2 6 11 14 21 22
        int []prefixSum = MaxPrefixSum(arr);

    }
}
