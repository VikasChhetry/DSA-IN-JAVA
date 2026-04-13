package Array;

import java.util.Scanner;

public class Array2D {
    public static void main(String[] args) {
        //Dicleration of the array
//        int [][]arr = new int[2][4];
        //in  build array

        /*int[][] arr  ={{3,2,5,6},{2,4,6,8},{1,23,3,4}};
        System.out.println(arr[2][2]);

        //INPUT IN 2D ARRAY
        Scanner sc = new Scanner(System.in);
        System.out.println("row");
        int row  = sc.nextInt();
        System.out.println("col");
        int col = sc.nextInt();
        System.out.println("element");
        int[][]inparr = new int [row][col];  //3 rows and each row has 4 element in it
        for(int i=0;i<inparr.length;i++){
            for(int j =0;j<inparr[i].length;j++){ //inparr[0].length--> matlab First row me kitne columns hain
                inparr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        for(int i =0 ;i<inparr.length;i++){  // loop will travel to the rows
            for(int j =0;j<inparr[i].length;j++){
                System.out.print(inparr[i][j]+" ");
            }
            System.out.println();
        }


        //PRINTING THE RANDOM 2D ARRAY VALUE
        for(int i =0 ;i<3;i++){  // loop will travel to the rows
            for(int j =0;j<4;j++){
                arr[i][j]=(int)(Math.random()*10);


            }

        }*/

        //Sum of all the numbers in the 2D array
        int [][]sumarr={{2,3,4},{1,2,3},{3,4,5}};
        int sum =0;
        for(int i=0;i<sumarr.length;i++){
            for(int j = 0;j<sumarr[i].length;j++){
                sum  = sum  +sumarr[i][j];

            }
        }
        System.out.println(sum);

        // printing the element of the 2D array

        /*for(int i =0 ;i<3;i++){  // loop will travel to the rows
            for(int j =0;j<4;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        //inhanced for loop
        for(int j =0;j<4;j++)
        {  // loop will travel to the rows
            for(int i =0 ;i<3;i++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }*/



    }
}
