package Array;

import com.sun.source.tree.BreakTree;

public class TwoSum {
    public static void main(String[] args) {
        int k=9;
        int [] arr = {1,2,3,4,5};

    }
    public static int twosum(int []arr,int k) {
        int n= arr.length;
        boolean found = false;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==k){
                    found=true;

                }
                else {
                    found=false;
                }


            }
        }

    return 1;


    }



}
