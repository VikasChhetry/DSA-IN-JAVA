package Loops;

import java.util.Scanner;

/*Loop Homework:
1. Print counting from 1 to n
2. Print counting from n to 1
3. Print the 10 multiples of n
4. Print your name 100 times
5. Print all prime numbers from 1 to 100
6. Print all even numbers from 1 to 100
7. Print the sum of all the numbers from 1 to n
8. Print all integers in range from 50 to 100, that are perfectly divisible
by 7
*/
public class Patterns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*System.out.println("Enter the number: ");
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            System.out.println(i);
        }
        for(int i =n;i>=1;i--){
            System.out.println(i);
        }
        int multiples = 10;
        for(int i=1;i<=10;i++){
            System.out.println("10 " +"* "+ i +" = "+10*i);
        }

        int no_of_times= 100;
        int count=0;
        while(no_of_times > 0){
            System.out.println("Vikas");
            count++;
            no_of_times--;

        }
        System.out.println(count);
        */

//        for(int i=1;i<=100;i=i+2){
//            System.out.println(i);
//        }
        for(int i=1;i<=100;i++){
            if(i%2!=0 && i%3!=0){
                System.out.println(i);

            }
        }

    }
}
