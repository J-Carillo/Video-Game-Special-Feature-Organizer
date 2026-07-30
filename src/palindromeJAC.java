import java.util.Scanner; 
//Write a java program that solves the problem below. use scanner and string methods:
//This program is a telephone number validator. It scans an input telephone number String and validates it as a String in a standard format
//in parenthesis, dashes, and numbers. (For example, (987) 654-3210, where 987 is the area code, 654 is the exchange, and 3210 is the line number)
//The program performs the following operations on the input String:
//1. Remove all characters from the String which are not numeric or parenthesis or dash.
//2. Check to see that the new String is the correct length (13). If it is not, print an error message stating the wrong length.
//3. Check that the ( is in position 0, the ) is in position 4 and the dash is in position 8. If not, print an appropriate error message. 
//4. Takes the valid format telephone number and divides it into its three components (area code, exchange, and line number) and prints each separately.

public class palindromeJAC 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Type in your word: ");
        String word = sc.nextLine();

        word = word.toLowerCase().replaceAll("[^a-z0-9]", "");

        boolean isPalindrome = true;

        for(int i = 0; i < word.length() / 2; i++)
        {
            if(word.charAt(i) != word.charAt(word.length()-1-i))
            {
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome)
        {
            System.out.print("Yes! Your word is a Palindrome!");
        }
        else
        {
            System.out.print("No, your word is not a Palindrome.");
        }


        sc.close();
    }
}
