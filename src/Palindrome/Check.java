package Palindrome;

import java.util.Scanner;

public class Check {
    public boolean isPalindrome (){
        boolean result;
        System.out.println("Enter a string");
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.nextLine();
        String s2 = new StringBuffer(s1).reverse().toString();

        if (s1.equals(s2)){
             result = true;
        }
        else{
             result = false;
        }
        return result;
    }

}
