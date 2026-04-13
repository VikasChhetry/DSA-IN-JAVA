package SearchingAlgo;

//package SearchingAlgo;
//
//public class QNA_1 {
//    static int celling(int []arr,int target){
//        int n = arr.length;
//        int start =0, end = n-1,val =0;
//        while(start<=end){
//            int mid = start + (end-start)/2;
//            if(arr[mid]>=target){
//                return arr[mid];
//            }
//            if(arr[mid]<target){
//                start =mid+1;
//                for(int i =start;i<end;i++){
//                    if(arr[start]>=target){
//                       return arr[start];
//
//                    }
//                }
//
//            }
//            else{
//                end =mid;
//                while (start<=end){
//                    if(arr[start]>target){
//                        return arr[start];
//                    }
//                    else {
//                        start++;
//                    }
//
//
//                }
//            }
//
//        }
//        return -1;
//    }
//    public static void main(String[] args) {
//        int []arr ={2,3,5,9,14,16,18};
//        int target =20;
//        int ans =celling(arr,target);
//        System.out.println(ans);
//
//    }
//}
public class QNA_1{
    static int celing(int[]arr, int target){
        int start =0;
        int end = arr.length -1;
        if(target>arr[end]) return -1;
        while(start<=end){
            int mid =start + (end - start)/2; //it is same as (start + end )/2
            if(target <arr[mid]){
                end=mid-1;
            } else if (target >arr[mid]) {
                start = mid+1;
            }
            else{
                return arr[mid];
            }
        }
        return arr[start];
    }
    static int flore(int[]arr, int target){
        int start =0;
        int end = arr.length -1;
        while(start<=end){
            int mid =start + (end - start)/2; //it is same as (start + end )/2
            if(target <arr[mid]){
                end=mid-1;
            } else if (target >arr[mid]) {
                start = mid+1;
            }
            else{
                return arr[mid];
            }
        }
        return end;
    }

    public static void main(String[] args) {
        int [] arr ={2,3,5,9,14,16,18};
        int n =arr.length;
        int target = 1 ;
        int ans = celing(arr,target);
        int ans1  = flore(arr , target);
        System.out.println("Celling Value");
        System.out.println(ans);
        System.out.println("Flore Value");
        System.out.println(ans1);
    }

}
