package String;

import java.sql.SQLOutput;
import java.util.*;
public class StringBasic {

    //Palindrome String
    public static boolean Palindrome(String palin) {
        int len = palin.length();
        for (int i = 0; i < len/2; i++) {
            char pali = palin.charAt(i);
            if (palin.charAt(i) != palin.charAt(len - 1-i)) {
                return false;


            }

        }
        return true;
    }


    // Merge Strings Alternately
    public static String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int n = word1.length();
        int n2=word2.length();
        int i=0;
        while (i<n||i<n2){
            if(i<n) sb.append(word1.charAt(i));
            if(i<n2) sb.append(word2.charAt(i));
            i++;
        }
        return sb.toString();

    }

    //Count The number of Vowels in a given String
    public static int numbersOfVowels(String str){
        int count = 0;
        int n = str.length();
        for(int i =0;i< n ;i++){
            char  ch = str.charAt(i);
            if(ch=='a' || ch =='e' || ch=='i' || ch=='o' || ch=='u'){
                count++;
            }



        }
        return count;

    }

    public static void main(String[] args) {
        char[]arr ={'p','q','r','s','t'};
        for(char a: arr){
            System.out.print(a+" ");
        }
        System.out.println();
        String s ="We can Store the String Values";
        System.out.println(s);

        //Palindrome String
        String palin = "madam";
        System.out.println(Palindrome(palin));

        // Merge Strings Alternately

        String word1 ="King";
        String word2 ="Kong";
        String Result = mergeAlternately(word1,word2);
        System.out.println(Result);

        //Count The number of Vowels in a given String
        String str ="Spider Man";
        int val = numbersOfVowels(str);
        System.out.println(val);







        /*
        // Taking the Input Of The String
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();   // INPUT-> Sri Ram
        System.out.println(s1);      // OUTPUT -> Sri Ram
        String s2 = sc.next();  // INPUT-> Sri Ram
        System.out.println(s2);  //OUTPUT -> Sri
        */










        /*

        //LEST PREFORM THE OPERATIONS IN THE STRING
        //CharAt() & lenght();
        String name = "Iron Man";
        System.out.println(name.length()); //8
        System.out.println(name.charAt(3));  // n

        */















    }
}
//String are Character array char[]arr