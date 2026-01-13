// Given an integer x, return true if x is a palindrome, and false otherwise ?

import java.util.Scanner;

public class Palindrome{

    public static boolean isPalindrome(int x){
        if(x<0 || (x%10==0 && x!=0)){
            return false;
        }
        int reversedHalf=0;
        while(x > reversedHalf){
            reversedHalf=reversedHalf*10 + x % 10;
            x/=10;
        }
        return x==reversedHalf || x==reversedHalf / 10; // for even digits & odd digits
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int x=sc.nextInt();
        if(isPalindrome(x)){
            System.out.println("Output:True");          
        }
        else{
            System.out.println("Output:False");
        }
        sc.close();
    }
}