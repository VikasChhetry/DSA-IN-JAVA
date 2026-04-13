package SearchingAlgo;

public class Binary_Searching {
    public static void main(String[] args) {
        int [] arr ={2,4,6,9,11,12,14,20,36,48};
        int n =arr.length;
        System.out.println(n);
        int target = 12 ;
        int ans  = binary(arr , target);
        System.out.println(ans);
    }
    static int binary(int[]arr, int target){
        int start =0;
        int end = arr.length -1;
        while(start<=end){
            int mid =start + (end - start)/2; //it is same as (start + end )/2
            if(target==arr[mid]) return target;
            if(target <arr[mid]){
                end=mid-1;
            } else if (target >arr[mid]) {
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
