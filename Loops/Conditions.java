package Loops;

import java.util.Scanner;

public class Conditions {
    public static void main(String[] args) {
        //Ternary Operation
        /*
        int age = 45;

        //Data type variable = (Conditions) ? if condition is true  : else condition is false ;
        String result = (age<52) ? "true":"false";
        int res =(age<23)? 78:34;
        System.out.println(result+" is the output");
        System.out.println(res);


        //Switch statement
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        switch (n1){
            case 1:
                System.out.println("Mon");

                break;
            case 2:
                System.out.println("tue");

                break;
            default:
                System.out.println("error");

                break;
        }


        // With Loop
        int no_of_times = sc.nextInt();
        while(no_of_times>0){

            int n = sc.nextInt();
            switch (n){
                case 1:
                    System.out.println("Mon");
                    no_of_times--;
                    break;
                case 2:
                    System.out.println("tue");
                    no_of_times--;
                    break;
                default:
                    System.out.println("error");
                    no_of_times--;
                    break;
            }
        }
        */
        System.out.println("Break");
        for(int i=0;i<=3;i++){
            if(i==2){
                break;
            }
            System.out.println(i);
        }
        System.out.println("Continue");
        for(int i=0;i<=3;i++){
            if(i==2){
                continue;
            }
            System.out.println(i);
        }

    }

}
