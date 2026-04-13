package Array2D;

public class sumOfAllElementInMatrix {
    public static void main(String[] args) {
        //Sum of all the numbers in the 2D array
        int [][]sumarr={{2,3,4},{1,22,3},{3,4,5}};
        int maxsum = 0;
        int row =-1;
        for(int i=0;i<sumarr.length;i++){
            int sum =0;
            for(int j = 0;j<sumarr[0].length;j++){

                sum  = sum  +sumarr[i][j];

            }
            if(maxsum <sum){
                maxsum=sum;
                row =i;

            }

        }
        System.out.println(row+" "+maxsum);

    }
}
