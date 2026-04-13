package SearchingAlgo;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        //in Assinding Order
//        int [] arr ={2,4,6,9,11,12,14,20,36,48};
        //int Decending Order
        int [] arr ={48,36,22,11,9,4,3,1};
        int k = 11 ;
        int ans  = orderAgnosticBS(arr , k);
        System.out.println(ans);

    }
    static int orderAgnosticBS(int[]arr, int k){
        int start =0;
        int end = arr.length -1;
        /*It compares two elements of the array:
            arr[start]
            arr[end]
            If arr[start] is less than arr[end], then:
            isArc becomes true
            Otherwise:
            isArc becomes false*/
        boolean isArc = arr[start]<arr[end];

        while(start<=end){
            int mid =start + (end - start)/2; //it is same as (start + end )/2
            if(arr[mid]== k) return mid;
            if(isArc){
                if(k<arr[mid]){
                    end=mid-1;
                } else{
                    start = mid+1;
                }
            }
            else{
                if(k>arr[mid]){
                    end=mid-1;
                } else {
                    start = mid+1;
                }
            }


        }
        return -1;
    }

}
