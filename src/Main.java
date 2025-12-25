        /* Do not Delete My Notes
         Int = Integer = Whole Numbers
        Char = singular symbol
        Boolean = true or false
        For Boolean you have to have forms like isStudent not Isstudent
       Double = Number with decimals
       Primitive is like handing over a bill to a person
       Reference is like giving a check to a person
Always start with
import java.util.Scanner;


public class Main {
   public static void main (String[] args){


         */
        import Palindrome.Check;

        import java.util.Scanner;

        public class Main {
            public static void main (String[] args){
                Check c = new Check();
                boolean isPalindrome = c.isPalindrome();

                System.out.println("Is Palindrome:" + isPalindrome);

            }
}