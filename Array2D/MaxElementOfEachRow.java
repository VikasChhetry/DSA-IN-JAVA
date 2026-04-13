package Array2D;

public class MaxElementOfEachRow {
    public static void main(String[] args) {
        int [][]arr={{2,3,4},{1,22,3},{3,4,5}};
        int maxsum = Integer.MAX_VALUE;
        int row =-1;
        for(int i=0;i<arr.length;i++){
            int min =arr[i][0];
            for(int j = 1;j<arr[0].length;j++){
                if(min<arr[i][j]){
                    min=arr[i][j];
                }
            }
            if(maxsum>min){
                maxsum =min;
            }

        }
        System.out.println(maxsum);
    }
}
