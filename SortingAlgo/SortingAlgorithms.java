package SortingAlgo;

public class SortingAlgorithms {
    static void BubbleSort(int []arr,int n){
        int temp;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }

        }

    }
    static void printArray(int []arr,int n){
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");


        }

    }

    public static void main(String[] args) {
        int n= 5;
        int[] arr={3,1,4,2,5};
        System.out.println(arr);
        BubbleSort(arr,n);
        printArray(arr,n);



    }
}
