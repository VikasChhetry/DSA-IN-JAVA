package TUF;

import java.util.Scanner;

import static java.lang.Math.log10;

public class BASIC {
    public static void printname(){
        System.out.println("Hii.. VIKAS CHHETRY");

    }

    public static int printsum(int nums1,int nums2){
        int nums = nums1 +nums2;
        return nums;
    }
    public static void print(int num1 , int num2 ){
        int num = num1+num2;
        System.out.println(num);
    }
    public static int countdigit(int n){
//        int count  =0;
//        while(n>0){
//            count =count +1;
//            n=n/10;
//        }
//        return count;

        int countt = (int) (log10(n) +1);
        return countt;

        //OR

    }

    public static void main(String[] args) {
        printname();
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2  = sc.nextInt();
        int result = printsum(num1,num2);
        System.out.println(result);
        //
        //Count digits in a number
        int n =232323;
        int digit = countdigit(n);
        System.out.println(digit);
        System.out.println("ihihihi");
        print(num1,num2);
    }

}
